import { API_ENDPOINTS } from "../../config/api";

const base = () => API_ENDPOINTS.TOUR_OPS_BASE;

/**
 * @param {string} path - e.g. "/drivers" or "/drivers/1"
 * @param {RequestInit} options
 */
export async function tourRequest(path, options = {}) {
  const { method = "GET", body, headers: hdr = {} } = options;
  /** @type {RequestInit} */
  const init = {
    method,
    headers: {
      "Content-Type": "application/json",
      Accept: "application/json",
      ...hdr,
    },
  };
  if (body !== undefined) {
    init.body = JSON.stringify(body);
  }
  const res = await fetch(`${base()}${path}`, init);
  if (res.status === 204) {
    return null;
  }
  if (!res.ok) {
    const t = await res.text();
    throw new Error(t || `${res.status} ${res.statusText}`);
  }
  const text = await res.text();
  return text ? JSON.parse(text) : null;
}

export function stripTourEnquiryItinerary(row) {
  if (!row || typeof row !== "object") return row;
  const { tourEnquiry, ...rest } = row;
  return rest;
}

export function stripTourItenaryDetail(row) {
  if (!row || typeof row !== "object") return row;
  const { tourDetail, ...rest } = row;
  return rest;
}

export function prepareTourEnquiryForSave(enquiry) {
  const e = { ...enquiry };
  e.itineraries = (e.itineraries || []).map(stripTourEnquiryItinerary);
  return e;
}

export function prepareTourDetailForSave(detail) {
  const d = { ...detail };
  d.itenaryDetails = (d.itenaryDetails || []).map(stripTourItenaryDetail);
  return d;
}
