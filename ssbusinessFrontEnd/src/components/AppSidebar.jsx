import { useState, useEffect } from "react";
import { NavLink, useLocation, useNavigate } from "react-router-dom";
import "./Dashboard.css";

const TOUR_CHILDREN = [
  { to: "/tour/enquiry", label: "Tour Enquiry" },
  { to: "/tour/enquiry-status", label: "Enquiry Status" },
  { to: "/tour/tours", label: "Tours" },
  { to: "/tour/driver", label: "Driver" },
  { to: "/tour/vehicle", label: "Vehicle" },
];

const MAIN_LINKS = [
  { to: "/dashboard", label: "Dashboard", icon: "📊", end: true },
  { to: "/expense", label: "Expense", icon: "💰", end: true },
  { to: "/generalentry", label: "General Entry", icon: "📝", end: true },
  { to: "/invoice", label: "Invoice", icon: "🧾", end: true },
  { to: "/payment", label: "Payment", icon: "💳", end: true },
  { to: "/purchase", label: "Purchase", icon: "🛒", end: true },
  { to: "/receivedmoney", label: "Received Money", icon: "💵", end: true },
];

const ADMIN_LINKS = [
  { to: "/users", label: "Users", icon: "👥", end: true },
  { to: "/category", label: "Category", icon: "📂", end: true },
];

/**
 * Main app navigation: "Menu" section with primary links as sub-items,
 * Tour as expandable sub-menu, optional Admin links.
 */
function AppSidebar() {
  const location = useLocation();
  const navigate = useNavigate();
  const [userData, setUserData] = useState(null);
  const [tourOpen, setTourOpen] = useState(() =>
    location.pathname.startsWith("/tour")
  );

  useEffect(() => {
    const raw = localStorage.getItem("userData");
    if (raw) {
      try {
        setUserData(JSON.parse(raw));
      } catch {
        setUserData(null);
      }
    } else {
      setUserData(null);
    }
  }, [location.pathname]);

  useEffect(() => {
    if (location.pathname.startsWith("/tour")) {
      setTourOpen(true);
    }
  }, [location.pathname]);

  const inTour = location.pathname.startsWith("/tour");
  const isAdmin = userData?.userType === 1;

  return (
    <aside className="sidebar">
      <div className="sidebar-header">
        <h2>SS Business</h2>
      </div>

      <nav className="sidebar-nav" aria-label="Main menu">
        <div className="sidebar-section-title">Menu</div>
        <div className="menu-submenu">
          <ul className="menu-list">
            {MAIN_LINKS.slice(0, 1).map((link) => (
              <li key={link.to} className="menu-item menu-item--sub">
                <NavLink
                  to={link.to}
                  end={link.end}
                  className={({ isActive }) =>
                    `menu-sublink${isActive ? " menu-sublink--active" : ""}`
                  }
                >
                  <span className="menu-icon">{link.icon}</span>
                  <span className="menu-label">{link.label}</span>
                </NavLink>
              </li>
            ))}

            <li
              className={`menu-item menu-item--sub menu-item--parent${
                inTour ? " active" : ""
              }`}
            >
              <button
                type="button"
                className="menu-button menu-button--tour"
                onClick={() => {
                  setTourOpen((o) => !o);
                  if (!inTour) navigate("/tour");
                }}
                aria-expanded={tourOpen}
              >
                <span className="menu-icon">🗺️</span>
                <span className="menu-label">Tour</span>
                <span
                  className={`menu-chevron${tourOpen ? " menu-chevron--open" : ""}`}
                  aria-hidden
                >
                  ▼
                </span>
              </button>
              {tourOpen && (
                <ul className="menu-tour-children" role="list">
                  {TOUR_CHILDREN.map((item) => (
                    <li key={item.to}>
                      <NavLink
                        to={item.to}
                        end
                        className={({ isActive }) =>
                          `menu-sublink menu-sublink--nested${
                            isActive ? " menu-sublink--active" : ""
                          }`
                        }
                      >
                        {item.label}
                      </NavLink>
                    </li>
                  ))}
                </ul>
              )}
            </li>

            {MAIN_LINKS.slice(1).map((link) => (
              <li key={link.to} className="menu-item menu-item--sub">
                <NavLink
                  to={link.to}
                  end={link.end}
                  className={({ isActive }) =>
                    `menu-sublink${isActive ? " menu-sublink--active" : ""}`
                  }
                >
                  <span className="menu-icon">{link.icon}</span>
                  <span className="menu-label">{link.label}</span>
                </NavLink>
              </li>
            ))}

            {isAdmin && (
              <li className="menu-item menu-item--section" key="admin-block">
                <div className="sidebar-section-title sidebar-section-title--inlist">
                  Admin
                </div>
                <ul className="menu-list menu-list--admin">
                  {ADMIN_LINKS.map((link) => (
                    <li key={link.to} className="menu-item menu-item--sub">
                      <NavLink
                        to={link.to}
                        end={link.end}
                        className={({ isActive }) =>
                          `menu-sublink${isActive ? " menu-sublink--active" : ""}`
                        }
                      >
                        <span className="menu-icon">{link.icon}</span>
                        <span className="menu-label">{link.label}</span>
                      </NavLink>
                    </li>
                  ))}
                </ul>
              </li>
            )}
          </ul>
        </div>
      </nav>
    </aside>
  );
}

export default AppSidebar;
