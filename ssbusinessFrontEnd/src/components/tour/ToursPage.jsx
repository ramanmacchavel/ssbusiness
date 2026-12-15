import { useState, useEffect, useCallback } from "react";
import {
  tourRequest,
  prepareTourDetailForSave,
} from "./tourApi";
import TourModal from "./TourModal";

const SERVICE_OPTIONS = [
  { value: 1, label: "Attraction" },
  { value: 2, label: "Restaurant" },
  { value: 3, label: "Others" },
];

const emptyItenary = () => ({
  tourItenaryDetailId: 0,
  dayOrdinal: 1,
  travelDate: "",
  service: 1,
  driverId: 0,
  vehicleId: 0,
  pickupLocation: "",
  pickupTime: "",
  dropLocation: "",
  dropTime: "",
  cost: 0,
  hotelName: "",
  totalCost: 0,
});

const emptyTour = () => ({
  tourName: "",
  tourCity: "",
  tourCountry: "",
  shortDesription: "",
  nofDays: 1,
  actualPrice: 0,
  offerPrice: 0,
  itenaryDetails: [],
});

function toInputDate(v) {
  if (v == null || v === "") return "";
  if (typeof v === "string") return v.slice(0, 10);
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return "";
  return d.toISOString().slice(0, 10);
}

function normalizeDetailFromApi(d) {
  if (!d) return emptyTour();
  return {
    tourName: d.tourName || "",
    tourCity: d.tourCity || "",
    tourCountry: d.tourCountry || "",
    shortDesription: d.shortDesription || "",
    nofDays: d.nofDays ?? 1,
    actualPrice: d.actualPrice ?? 0,
    offerPrice: d.offerPrice ?? 0,
    itenaryDetails: (d.itenaryDetails || []).map((r) => {
      const { tourDetail: _t, ...rest } = r;
      return {
        ...emptyItenary(),
        ...rest,
        travelDate: toInputDate(r.travelDate),
      };
    }),
  };
}

