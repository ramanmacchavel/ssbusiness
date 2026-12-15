import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { API_ENDPOINTS } from "../config/api";
import AppSidebar from "./AppSidebar";
import "./Dashboard.css";

function Dashboard() {
  const navigate = useNavigate();
  const [userData, setUserData] = useState(null);
  const [dashboardData, setDashboardData] = useState({
    totalExpenses: 0,
    totalInvoices: 0,
    totalPayments: 0,
    totalPurchases: 0,
    totalReceivedMoney: 0,
    recentTransactions: [],
    categoryStats: [],
    monthlyTrends: [],
  });
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const storedUserData = localStorage.getItem("userData");
    if (storedUserData) {
      try {
        const parsedUserData = JSON.parse(storedUserData);
        setUserData(parsedUserData);
        fetchDashboardData();
      } catch (error) {
        console.error("Error parsing user data:", error);
        navigate("/");
      }
    } else {
      navigate("/");
    }
  }, [navigate]);

  const fetchDashboardData = async () => {
    setIsLoading(true);

    // Initialize empty arrays for all data types
    let expenses = [];
    let invoices = [];
    let payments = [];
    let purchases = [];
    let receivedMoney = [];

    // Only fetch expenses for now to test if the API works
    try {
      const expenseResponse = await fetch(API_ENDPOINTS.LIST_EXPENSE, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({ categoryId: 0, userId: userData?.userDataId }),
      });

      console.log("Dashboard Expense Response status:", expenseResponse.status);

      if (expenseResponse.ok) {
        const result = await expenseResponse.json();
        console.log("Dashboard Expense Response:", result);
        expenses = result.data || result || [];
      } else {
        console.error("Failed to fetch expenses for dashboard");
        expenses = [];
      }
    } catch (error) {
      console.error("Error fetching expenses for dashboard:", error);
      expenses = [];
    }

    // For now, set other data to empty arrays until we confirm the APIs work
    invoices = [];
    payments = [];
    purchases = [];
    receivedMoney = [];

    // Calculate totals
    const totalExpenses = expenses.reduce(
      (sum, exp) => sum + (parseFloat(exp.total) || 0),
      0
    );
    const totalInvoices = invoices.reduce(
      (sum, inv) => sum + (parseFloat(inv.total) || 0),
      0
    );
    const totalPayments = payments.reduce(
      (sum, pay) => sum + (parseFloat(pay.total) || 0),
      0
    );
    const totalPurchases = purchases.reduce(
      (sum, pur) => sum + (parseFloat(pur.total) || 0),
      0
    );
    const totalReceivedMoney = receivedMoney.reduce(
      (sum, rec) => sum + (parseFloat(rec.total) || 0),
      0
    );

    // Get recent transactions (last 10)
    const allTransactions = [
      ...expenses.map((e) => ({ ...e, type: "Expense", date: e.expenseDate })),
      ...invoices.map((i) => ({ ...i, type: "Invoice", date: i.invoiceDate })),
      ...payments.map((p) => ({ ...p, type: "Payment", date: p.paymentDate })),
      ...purchases.map((p) => ({
        ...p,
        type: "Purchase",
        date: p.purchaseDate,
      })),
      ...receivedMoney.map((r) => ({
        ...r,
        type: "Received Money",
        date: r.receivedDate,
      })),
    ]
      .sort((a, b) => new Date(b.date) - new Date(a.date))
      .slice(0, 10);

    // Category statistics
    const categoryStats = [
      { name: "Expenses", value: totalExpenses, color: "#ef4444" },
      { name: "Invoices", value: totalInvoices, color: "#3b82f6" },
      { name: "Payments", value: totalPayments, color: "#10b981" },
      { name: "Purchases", value: totalPurchases, color: "#f59e0b" },
      { name: "Received Money", value: totalReceivedMoney, color: "#8b5cf6" },
    ];

    // Monthly trends (last 6 months)
    const monthlyTrends = generateMonthlyTrends(allTransactions);

    setDashboardData({
      totalExpenses,
      totalInvoices,
      totalPayments,
      totalPurchases,
      totalReceivedMoney,
      recentTransactions: allTransactions,
      categoryStats,
      monthlyTrends,
    });

    setIsLoading(false);
  };

  const generateMonthlyTrends = (transactions) => {
    const months = [];
    const now = new Date();
    for (let i = 5; i >= 0; i--) {
      const date = new Date(now.getFullYear(), now.getMonth() - i, 1);
      months.push({
        month: date.toLocaleDateString("en-US", {
          month: "short",
          year: "numeric",
        }),
        expenses: 0,
        income: 0,
      });
    }

    transactions.forEach((transaction) => {
      const date = new Date(transaction.date);
      const monthIndex = months.findIndex((m) => {
        const mDate = new Date(m.month);
        return (
          mDate.getMonth() === date.getMonth() &&
          mDate.getFullYear() === date.getFullYear()
        );
      });

      if (monthIndex !== -1) {
        const amount = parseFloat(transaction.total) || 0;
        if (transaction.type === "Expense" || transaction.type === "Purchase") {
          months[monthIndex].expenses += amount;
        } else {
          months[monthIndex].income += amount;
        }
      }
    });

    return months;
  };

  const handleLogout = () => {
    localStorage.removeItem("userData");
    console.log("User logged out, localStorage cleared");
    navigate("/");
  };

  const formatCurrency = (amount) => {
    return new Intl.NumberFormat("en-US", {
      style: "currency",
      currency: "AED",
    }).format(amount);
  };

  const getTypeColor = (type) => {
    const colors = {
      Expense: "bg-red-100 text-red-800",
      Invoice: "bg-blue-100 text-blue-800",
      Payment: "bg-green-100 text-green-800",
      Purchase: "bg-yellow-100 text-yellow-800",
      "Received Money": "bg-purple-100 text-purple-800",
    };
    return colors[type] || "bg-gray-100 text-gray-800";
  };

  if (isLoading) {
    return (
      <div className="dashboard-container">
        <AppSidebar />
        <div className="main-content">
          <header className="dashboard-header">
            <div className="header-content">
              <div>
                <h1>Dashboard</h1>
                {userData && (
                  <p
                    style={{
                      color: "#6b7280",
                      fontSize: "0.875rem",
                      marginTop: "4px",
                    }}
                  >
                    Welcome back, {userData.userName}!
                  </p>
                )}
              </div>
              <button className="logout-button" onClick={handleLogout}>
                Logout
              </button>
            </div>
          </header>
          <main className="dashboard-main">
            <div className="flex items-center justify-center h-64">
              <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500"></div>
              <span className="ml-3 text-gray-600">
                Loading dashboard data...
              </span>
            </div>
          </main>
        </div>
      </div>
    );
  }

  return (
    <div className="dashboard-container">
      <AppSidebar />

      {/* Main Content */}
      <div className="main-content">
        <header className="dashboard-header">
          <div className="header-content">
            <div>
              <h1>Dashboard</h1>
              {userData && (
                <p
                  style={{
                    color: "#6b7280",
                    fontSize: "0.875rem",
                    marginTop: "4px",
                  }}
                >
                  Welcome back, {userData.userName}!
                </p>
              )}
            </div>
            <button className="logout-button" onClick={handleLogout}>
              Logout
            </button>
          </div>
        </header>

        <main className="dashboard-main">
          <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
            {/* Summary Cards */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-5 gap-6 mb-8">
              <div className="bg-white rounded-xl shadow-lg p-6 border-l-4 border-red-500">
                <div className="flex items-center">
                  <div className="p-3 rounded-full bg-red-100">
                    <span className="text-2xl">💰</span>
                  </div>
                  <div className="ml-4">
                    <p className="text-sm font-medium text-gray-600">
                      Total Expenses
                    </p>
                    <p className="text-2xl font-bold text-gray-900">
                      {formatCurrency(dashboardData.totalExpenses)}
                    </p>
                  </div>
                </div>
              </div>

              <div className="bg-white rounded-xl shadow-lg p-6 border-l-4 border-blue-500">
                <div className="flex items-center">
                  <div className="p-3 rounded-full bg-blue-100">
                    <span className="text-2xl">🧾</span>
                  </div>
                  <div className="ml-4">
                    <p className="text-sm font-medium text-gray-600">
                      Total Invoices
                    </p>
                    <p className="text-2xl font-bold text-gray-900">
                      {formatCurrency(dashboardData.totalInvoices)}
                    </p>
                  </div>
                </div>
              </div>

              <div className="bg-white rounded-xl shadow-lg p-6 border-l-4 border-green-500">
                <div className="flex items-center">
                  <div className="p-3 rounded-full bg-green-100">
                    <span className="text-2xl">💳</span>
                  </div>
                  <div className="ml-4">
                    <p className="text-sm font-medium text-gray-600">
                      Total Payments
                    </p>
                    <p className="text-2xl font-bold text-gray-900">
                      {formatCurrency(dashboardData.totalPayments)}
                    </p>
                  </div>
                </div>
              </div>

              <div className="bg-white rounded-xl shadow-lg p-6 border-l-4 border-yellow-500">
                <div className="flex items-center">
                  <div className="p-3 rounded-full bg-yellow-100">
                    <span className="text-2xl">🛒</span>
                  </div>
                  <div className="ml-4">
                    <p className="text-sm font-medium text-gray-600">
                      Total Purchases
                    </p>
                    <p className="text-2xl font-bold text-gray-900">
                      {formatCurrency(dashboardData.totalPurchases)}
                    </p>
                  </div>
                </div>
              </div>

              <div className="bg-white rounded-xl shadow-lg p-6 border-l-4 border-purple-500">
                <div className="flex items-center">
                  <div className="p-3 rounded-full bg-purple-100">
                    <span className="text-2xl">💵</span>
                  </div>
                  <div className="ml-4">
                    <p className="text-sm font-medium text-gray-600">
                      Received Money
                    </p>
                    <p className="text-2xl font-bold text-gray-900">
                      {formatCurrency(dashboardData.totalReceivedMoney)}
                    </p>
                  </div>
                </div>
              </div>
            </div>

            {/* Charts Section */}
            <div className="grid grid-cols-1 lg:grid-cols-2 gap-8 mb-8">
              {/* Category Distribution Chart */}
              <div className="bg-white rounded-xl shadow-lg p-6">
                <h3 className="text-lg font-semibold text-gray-800 mb-4">
                  Financial Overview
                </h3>
                <div className="space-y-4">
                  {dashboardData.categoryStats.map((stat, index) => (
                    <div
                      key={index}
                      className="flex items-center justify-between"
                    >
                      <div className="flex items-center">
                        <div
                          className="w-4 h-4 rounded-full mr-3"
                          style={{ backgroundColor: stat.color }}
                        ></div>
                        <span className="text-sm font-medium text-gray-700">
                          {stat.name}
                        </span>
                      </div>
                      <span className="text-sm font-semibold text-gray-900">
                        {formatCurrency(stat.value)}
                      </span>
                    </div>
                  ))}
                </div>
              </div>

              {/* Monthly Trends Chart */}
              <div className="bg-white rounded-xl shadow-lg p-6">
                <h3 className="text-lg font-semibold text-gray-800 mb-4">
                  Monthly Trends (Last 6 Months)
                </h3>
                <div className="space-y-3">
                  {dashboardData.monthlyTrends.map((trend, index) => (
                    <div
                      key={index}
                      className="flex items-center justify-between p-3 bg-gray-50 rounded-lg"
                    >
                      <span className="text-sm font-medium text-gray-700">
                        {trend.month}
                      </span>
                      <div className="flex space-x-4">
                        <span className="text-sm text-red-600">
                          Exp: {formatCurrency(trend.expenses)}
                        </span>
                        <span className="text-sm text-green-600">
                          Inc: {formatCurrency(trend.income)}
                        </span>
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            </div>

            {/* Recent Transactions */}
            <div className="bg-white rounded-xl shadow-lg p-6">
              <h3 className="text-lg font-semibold text-gray-800 mb-4">
                Recent Transactions
              </h3>
              <div className="overflow-x-auto">
                <table className="min-w-full divide-y divide-gray-200">
                  <thead className="bg-gray-50">
                    <tr>
                      <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Type
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Date
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Description
                      </th>
                      <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                        Amount
                      </th>
                    </tr>
                  </thead>
                  <tbody className="bg-white divide-y divide-gray-200">
                    {dashboardData.recentTransactions.map(
                      (transaction, index) => (
                        <tr key={index} className="hover:bg-gray-50">
                          <td className="px-6 py-4 whitespace-nowrap">
                            <span
                              className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${getTypeColor(
                                transaction.type
                              )}`}
                            >
                              {transaction.type}
                            </span>
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-900">
                            {new Date(transaction.date).toLocaleDateString()}
                          </td>
                          <td className="px-6 py-4 text-sm text-gray-900">
                            {transaction.description ||
                              transaction.description2 ||
                              "No description"}
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-sm font-semibold text-gray-900">
                            {formatCurrency(parseFloat(transaction.total) || 0)}
                          </td>
                        </tr>
                      )
                    )}
                  </tbody>
                </table>
              </div>
              {dashboardData.recentTransactions.length === 0 && (
                <div className="text-center py-8">
                  <p className="text-gray-500">No recent transactions found.</p>
                </div>
              )}
            </div>
          </div>
        </main>
      </div>
    </div>
  );
}

export default Dashboard;
