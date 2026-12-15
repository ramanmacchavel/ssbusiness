import { useState, useEffect, useCallback, useMemo } from "react";
import { Link } from "react-router-dom";
import { tourRequest } from "./tourApi";

const ENQUIRY_STATUS = [
  { value: 1, label: "Open" },
  { value: 2, label: "On progress" },
  { value: 3, label: "Confirmed" },
  { value: 4, label: "Cancelled" },
];

/** Fixed column order + header styling (aligned with follow-up-board keys) */
const COLUMN_META = [
  {
    id: "overdue",
    headerClass: "bg-red-600 text-white shadow-[inset_0_-2px_0_rgba(0,0,0,0.08)]",
    cardAccent: "border-gray-200 border-l-4 border-l-red-600",
  },
  {
    id: "dueToday",
    headerClass:
      "bg-lime-500 text-gray-900 shadow-[inset_0_-2px_0_rgba(0,0,0,0.06)]",
    cardAccent: "border-gray-200 border-l-4 border-l-lime-600",
  },
  {
    id: "dueThisWeek",
    headerClass:
      "bg-sky-500 text-white shadow-[inset_0_-2px_0_rgba(0,0,0,0.08)]",
    cardAccent: "border-gray-200 border-l-4 border-l-sky-600",
  },
  {
    id: "dueNextWeek",
    headerClass:
      "bg-teal-600 text-white shadow-[inset_0_-2px_0_rgba(0,0,0,0.08)]",
    cardAccent: "border-gray-200 border-l-4 border-l-teal-600",
  },
  {
    id: "idle",
    headerClass:
      "bg-gray-500 text-white shadow-[inset_0_-2px_0_rgba(0,0,0,0.08)]",
    cardAccent: "border-gray-200 border-l-4 border-l-gray-500",
  },
  {
    id: "dueLater",
    headerClass:
      "bg-blue-800 text-white shadow-[inset_0_-2px_0_rgba(0,0,0,0.08)]",
    cardAccent: "border-gray-200 border-l-4 border-l-blue-800",
  },
];

function emptyColumn(key, fallbackTitle) {
  return {
    key,
    title: fallbackTitle,
    count: 0,
    items: [],
  };
}

function normalizeBoard(raw) {
  const titles = {
    overdue: "Overdue",
    dueToday: "Due today",
    dueThisWeek: "Due this week",
    dueNextWeek: "Due next week",
    idle: "Idle",
    dueLater: "Due later",
  };
  const out = {};
  for (const { id } of COLUMN_META) {
    const col = raw?.[id];
    if (col && typeof col === "object") {
      const items = Array.isArray(col.items) ? col.items : [];
      out[id] = {
        key: col.key ?? id,
        title: col.title || titles[id] || id,
        count: typeof col.count === "number" ? col.count : items.length,
        items,
      };
    } else {
      out[id] = emptyColumn(id, titles[id]);
    }
  }
  return out;
}

function toInputDate(v) {
  if (v == null || v === "") return "";
  if (typeof v === "string") return v.slice(0, 10);
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return "";
  return d.toISOString().slice(0, 10);
}

function statusLabel(status) {
  return ENQUIRY_STATUS.find((s) => s.value === status)?.label ?? status;
}

