import { useState, useEffect, useCallback } from "react";
import {
  tourRequest,
  prepareTourEnquiryForSave,
} from "./tourApi";
import TourModal from "./TourModal";

const ENQUIRY_STATUS = [
  { value: 1, label: "Open" },
  { value: 2, label: "On progress" },
  { value: 3, label: "Confirmed" },
  { value: 4, label: "Cancelled" },
];

const SERVICE_OPTIONS = [
  { value: 1, label: "Attraction" },
  { value: 2, label: "Restaurant" },
  { value: 3, label: "Others" },
];

const emptyItin = () => ({
  tourEnquiryItineraryId: 0,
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
  hotelName: 0,
  totalCost: 0,
});

const emptyEnquiry = () => ({
  tourDetailId: 0,
  enquiryDate: "",
  agentName: "",
  status: 1,
  nofDays: 1,
  country: "",
  city: "",
  includingFlight: false,
  includingHotel: false,
  nofAdult: 0,
  nofChild: 0,
  nofInfant: 0,
  travelDate: "",
  followUpDate: "",
  totalAmount: 0,
  itineraries: [],
});

/** Map tour template itinerary row → new enquiry itinerary row */
function mapTourDetailItenaryToEnquiryItin(row) {
  const hn = row.hotelName;
  let hotelNameNum = 0;
  if (hn != null && hn !== "") {
    const p = parseInt(String(hn), 10);
    hotelNameNum = Number.isNaN(p) ? 0 : p;
  }
  return {
    ...emptyItin(),
    tourEnquiryItineraryId: 0,
    dayOrdinal: row.dayOrdinal ?? 1,
    travelDate: toInputDate(row.travelDate),
    service: row.service ?? 1,
    driverId: row.driverId ?? 0,
    vehicleId: row.vehicleId ?? 0,
    pickupLocation: row.pickupLocation ?? "",
    pickupTime: row.pickupTime ?? "",
    dropLocation: row.dropLocation ?? "",
    dropTime: row.dropTime ?? "",
    cost: row.cost ?? 0,
    hotelName: hotelNameNum,
    totalCost: row.totalCost ?? 0,
  };
}

function toInputDate(v) {
  if (v == null || v === "") return "";
  if (typeof v === "string") return v.slice(0, 10);
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return "";
  return d.toISOString().slice(0, 10);
}

function normalizeEnquiryFromApi(d) {
  if (!d) return emptyEnquiry();
  return {
    tourDetailId: d.tourDetailId ?? 0,
    enquiryDate: toInputDate(d.enquiryDate),
    agentName: d.agentName || "",
    status: d.status ?? 1,
    nofDays: d.nofDays ?? 1,
    country: d.country || "",
    city: d.city || "",
    includingFlight: Boolean(d.includingFlight),
    includingHotel: Boolean(d.includingHotel),
    nofAdult: d.nofAdult ?? 0,
    nofChild: d.nofChild ?? 0,
    nofInfant: d.nofInfant ?? 0,
    travelDate: toInputDate(d.travelDate),
    followUpDate: toInputDate(d.followUpDate),
    totalAmount: d.totalAmount ?? 0,
    itineraries: (d.itineraries || []).map((r) => {
      const { tourEnquiry: _e, ...rest } = r;
      return {
        ...emptyItin(),
        ...rest,
        travelDate: toInputDate(r.travelDate),
      };
    }),
  };
}