function ToursPage() {
  const [list, setList] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [form, setForm] = useState(emptyTour);
  const [editingId, setEditingId] = useState(null);
  const [saving, setSaving] = useState(false);
  const [modalOpen, setModalOpen] = useState(false);
  const [editLoading, setEditLoading] = useState(false);
  const [drivers, setDrivers] = useState([]);
  const [vehicles, setVehicles] = useState([]);

  const loadDriversVehicles = useCallback(async () => {
    try {
      const [d, v] = await Promise.all([
        tourRequest("/drivers", { method: "GET" }),
        tourRequest("/vehicles", { method: "GET" }),
      ]);
      setDrivers(Array.isArray(d) ? d : []);
      setVehicles(Array.isArray(v) ? v : []);
    } catch (e) {
      console.error("Load drivers/vehicles:", e);
    }
  }, []);

  const load = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await tourRequest("/tour-details", { method: "GET" });
      setList(Array.isArray(data) ? data : []);
    } catch (e) {
      setError(e.message || "Failed to load tours");
      setList([]);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    load();
  }, [load]);

  useEffect(() => {
    loadDriversVehicles();
  }, [loadDriversVehicles]);

  useEffect(() => {
    if (modalOpen) {
      loadDriversVehicles();
    }
  }, [modalOpen, loadDriversVehicles]);

  const resetForm = () => {
    setForm(emptyTour());
    setEditingId(null);
  };

  const closeModal = () => {
    resetForm();
    setModalOpen(false);
    setEditLoading(false);
  };

  const openAdd = () => {
    resetForm();
    setEditLoading(false);
    setModalOpen(true);
  };

  const onChange = (e) => {
    const { name, value, type } = e.target;
    const n = type === "number" ? (value === "" ? "" : parseFloat(value)) : value;
    setForm((f) => ({ ...f, [name]: n }));
  };

  const onItenaryChange = (index, e) => {
    const { name, value, type } = e.target;
    const n = type === "number" ? (value === "" ? 0 : parseFloat(value)) : value;
    setForm((f) => {
      const next = [...(f.itenaryDetails || [])];
      next[index] = { ...next[index], [name]: n };
      return { ...f, itenaryDetails: next };
    });
  };

  const addItenary = () => {
    setForm((f) => ({
      ...f,
      itenaryDetails: [...(f.itenaryDetails || []), emptyItenary()],
    }));
  };

  const removeItenary = (index) => {
    setForm((f) => ({
      ...f,
      itenaryDetails: f.itenaryDetails.filter((_, i) => i !== index),
    }));
  };

  const buildBody = (forSave) => {
    const f = { ...form };
    f.tourDetailId = editingId || 0;
    f.nofDays = parseInt(f.nofDays, 10) || 0;
    f.actualPrice = parseFloat(f.actualPrice) || 0;
    f.offerPrice = parseFloat(f.offerPrice) || 0;
    f.itenaryDetails = (f.itenaryDetails || []).map((row) => ({
      ...row,
      dayOrdinal: parseInt(row.dayOrdinal, 10) || 0,
      service: parseInt(row.service, 10) || 0,
      driverId: parseInt(row.driverId, 10) || 0,
      vehicleId: parseInt(row.vehicleId, 10) || 0,
      cost: parseFloat(row.cost) || 0,
      totalCost: parseFloat(row.totalCost) || 0,
      tourItenaryDetailId: parseInt(row.tourItenaryDetailId, 10) || 0,
    }));
    if (forSave) {
      return prepareTourDetailForSave(f);
    }
    return f;
  };

  const onSubmit = async (e) => {
    e.preventDefault();
    setSaving(true);
    setError(null);
    try {
      const body = buildBody(true);
      if (editingId) {
        await tourRequest(`/tour-details/${editingId}`, {
          method: "PUT",
          body: { ...body, tourDetailId: editingId },
        });
      } else {
        body.tourDetailId = 0;
        await tourRequest("/tour-details", { method: "POST", body });
      }
      closeModal();
      await load();
    } catch (e) {
      setError(e.message || "Save failed");
    } finally {
      setSaving(false);
    }
  };

  const onEdit = async (row) => {
    const id = row.tourDetailId;
    setEditingId(id);
    setError(null);
    setModalOpen(true);
    setEditLoading(true);
    setForm(emptyTour());
    try {
      const data = await tourRequest(`/tour-details/${id}/with-itinerary`, {
        method: "GET",
      });
      setForm(normalizeDetailFromApi(data));
    } catch (e) {
      setError(e.message || "Failed to load tour details");
      closeModal();
    } finally {
      setEditLoading(false);
    }
  };

  const onDelete = async (id) => {
    if (!window.confirm("Delete this tour?")) return;
    setError(null);
    try {
      await tourRequest(`/tour-details/${id}`, { method: "DELETE" });
      if (editingId === id) closeModal();
      await load();
    } catch (e) {
      setError(e.message || "Delete failed");
    }
  };

  return (
    <div className="max-w-5xl mx-auto px-4 space-y-6">
      {error && (
        <div className="p-3 rounded-lg bg-red-50 text-red-800 text-sm border border-red-200">
          {error}
        </div>
      )}

      <TourModal
        open={modalOpen}
        onClose={closeModal}
        title={editingId ? "Edit tour" : "Add tour"}
        wide
      >
        {editLoading && editingId ? (
          <div className="py-12 text-center text-gray-600 text-sm">
            Loading tour details…
          </div>
        ) : null}
        <form
          onSubmit={onSubmit}
          className={`space-y-4 ${editLoading && editingId ? "hidden" : ""}`}
        >
          <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
            {[
              ["tourName", "Tour name", "text"],
              ["tourCity", "City", "text"],
              ["tourCountry", "Country", "text"],
            ].map(([name, label, t]) => (
              <div key={name}>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  {label}
                </label>
                <input
                  name={name}
                  type={t}
                  value={form[name] || ""}
                  onChange={onChange}
                  className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
                />
              </div>
            ))}
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">
              Short description
            </label>
            <textarea
              name="shortDesription"
              value={form.shortDesription || ""}
              onChange={onChange}
              rows={2}
              className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
            />
          </div>
          <div className="grid grid-cols-1 sm:grid-cols-3 gap-3">
            {[
              ["nofDays", "Number of days", "number"],
              ["actualPrice", "Actual price", "number"],
              ["offerPrice", "Offer price", "number"],
            ].map(([name, label, t]) => (
              <div key={name}>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  {label}
                </label>
                <input
                  name={name}
                  type={t}
                  value={form[name] ?? ""}
                  onChange={onChange}
                  className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
                />
              </div>
            ))}
          </div>

          <div>
            <div className="flex items-center justify-between mb-2">
              <h3 className="text-sm font-medium text-gray-800">Itinerary days</h3>
              <button
                type="button"
                onClick={addItenary}
                className="text-sm text-indigo-600"
              >
                + Add day
              </button>
            </div>
            {(form.itenaryDetails || []).map((row, i) => (
              <div
                key={i}
                className="border border-gray-200 rounded-lg p-4 mb-3 space-y-2 bg-gray-50"
              >
                <div className="flex justify-between items-center">
                  <span className="text-sm font-medium">Day {i + 1}</span>
                  <button
                    type="button"
                    onClick={() => removeItenary(i)}
                    className="text-sm text-red-600"
                  >
                    Remove
                  </button>
                </div>
                <div className="grid grid-cols-2 sm:grid-cols-4 gap-2">
                  <div>
                    <label className="text-xs text-gray-600">Day ordinal</label>
                    <input
                      name="dayOrdinal"
                      type="number"
                      value={row.dayOrdinal ?? ""}
                      onChange={(e) => onItenaryChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    />
                  </div>
                  <div>
                    <label className="text-xs text-gray-600">Travel date</label>
                    <input
                      name="travelDate"
                      type="date"
                      value={row.travelDate || ""}
                      onChange={(e) => onItenaryChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    />
                  </div>
                  <div>
                    <label className="text-xs text-gray-600">Service</label>
                    <select
                      name="service"
                      value={row.service ?? 1}
                      onChange={(e) => onItenaryChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    >
                      {SERVICE_OPTIONS.map((o) => (
                        <option key={o.value} value={o.value}>
                          {o.label}
                        </option>
                      ))}
                    </select>
                  </div>
                  <div>
                    <label className="text-xs text-gray-600">Hotel name</label>
                    <input
                      name="hotelName"
                      value={row.hotelName ?? ""}
                      onChange={(e) => onItenaryChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    />
                  </div>
                </div>
                <div className="grid grid-cols-1 sm:grid-cols-2 gap-2">
                  <div>
                    <label className="text-xs text-gray-600">Driver</label>
                    <select
                      name="driverId"
                      value={
                        row.driverId != null && row.driverId !== 0
                          ? String(row.driverId)
                          : ""
                      }
                      onChange={(e) => onItenaryChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    >
                      <option value="">Select driver</option>
                      {row.driverId != null &&
                        row.driverId !== 0 &&
                        !drivers.some((d) => d.driverId === row.driverId) && (
                          <option value={row.driverId}>
                            ID {row.driverId} (not in list)
                          </option>
                        )}
                      {drivers.map((d) => (
                        <option key={d.driverId} value={d.driverId}>
                          {d.driverName?.trim() ||
                            `Driver #${d.driverId}`}
                        </option>
                      ))}
                    </select>
                  </div>
                  <div>
                    <label className="text-xs text-gray-600">Vehicle</label>
                    <select
                      name="vehicleId"
                      value={
                        row.vehicleId != null && row.vehicleId !== 0
                          ? String(row.vehicleId)
                          : ""
                      }
                      onChange={(e) => onItenaryChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    >
                      <option value="">Select vehicle</option>
                      {row.vehicleId != null &&
                        row.vehicleId !== 0 &&
                        !vehicles.some((v) => v.vehicleId === row.vehicleId) && (
                          <option value={row.vehicleId}>
                            ID {row.vehicleId} (not in list)
                          </option>
                        )}
                      {vehicles.map((v) => (
                        <option key={v.vehicleId} value={v.vehicleId}>
                          {[
                            v.vehicleBrand,
                            v.model,
                            v.vehicleType,
                          ]
                            .filter(Boolean)
                            .join(" · ") || `Vehicle #${v.vehicleId}`}
                        </option>
                      ))}
                    </select>
                  </div>
                </div>
                <div className="grid grid-cols-2 gap-2">
                  {["pickupLocation", "pickupTime", "dropLocation", "dropTime"].map(
                    (name) => (
                      <div key={name}>
                        <label className="text-xs text-gray-600">{name}</label>
                        <input
                          name={name}
                          value={row[name] ?? ""}
                          onChange={(e) => onItenaryChange(i, e)}
                          className="w-full border rounded px-2 py-1 text-sm"
                        />
                      </div>
                    )
                  )}
                </div>
                <div className="grid grid-cols-2 gap-2">
                  {["cost", "totalCost"].map((name) => (
                    <div key={name}>
                      <label className="text-xs text-gray-600">{name}</label>
                      <input
                        name={name}
                        type="number"
                        step="0.01"
                        value={row[name] ?? ""}
                        onChange={(e) => onItenaryChange(i, e)}
                        className="w-full border rounded px-2 py-1 text-sm"
                      />
                    </div>
                  ))}
                </div>
              </div>
            ))}
          </div>

          <div className="flex gap-2">
            <button
              type="submit"
              disabled={saving || (editLoading && !!editingId)}
              className="px-4 py-2 bg-indigo-600 text-white rounded-md text-sm font-medium disabled:opacity-50"
            >
              {saving ? "Saving…" : editingId ? "Update" : "Create"}
            </button>
            <button
              type="button"
              onClick={closeModal}
              className="px-4 py-2 border border-gray-300 rounded-md text-sm"
            >
              Cancel
            </button>
          </div>
        </form>
      </TourModal>

      <div className="bg-white rounded-xl shadow-lg p-6 overflow-x-auto">
        <div className="flex flex-wrap items-center justify-between gap-3 mb-4">
          <h2 className="text-lg font-semibold text-gray-800 m-0">Tours</h2>
          <button
            type="button"
            onClick={openAdd}
            className="px-4 py-2 bg-indigo-600 text-white rounded-md text-sm font-medium hover:bg-indigo-700"
          >
            Add tour
          </button>
        </div>
        {loading ? (
          <p className="text-gray-500">Loading…</p>
        ) : list.length === 0 ? (
          <p className="text-gray-500">No tours yet. Click &quot;Add tour&quot; to create one.</p>
        ) : (
          <table className="min-w-full text-sm">
            <thead>
              <tr className="border-b text-left text-gray-600">
                <th className="py-2 pr-2">Name</th>
                <th className="py-2 pr-2">Location</th>
                <th className="py-2 pr-2">Days</th>
                <th className="py-2 pr-2">Offer</th>
                <th className="py-2">Actions</th>
              </tr>
            </thead>
            <tbody>
              {list.map((t) => (
                <tr key={t.tourDetailId} className="border-b border-gray-100">
                  <td className="py-2 pr-2">{t.tourName}</td>
                  <td className="py-2 pr-2">
                    {t.tourCity}, {t.tourCountry}
                  </td>
                  <td className="py-2 pr-2">{t.nofDays}</td>
                  <td className="py-2 pr-2">{t.offerPrice}</td>
                  <td className="py-2 whitespace-nowrap">
                    <button
                      type="button"
                      onClick={() => onEdit(t)}
                      className="text-indigo-600 mr-2"
                    >
                      Edit
                    </button>
                    <button
                      type="button"
                      onClick={() => onDelete(t.tourDetailId)}
                      className="text-red-600"
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}

export default ToursPage;