function TourEnquiryStatusPage() {
  const [board, setBoard] = useState(() => normalizeBoard(null));
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [view, setView] = useState("kanban");

  const load = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await tourRequest("/tour-enquiries/follow-up-board", {
        method: "GET",
      });
      setBoard(normalizeBoard(data));
    } catch (e) {
      setError(e.message || "Failed to load follow-up board");
      setBoard(normalizeBoard(null));
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    load();
  }, [load]);

  const totalItems = useMemo(
    () =>
      COLUMN_META.reduce(
        (sum, { id }) => sum + (board[id]?.items?.length ?? 0),
        0
      ),
    [board]
  );

  const listRows = useMemo(() => {
    const rows = [];
    for (const { id } of COLUMN_META) {
      const col = board[id];
      for (const item of col?.items ?? []) {
        rows.push({ ...item, _columnTitle: col.title });
      }
    }
    return rows;
  }, [board]);

  return (
    <div className="w-full max-w-full mx-auto px-3 sm:px-4 pb-8 space-y-4 overflow-x-hidden min-w-0">
      {error && (
        <div className="p-3 rounded-lg bg-red-50 text-red-800 text-sm border border-red-200">
          {error}
        </div>
      )}

      {/* Top bar */}
      <div className="flex flex-wrap items-center justify-between gap-3 bg-white rounded-xl shadow-lg px-5 py-4 border border-gray-100">
        <div className="flex flex-wrap items-center gap-3">
          <h1 className="text-xl font-semibold text-gray-900 m-0 flex items-center gap-2">
            <span aria-hidden>📌</span>
            Follow-up board
          </h1>
          <Link
            to="/tour/enquiry"
            className="inline-flex items-center gap-1 rounded-md bg-indigo-600 hover:bg-indigo-700 text-white text-sm font-medium px-3 py-2 shadow-sm"
          >
            + Create
          </Link>
        </div>
        <div className="flex flex-wrap items-center gap-2">
          <div className="flex rounded-lg border border-gray-200 p-0.5 bg-gray-50">
            {[
              ["kanban", "Kanban"],
              ["list", "List"],
            ].map(([id, label]) => (
              <button
                key={id}
                type="button"
                onClick={() => setView(id)}
                className={`px-3 py-1.5 rounded-md text-sm font-medium transition ${
                  view === id
                    ? "bg-white text-gray-900 shadow-sm"
                    : "text-gray-600 hover:text-gray-900"
                }`}
              >
                {label}
              </button>
            ))}
          </div>
          <button
            type="button"
            onClick={load}
            disabled={loading}
            className="px-3 py-2 border border-gray-300 rounded-md text-sm hover:bg-gray-50 disabled:opacity-50"
          >
            {loading ? "Loading…" : "Refresh"}
          </button>
        </div>
      </div>

      {loading && totalItems === 0 && !error ? (
        <div className="rounded-xl bg-white border border-gray-100 shadow-lg min-h-[420px] flex items-center justify-center">
          <p className="text-gray-500 text-sm">Loading board…</p>
        </div>
      ) : view === "list" ? (
        <div className="bg-white rounded-xl shadow-lg border border-gray-100 overflow-hidden">
          <div className="px-5 py-4 border-b border-gray-100">
            <h2 className="text-sm font-semibold text-gray-800 m-0">
              All enquiries (flat list)
            </h2>
          </div>
          {listRows.length === 0 ? (
            <div className="py-16 text-center text-gray-500 text-sm">
              No enquiries on the board.
            </div>
          ) : (
            <div className="overflow-hidden">
              <table className="w-full table-fixed text-sm">
                <thead>
                  <tr className="border-b border-gray-200 text-left text-gray-600 bg-gray-50">
                    <th className="py-2 px-2 sm:px-4 w-[14%]">Bucket</th>
                    <th className="py-2 px-2 sm:px-4 w-[8%]">ID</th>
                    <th className="py-2 px-2 sm:px-4 w-[14%]">Agent</th>
                    <th className="py-2 px-2 sm:px-4 w-[18%]">Location</th>
                    <th className="py-2 px-2 sm:px-4 w-[14%]">Status</th>
                    <th className="py-2 px-2 sm:px-4 w-[12%]">Follow-up</th>
                    <th className="py-2 px-2 sm:px-4 w-[8%]">Days</th>
                    <th className="py-2 px-2 sm:px-4 w-[12%]">Amount</th>
                  </tr>
                </thead>
                <tbody>
                  {listRows.map((q) => (
                    <tr
                      key={`${q._columnTitle}-${q.tourEnquiryId}`}
                      className="border-b border-gray-100 hover:bg-gray-50/80"
                    >
                      <td className="py-2 px-2 sm:px-4 text-gray-600 truncate" title={q._columnTitle}>
                        {q._columnTitle}
                      </td>
                      <td className="py-2 px-2 sm:px-4 truncate">{q.tourEnquiryId}</td>
                      <td className="py-2 px-2 sm:px-4 truncate" title={q.agentName}>{q.agentName}</td>
                      <td className="py-2 px-2 sm:px-4 truncate" title={`${q.city}, ${q.country}`}>
                        {q.city}, {q.country}
                      </td>
                      <td className="py-2 px-2 sm:px-4 truncate">{statusLabel(q.status)}</td>
                      <td className="py-2 px-2 sm:px-4 truncate">
                        {q.followUpDate ? toInputDate(q.followUpDate) : "—"}
                      </td>
                      <td className="py-2 px-2 sm:px-4 truncate">{q.nofDays}</td>
                      <td className="py-2 px-2 sm:px-4 truncate">{q.totalAmount}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      ) : totalItems === 0 ? (
        <div className="rounded-xl bg-white border border-gray-100 shadow-lg min-h-[480px] flex flex-col items-center justify-center px-6 py-16 text-center">
          <div
            className="w-16 h-16 rounded-lg border-2 border-dashed border-gray-300 flex items-center justify-center mb-4 text-gray-400 text-2xl"
            aria-hidden
          >
            ⧉
          </div>
          <p className="text-gray-800 text-base font-medium m-0 mb-1">
            There are currently no data on this page.
          </p>
          <p className="text-gray-600 text-sm m-0 mb-6">
            Create an enquiry with a follow-up date to see it on this board.
          </p>
          <Link
            to="/tour/enquiry"
            className="text-indigo-600 hover:text-indigo-800 text-sm font-medium"
          >
            Go to Tour Enquiry →
          </Link>
        </div>
      ) : (
        <div className="rounded-xl bg-white border border-gray-100 shadow-lg overflow-hidden w-full min-w-0">
          <div className="flex w-full min-w-0 gap-1 sm:gap-2 pb-4 pt-4 px-2 sm:px-3 min-h-[calc(100vh-240px)] overflow-hidden bg-gray-50">
            {COLUMN_META.map(({ id, headerClass, cardAccent }, colIndex) => {
              const col = board[id];
              const items = col?.items ?? [];
              const isFirst = colIndex === 0;

              return (
                <div
                  key={id}
                  className="flex-1 min-w-0 flex flex-col border-r border-dashed border-gray-200 last:border-r-0 px-1 sm:px-2"
                >
                  <div
                    className={`rounded-t-lg px-2 py-2 sm:px-3 sm:py-2.5 font-semibold text-[11px] sm:text-sm flex items-center justify-between gap-1 min-w-0 ${headerClass}`}
                  >
                    <span className="truncate min-w-0 leading-tight">
                      {col.title}{" "}
                      <span className="opacity-90 font-normal whitespace-nowrap">
                        ({col.count})
                      </span>
                    </span>
                  </div>

                  <div className="flex-1 flex flex-col rounded-b-lg bg-gray-50 border border-t-0 border-gray-200 min-h-[200px] max-h-[calc(100vh-260px)] shadow-inner">
                    <div className="flex-1 overflow-y-auto flex flex-col gap-2 p-2 min-h-0">
                      {isFirst && (
                        <Link
                          to="/tour/enquiry"
                          className="flex items-center justify-center gap-1 rounded-md py-1.5 px-2 text-[10px] sm:text-xs font-semibold bg-red-600 hover:bg-red-700 text-white border border-red-700 shrink-0 text-center leading-tight shadow-sm"
                        >
                          + Quick enquiry
                        </Link>
                      )}

                      {items.map((item) => (
                        <div
                          key={item.tourEnquiryId}
                          className={`rounded-lg border bg-white ${cardAccent} p-2 sm:p-3 shadow-sm hover:shadow-md transition shrink-0 min-w-0 overflow-hidden`}
                        >
                          <div className="flex items-start justify-between gap-1 mb-1 min-w-0">
                            <span className="text-[10px] sm:text-xs text-gray-500 font-mono truncate shrink min-w-0">
                              #{item.tourEnquiryId}
                            </span>
                            <span className="text-[9px] sm:text-[10px] uppercase tracking-wide px-1.5 py-0.5 rounded bg-gray-100 text-gray-700 border border-gray-200 shrink-0 max-w-[50%] truncate">
                              {statusLabel(item.status)}
                            </span>
                          </div>
                          <p className="text-xs sm:text-sm font-semibold text-gray-900 m-0 mb-1 truncate" title={item.agentName}>
                            {item.agentName || "—"}
                          </p>
                          <p className="text-[10px] sm:text-xs text-gray-600 m-0 mb-2 break-words line-clamp-2">
                            {[item.city, item.country].filter(Boolean).join(", ")}
                          </p>
                          <div className="flex flex-col gap-1 text-[10px] sm:text-xs text-gray-600 min-w-0">
                            <span>
                              Follow-up:{" "}
                              <span className="text-gray-900 font-medium">
                                {item.followUpDate
                                  ? toInputDate(item.followUpDate)
                                  : "—"}
                              </span>
                            </span>
                            <span>
                              {item.nofDays}{" "}
                              {item.nofDays === 1 ? "day" : "days"}
                            </span>
                          </div>
                          <p className="text-xs sm:text-sm font-semibold text-indigo-600 mt-2 m-0 truncate">
                            {item.totalAmount != null
                              ? Number(item.totalAmount).toLocaleString(undefined, {
                                  minimumFractionDigits: 0,
                                  maximumFractionDigits: 2,
                                })
                              : "—"}
                          </p>
                        </div>
                      ))}

                      {items.length === 0 && (
                        <p className="text-center text-xs text-gray-500 py-8 px-2">
                          No enquiries in this bucket.
                        </p>
                      )}
                    </div>

                    <div className="shrink-0 border-t border-gray-200 pt-2 pb-2 px-2 flex justify-center bg-white">
                      <Link
                        to="/tour/enquiry"
                        className="flex items-center justify-center w-8 h-8 rounded-md border border-dashed border-gray-300 text-gray-500 hover:text-indigo-600 hover:border-indigo-400 text-lg leading-none"
                        title="Add enquiry"
                        aria-label="Add enquiry"
                      >
                        +
                      </Link>
                    </div>
                  </div>
                </div>
              );
            })}
          </div>
        </div>
      )}
    </div>
  );
}

export default TourEnquiryStatusPage;
