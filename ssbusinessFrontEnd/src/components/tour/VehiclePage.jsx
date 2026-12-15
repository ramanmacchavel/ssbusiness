import { useState, useEffect, useCallback } from "react";
import { tourRequest } from "./tourApi";
import TourModal from "./TourModal";

const emptyForm = {
  vehicleType: "",
  vehicleBrand: "",
  model: "",
  fuelType: "",
  currentOdoMeter: "",
  lastDrivenBy: "",
  lastServiceDoneOn: "",
  lastServiceKms: "",
};

function VehiclePage() {
  const [list, setList] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [form, setForm] = useState(emptyForm);
  const [editingId, setEditingId] = useState(null);
  const [saving, setSaving] = useState(false);
  const [modalOpen, setModalOpen] = useState(false);

  const load = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await tourRequest("/vehicles", { method: "GET" });
      setList(Array.isArray(data) ? data : []);
    } catch (e) {
      setError(e.message || "Failed to load vehicles");
      setList([]);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    load();
  }, [load]);

  const resetForm = () => {
    setForm(emptyForm);
    setEditingId(null);
  };

  const closeModal = () => {
    resetForm();
    setModalOpen(false);
  };

  const openAdd = () => {
    resetForm();
    setModalOpen(true);
  };

  const onChange = (e) => {
    const { name, value } = e.target;
    setForm((f) => ({ ...f, [name]: value }));
  };

  const onSubmit = async (e) => {
    e.preventDefault();
    setSaving(true);
    setError(null);
    try {
      const body = { ...form, vehicleId: 0 };
      if (editingId) {
        await tourRequest(`/vehicles/${editingId}`, {
          method: "PUT",
          body: { ...form, vehicleId: editingId },
        });
      } else {
        await tourRequest("/vehicles", { method: "POST", body });
      }
      closeModal();
      await load();
    } catch (e) {
      setError(e.message || "Save failed");
    } finally {
      setSaving(false);
    }
  };

  const onEdit = (row) => {
    setEditingId(row.vehicleId);
    setForm({
      vehicleType: row.vehicleType || "",
      vehicleBrand: row.vehicleBrand || "",
      model: row.model || "",
      fuelType: row.fuelType || "",
      currentOdoMeter: row.currentOdoMeter || "",
      lastDrivenBy: row.lastDrivenBy || "",
      lastServiceDoneOn: row.lastServiceDoneOn || "",
      lastServiceKms: row.lastServiceKms || "",
    });
    setModalOpen(true);
  };

  const onDelete = async (id) => {
    if (!window.confirm("Delete this vehicle?")) return;
    setError(null);
    try {
      await tourRequest(`/vehicles/${id}`, { method: "DELETE" });
      if (editingId === id) closeModal();
      await load();
    } catch (e) {
      setError(e.message || "Delete failed");
    }
  };

  return (
    <div className="max-w-5xl mx-auto px-4">
      {error && (
        <div className="mb-4 p-3 rounded-lg bg-red-50 text-red-800 text-sm border border-red-200">
          {error}
        </div>
      )}

      <div className="bg-white rounded-xl shadow-lg p-6 overflow-x-auto">
        <div className="flex flex-wrap items-center justify-between gap-3 mb-4">
          <h2 className="text-lg font-semibold text-gray-800 m-0">Vehicles</h2>
          <button
            type="button"
            onClick={openAdd}
            className="px-4 py-2 bg-indigo-600 text-white rounded-md text-sm font-medium hover:bg-indigo-700"
          >
            Add vehicle
          </button>
        </div>

        {loading ? (
          <p className="text-gray-500">Loading…</p>
        ) : list.length === 0 ? (
          <p className="text-gray-500">No vehicles yet. Click &quot;Add vehicle&quot; to create one.</p>
        ) : (
          <table className="min-w-full text-sm">
            <thead>
              <tr className="border-b text-left text-gray-600">
                <th className="py-2 pr-2">Type</th>
                <th className="py-2 pr-2">Brand / Model</th>
                <th className="py-2 pr-2">Fuel</th>
                <th className="py-2">Actions</th>
              </tr>
            </thead>
            <tbody>
              {list.map((v) => (
                <tr key={v.vehicleId} className="border-b border-gray-100">
                  <td className="py-2 pr-2">{v.vehicleType}</td>
                  <td className="py-2 pr-2">
                    {v.vehicleBrand} {v.model}
                  </td>
                  <td className="py-2 pr-2">{v.fuelType}</td>
                  <td className="py-2 whitespace-nowrap">
                    <button
                      type="button"
                      onClick={() => onEdit(v)}
                      className="text-indigo-600 mr-2"
                    >
                      Edit
                    </button>
                    <button
                      type="button"
                      onClick={() => onDelete(v.vehicleId)}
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

      <TourModal
        open={modalOpen}
        onClose={closeModal}
        title={editingId ? "Edit vehicle" : "Add vehicle"}
      >
        <form onSubmit={onSubmit} className="space-y-3">
          {[
            ["vehicleType", "Vehicle type"],
            ["vehicleBrand", "Brand"],
            ["model", "Model"],
            ["fuelType", "Fuel type"],
            ["currentOdoMeter", "Current odometer"],
            ["lastDrivenBy", "Last driven by"],
            ["lastServiceDoneOn", "Last service on"],
            ["lastServiceKms", "Last service (km)"],
          ].map(([name, label]) => (
            <div key={name}>
              <label className="block text-sm font-medium text-gray-700 mb-1">
                {label}
              </label>
              <input
                name={name}
                value={form[name] || ""}
                onChange={onChange}
                className="w-full border border-gray-300 rounded-md px-3 py-2 text-sm"
              />
            </div>
          ))}
          <div className="flex gap-2 pt-2">
            <button
              type="submit"
              disabled={saving}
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
    </div>
  );
}

export default VehiclePage;