function TourEnquiryPage() {
  const [list, setList] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [form, setForm] = useState(emptyEnquiry);
  const [editingId, setEditingId] = useState(null);
  const [saving, setSaving] = useState(false);
  const [modalOpen, setModalOpen] = useState(false);
  const [tourPickerOpen, setTourPickerOpen] = useState(false);
  const [toursPickerList, setToursPickerList] = useState([]);
  const [tourPickerListLoading, setTourPickerListLoading] = useState(false);
  const [tourPickLoading, setTourPickLoading] = useState(false);
  const [drivers, setDrivers] = useState([]);
  const [vehicles, setVehicles] = useState([]);
  const [editLoading, setEditLoading] = useState(false);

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
      const data = await tourRequest("/tour-enquiries", { method: "GET" });
      setList(Array.isArray(data) ? data : []);
    } catch (e) {
      setError(e.message || "Failed to load tour enquiries");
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
    setForm(emptyEnquiry());
    setEditingId(null);
  };

  const closeModal = () => {
    resetForm();
    setModalOpen(false);
    setTourPickerOpen(false);
    setToursPickerList([]);
    setTourPickLoading(false);
    setEditLoading(false);
  };

  const openAdd = () => {
    resetForm();
    setEditLoading(false);
    setModalOpen(true);
  };

  const openTourPicker = useCallback(async () => {
    setTourPickerOpen(true);
    setToursPickerList([]);
    setTourPickerListLoading(true);
    try {
      const data = await tourRequest("/tour-details", { method: "GET" });
      setToursPickerList(Array.isArray(data) ? data : []);
    } catch (e) {
      setError(e.message || "Failed to load tours");
      setTourPickerOpen(false);
    } finally {
      setTourPickerListLoading(false);
    }
  }, []);

  const handlePickTour = useCallback(async (tourRow) => {
    const id = tourRow.tourDetailId;
    setTourPickLoading(true);
    setError(null);
    try {
      const detail = await tourRequest(`/tour-details/${id}/with-itinerary`, {
        method: "GET",
      });
      setForm((prev) => ({
        ...prev,
        tourDetailId: detail.tourDetailId ?? id,
        country: detail.tourCountry || prev.country,
        city: detail.tourCity || prev.city,
        nofDays: detail.nofDays ?? prev.nofDays,
        totalAmount:
          detail.offerPrice ?? detail.actualPrice ?? prev.totalAmount,
        itineraries: (detail.itenaryDetails || []).map(
          mapTourDetailItenaryToEnquiryItin
        ),
      }));
      setTourPickerOpen(false);
    } catch (e) {
      setError(e.message || "Failed to load tour details");
    } finally {
      setTourPickLoading(false);
    }
  }, []);

  const closeTourPicker = () => {
    if (tourPickLoading) return;
    setTourPickerOpen(false);
  };

  const onChange = (e) => {
    const { name, value, type, checked } = e.target;
    if (type === "checkbox") {
      setForm((f) => ({ ...f, [name]: checked }));
      return;
    }
    const n = type === "number" ? (value === "" ? "" : parseFloat(value)) : value;
    setForm((f) => ({ ...f, [name]: n }));
  };

  const onItinChange = (index, e) => {
    const { name, value, type } = e.target;
    const n = type === "number" ? (value === "" ? 0 : parseFloat(value)) : value;
    setForm((f) => {
      const next = [...(f.itineraries || [])];
      next[index] = { ...next[index], [name]: n };
      return { ...f, itineraries: next };
    });
  };

  const addItin = () => {
    setForm((f) => ({
      ...f,
      itineraries: [...(f.itineraries || []), emptyItin()],
    }));
  };

  const removeItin = (index) => {
    setForm((f) => ({
      ...f,
      itineraries: f.itineraries.filter((_, i) => i !== index),
    }));
  };

  const buildBody = (forSave) => {
    const f = { ...form };
    f.tourEnquiryId = editingId || 0;
    f.tourDetailId = parseInt(f.tourDetailId, 10) || 0;
    f.status = parseInt(f.status, 10) || 1;
    f.nofDays = parseInt(f.nofDays, 10) || 0;
    f.nofAdult = parseInt(f.nofAdult, 10) || 0;
    f.nofChild = parseInt(f.nofChild, 10) || 0;
    f.nofInfant = parseInt(f.nofInfant, 10) || 0;
    f.totalAmount = parseFloat(f.totalAmount) || 0;
    f.includingFlight = Boolean(f.includingFlight);
    f.includingHotel = Boolean(f.includingHotel);
    f.itineraries = (f.itineraries || []).map((row) => ({
      ...row,
      dayOrdinal: parseInt(row.dayOrdinal, 10) || 0,
      service: parseInt(row.service, 10) || 0,
      driverId: parseInt(row.driverId, 10) || 0,
      vehicleId: parseInt(row.vehicleId, 10) || 0,
      hotelName: parseInt(row.hotelName, 10) || 0,
      cost: parseFloat(row.cost) || 0,
      totalCost: parseFloat(row.totalCost) || 0,
      tourEnquiryItineraryId: parseInt(row.tourEnquiryItineraryId, 10) || 0,
    }));
    if (forSave) {
      return prepareTourEnquiryForSave(f);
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
        await tourRequest(`/tour-enquiries/${editingId}`, {
          method: "PUT",
          body: { ...body, tourEnquiryId: editingId },
        });
      } else {
        body.tourEnquiryId = 0;
        await tourRequest("/tour-enquiries", { method: "POST", body });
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
    const id = row.tourEnquiryId;
    setEditingId(id);
    setError(null);
    setModalOpen(true);
    setEditLoading(true);
    setForm(emptyEnquiry());
    try {
      const data = await tourRequest(`/tour-enquiries/${id}/details`, {
        method: "GET",
      });
      setForm(normalizeEnquiryFromApi(data));
    } catch (e) {
      setError(e.message || "Failed to load tour enquiry details");
      closeModal();
    } finally {
      setEditLoading(false);
    }
  };

  const onDelete = async (id) => {
    if (!window.confirm("Delete this tour enquiry?")) return;
    setError(null);
    try {
      await tourRequest(`/tour-enquiries/${id}`, { method: "DELETE" });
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
        title={editingId ? "Edit tour enquiry" : "Add tour enquiry"}
        wide
      >
        {editLoading && editingId ? (
          <div className="py-12 text-center text-gray-600 text-sm">
            Loading enquiry details…
          </div>
        ) : null}
        <form
          onSubmit={onSubmit}
          className={`space-y-4 ${editLoading && editingId ? "hidden" : ""}`}
        >
          <div className="grid grid-cols-1 sm:grid-cols-2 gap-3">
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Tour detail ID
              </label>
              <input
                name="tourDetailId"
                type="number"
                value={form.tourDetailId ?? ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Enquiry date
              </label>
              <input
                name="enquiryDate"
                type="date"
                value={form.enquiryDate || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Agent name
              </label>
              <input
                name="agentName"
                value={form.agentName || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Status
              </label>
              <select
                name="status"
                value={form.status ?? 1}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              >
                {ENQUIRY_STATUS.map((o) => (
                  <option key={o.value} value={o.value}>
                    {o.label}
                  </option>
                ))}
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Country
              </label>
              <input
                name="country"
                value={form.country || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                City
              </label>
              <input
                name="city"
                value={form.city || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Travel date
              </label>
              <input
                name="travelDate"
                type="date"
                value={form.travelDate || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Follow-up date
              </label>
              <input
                name="followUpDate"
                type="date"
                value={form.followUpDate || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Number of days
              </label>
              <input
                name="nofDays"
                type="number"
                value={form.nofDays ?? ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                Total amount
              </label>
              <input
                name="totalAmount"
                type="number"
                step="0.01"
                value={form.totalAmount ?? ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
            {["nofAdult", "nofChild", "nofInfant"].map((name) => (
              <div key={name}>
                <label className="block text-sm font-medium text-gray-700 mb-1">
                  {name.replace("nof", "No. of ")}
                </label>
                <input
                  name={name}
                  type="number"
                  value={form[name] ?? ""}
                  onChange={onChange}
                  className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
                />
              </div>
            ))}
          </div>
          <div className="flex flex-wrap items-center gap-4">
            <label className="inline-flex items-center gap-2 text-sm">
              <input
                name="includingFlight"
                type="checkbox"
                checked={!!form.includingFlight}
                onChange={onChange}
              />
              Including flight
            </label>
            <label className="inline-flex items-center gap-2 text-sm">
              <input
                name="includingHotel"
                type="checkbox"
                checked={!!form.includingHotel}
                onChange={onChange}
              />
              Including hotel
            </label>
            <button
              type="button"
              onClick={openTourPicker}
              className="px-3 py-1.5 rounded-md text-sm font-medium border border-indigo-600 text-indigo-600 hover:bg-indigo-50"
            >
              Tours
            </button>
          </div>

          <div>
            <div className="flex items-center justify-between mb-2">
              <h3 className="text-sm font-medium text-gray-800">Itinerary</h3>
              <button
                type="button"
                onClick={addItin}
                className="text-sm text-indigo-600"
              >
                + Add row
              </button>
            </div>
            {(form.itineraries || []).map((row, i) => {
              const driverIdNum = Number(row.driverId);
              const driverIdOk =
                driverIdNum !== 0 && !Number.isNaN(driverIdNum);
              const vehicleIdNum = Number(row.vehicleId);
              const vehicleIdOk =
                vehicleIdNum !== 0 && !Number.isNaN(vehicleIdNum);

              return (
              <div
                key={i}
                className="border border-gray-200 rounded-lg p-4 mb-3 space-y-2 bg-gray-50"
              >
                <div className="flex justify-between">
                  <span className="text-sm font-medium">Itinerary {i + 1}</span>
                  <button
                    type="button"
                    onClick={() => removeItin(i)}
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
                      onChange={(e) => onItinChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    />
                  </div>
                  <div>
                    <label className="text-xs text-gray-600">Travel date</label>
                    <input
                      name="travelDate"
                      type="date"
                      value={row.travelDate || ""}
                      onChange={(e) => onItinChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    />
                  </div>
                  <div>
                    <label className="text-xs text-gray-600">Service</label>
                    <select
                      name="service"
                      value={row.service ?? 1}
                      onChange={(e) => onItinChange(i, e)}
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
                    <label className="text-xs text-gray-600">Hotel (ID)</label>
                    <input
                      name="hotelName"
                      type="number"
                      value={row.hotelName ?? ""}
                      onChange={(e) => onItinChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    />
                  </div>
                </div>
                <div className="grid grid-cols-1 sm:grid-cols-2 gap-2">
                  <div>
                    <label className="text-xs text-gray-600">Driver</label>
                    <select
                      name="driverId"
                      value={driverIdOk ? String(driverIdNum) : ""}
                      onChange={(e) => onItinChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    >
                      <option value="">Select driver</option>
                      {driverIdOk &&
                        !drivers.some(
                          (d) => Number(d.driverId) === driverIdNum
                        ) && (
                          <option value={driverIdNum}>
                            ID {driverIdNum} (not in list)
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
                      value={vehicleIdOk ? String(vehicleIdNum) : ""}
                      onChange={(e) => onItinChange(i, e)}
                      className="w-full border rounded px-2 py-1 text-sm"
                    >
                      <option value="">Select vehicle</option>
                      {vehicleIdOk &&
                        !vehicles.some(
                          (v) => Number(v.vehicleId) === vehicleIdNum
                        ) && (
                          <option value={vehicleIdNum}>
                            ID {vehicleIdNum} (not in list)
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
                          onChange={(e) => onItinChange(i, e)}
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
                        onChange={(e) => onItinChange(i, e)}
                        className="w-full border rounded px-2 py-1 text-sm"
                      />
                    </div>
                  ))}
                </div>
              </div>
              );
            })}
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

      <TourModal
        open={tourPickerOpen}
        onClose={closeTourPicker}
        title="Select a tour"
        wide
      >
        {tourPickerListLoading ? (
          <p className="text-gray-600 text-sm py-6 text-center">Loading tours…</p>
        ) : toursPickerList.length === 0 ? (
          <p className="text-gray-500 text-sm py-6 text-center">
            No tours available. Create tours under Tours first.
          </p>
        ) : (
          <div className="space-y-2 max-h-[60vh] overflow-y-auto">
            {tourPickLoading && (
              <p className="text-sm text-indigo-600 text-center py-2">
                Loading itinerary…
              </p>
            )}
            <ul className="divide-y divide-gray-100 border border-gray-200 rounded-lg">
              {toursPickerList.map((t) => (
                <li
                  key={t.tourDetailId}
                  className="flex flex-wrap items-center justify-between gap-2 px-3 py-2 text-sm"
                >
                  <div>
                    <span className="font-medium text-gray-900">{t.tourName}</span>
                    <span className="text-gray-600">
                      {" "}
                      — {t.tourCity}, {t.tourCountry} · {t.nofDays} day(s)
                    </span>
                  </div>
                  <button
                    type="button"
                    disabled={tourPickLoading}
                    onClick={() => handlePickTour(t)}
                    className="shrink-0 px-3 py-1 bg-indigo-600 text-white rounded-md text-xs font-medium disabled:opacity-50 hover:bg-indigo-700"
                  >
                    Use this tour
                  </button>
                </li>
              ))}
            </ul>
          </div>
        )}
      </TourModal>

      <div className="bg-white rounded-xl shadow-lg p-6 overflow-x-auto">
        <div className="flex flex-wrap items-center justify-between gap-3 mb-4">
          <h2 className="text-lg font-semibold text-gray-800 m-0">Tour enquiries</h2>
          <button
            type="button"
            onClick={openAdd}
            className="px-4 py-2 bg-indigo-600 text-white rounded-md text-sm font-medium hover:bg-indigo-700"
          >
            Add tour enquiry
          </button>
        </div>
        {loading ? (
          <p className="text-gray-500">Loading…</p>
        ) : list.length === 0 ? (
          <p className="text-gray-500">No enquiries yet. Click &quot;Add tour enquiry&quot; to create one.</p>
        ) : (
          <table className="min-w-full text-sm">
            <thead>
              <tr className="border-b text-left text-gray-600">
                <th className="py-2 pr-2">ID</th>
                <th className="py-2 pr-2">Agent</th>
                <th className="py-2 pr-2">City</th>
                <th className="py-2 pr-2">Status</th>
                <th className="py-2 pr-2">Follow-up</th>
                <th className="py-2 pr-2">Amount</th>
                <th className="py-2">Actions</th>
              </tr>
            </thead>
            <tbody>
              {list.map((q) => (
                <tr key={q.tourEnquiryId} className="border-b border-gray-100">
                  <td className="py-2 pr-2">{q.tourEnquiryId}</td>
                  <td className="py-2 pr-2">{q.agentName}</td>
                  <td className="py-2 pr-2">
                    {q.city}, {q.country}
                  </td>
                  <td className="py-2 pr-2">
                    {ENQUIRY_STATUS.find((s) => s.value === q.status)?.label ||
                      q.status}
                  </td>
                  <td className="py-2 pr-2 whitespace-nowrap">
                    {q.followUpDate
                      ? toInputDate(q.followUpDate)
                      : "—"}
                  </td>
                  <td className="py-2 pr-2">{q.totalAmount}</td>
                  <td className="py-2 whitespace-nowrap">
                    <button
                      type="button"
                      onClick={() => onEdit(q)}
                      className="text-indigo-600 mr-2"
                    >
                      Edit
                    </button>
                    <button
                      type="button"
                      onClick={() => onDelete(q.tourEnquiryId)}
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

export default TourEnquiryPage;
