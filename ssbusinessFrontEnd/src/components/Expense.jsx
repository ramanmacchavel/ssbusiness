import { useState, useEffect } from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import { API_ENDPOINTS } from '../config/api';
import AppSidebar from './AppSidebar';
import './Dashboard.css';

function Expense() {
  const navigate = useNavigate();
  const location = useLocation();
  const [expenseCategories, setExpenseCategories] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [activeTab, setActiveTab] = useState(0);
  const [expenseData, setExpenseData] = useState({});
  const [showAddExpenseForm, setShowAddExpenseForm] = useState(false);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [apiResponse, setApiResponse] = useState(null);
  const [userData, setUserData] = useState(null);
  const [loadingExpenses, setLoadingExpenses] = useState({});
  const [showExpenseDetails, setShowExpenseDetails] = useState(false);
  const [selectedExpense, setSelectedExpense] = useState(null);

  const [expenseForm, setExpenseForm] = useState({
    categoryId: '',
    userId: '',
    expenseDate: new Date().toISOString().slice(0, 16), // Current date and time
    expenseCompanyName: '',
    payCompanyName: '',
    description: '',
    description2: '',
    paymentMode: 'CASH',
    quantity: '',
    unitPrice: '',
    total: '',
    subTotal: '',
    remarks: ''
  });

  const handleLogout = () => {
    // Clear user data from localStorage
    localStorage.removeItem('userData');
    console.log('User logged out, localStorage cleared');
    navigate('/');
  };

  // Function to fetch expense categories
  const fetchExpenseCategories = async () => {
    setIsLoading(true);
    try {
      const response = await fetch(API_ENDPOINTS.LIST_CATEGORY, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ categoryType: 1 }) // 1 for Expense
      });

      console.log('Expense Categories Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('Expense Categories Response:', result);
        const categories = result.data || result || [];
        setExpenseCategories(categories);
        
        // Initialize expense data for each category
        const initialData = {};
        const initialLoading = {};
        categories.forEach(category => {
          const categoryId = category.id || category.categoryId;
          initialData[categoryId] = [];
          initialLoading[categoryId] = false;
        });
        setExpenseData(initialData);
        setLoadingExpenses(initialLoading);
        
        // Set first tab as active if categories exist and fetch its expenses
        if (categories.length > 0) {
          setActiveTab(0);
          // Fetch expenses for the first category
          setTimeout(() => fetchExpensesForCategory(0), 100);
        }
      } else {
        console.error('Failed to fetch expense categories');
        setExpenseCategories([]);
      }
    } catch (error) {
      console.error('Error fetching expense categories:', error);
      setExpenseCategories([]);
    } finally {
      setIsLoading(false);
    }
  };

  // Function to fetch expenses for a specific category
  const fetchExpensesForCategory = async (tabIndex) => {
    const category = expenseCategories[tabIndex];
    if (!category || !userData) return;

    const categoryId = category.id || category.categoryId;
    const userId = userData.userDataId;

    console.log(`Fetching expenses for category ${categoryId}, user ${userId}`);

    // Set loading state for this category
    setLoadingExpenses(prev => ({
      ...prev,
      [categoryId]: true
    }));

    try {
      const response = await fetch(API_ENDPOINTS.LIST_EXPENSE, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          categoryId: categoryId,
          userId: userId
        })
      });

      console.log('List Expense Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('List Expense Response:', result);
        
        // Update expense data for this category
        setExpenseData(prev => ({
          ...prev,
          [categoryId]: result.data || result || []
        }));
      } else {
        console.error('Failed to fetch expenses for category:', categoryId);
        setExpenseData(prev => ({
          ...prev,
          [categoryId]: []
        }));
      }
    } catch (error) {
      console.error('Error fetching expenses for category:', categoryId, error);
      setExpenseData(prev => ({
        ...prev,
        [categoryId]: []
      }));
    } finally {
      // Clear loading state for this category
      setLoadingExpenses(prev => ({
        ...prev,
        [categoryId]: false
      }));
    }
  };

  useEffect(() => {
    console.log('Expense component loaded');
    fetchExpenseCategories();
    
    // Get user data from localStorage
    const storedUserData = localStorage.getItem('userData');
    if (storedUserData) {
      try {
        const parsedUserData = JSON.parse(storedUserData);
        setUserData(parsedUserData);
        // Set userId in form
        setExpenseForm(prev => ({
          ...prev,
          userId: parsedUserData.userDataId || ''
        }));
      } catch (error) {
        console.error('Error parsing user data:', error);
      }
    }
  }, []);

  // Fetch expenses when active tab changes or when categories are loaded
  useEffect(() => {
    if (expenseCategories.length > 0 && userData && activeTab >= 0) {
      console.log('Fetching expenses for active tab:', activeTab);
      fetchExpensesForCategory(activeTab);
    }
  }, [activeTab, expenseCategories.length, userData]);

  const handleTabClick = (index) => {
    setActiveTab(index);
  };

  const handleAddExpense = () => {
    // Set the categoryId based on the active tab
    const activeCategory = expenseCategories[activeTab];
    if (activeCategory) {
      setExpenseForm(prev => ({
        ...prev,
        categoryId: activeCategory.id || activeCategory.categoryId || ''
      }));
    }
    setShowAddExpenseForm(!showAddExpenseForm);
    setApiResponse(null);
  };

  const handleCloseForm = () => {
    setShowAddExpenseForm(false);
    setExpenseForm({
      categoryId: '',
      userId: userData?.userDataId || '',
      expenseDate: new Date().toISOString().slice(0, 16),
      expenseCompanyName: '',
      payCompanyName: '',
      description: '',
      description2: '',
      paymentMode: 'CASH',
      quantity: '',
      unitPrice: '',
      total: '',
      subTotal: '',
      remarks: ''
    });
    setApiResponse(null);
  };

  const handleShowExpenseDetails = (expense) => {
    setSelectedExpense(expense);
    setShowExpenseDetails(true);
  };

  const handleCloseExpenseDetails = () => {
    setShowExpenseDetails(false);
    setSelectedExpense(null);
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setExpenseForm(prev => ({
      ...prev,
      [name]: value
    }));
    
    // Clear API response when user starts typing
    if (apiResponse) setApiResponse(null);
  };

  const calculateTotal = () => {
    const quantity = parseFloat(expenseForm.quantity) || 0;
    const unitPrice = parseFloat(expenseForm.unitPrice) || 0;
    const total = quantity * unitPrice;
    const subTotal = total * 0.9; // Assuming 10% tax/discount
    
    setExpenseForm(prev => ({
      ...prev,
      total: total.toFixed(2),
      subTotal: subTotal.toFixed(2)
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setApiResponse(null);

    try {
      // Prepare the request body
      const requestBody = {
        ...expenseForm,
        categoryId: parseInt(expenseForm.categoryId),
        userId: parseInt(expenseForm.userId),
        quantity: parseFloat(expenseForm.quantity),
        unitPrice: parseFloat(expenseForm.unitPrice),
        total: parseFloat(expenseForm.total),
        subTotal: parseFloat(expenseForm.subTotal),
        expenseDate: new Date(expenseForm.expenseDate).toISOString()
      };

      console.log('Submitting expense:', requestBody);

      const response = await fetch(API_ENDPOINTS.CREATE_EXPENSE, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(requestBody)
      });

      console.log('Create Expense Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('Create Expense Response:', result);
        setApiResponse(result);
        
        if (result.errorCode === 200) {
          // Success - close form after 2 seconds
          setTimeout(() => {
            handleCloseForm();
            // Refresh the expense list for the current category
            fetchExpensesForCategory(activeTab);
          }, 2000);
        }
      } else {
        setApiResponse({
          errorCode: response.status,
          errorMessage: 'Network error. Please try again.'
        });
      }
    } catch (error) {
      console.error('Create Expense Error:', error);
      setApiResponse({
        errorCode: 500,
        errorMessage: 'Network error. Please try again.'
      });
    } finally {
      setIsSubmitting(false);
    }
  };

  return (
    <div className="dashboard-container">
      <AppSidebar />

      
      {/* Main Content */}
      <div className="main-content">
        <header className="dashboard-header">
          <div className="header-content">
            <h1>Expense Management</h1>
            <button className="logout-button" onClick={handleLogout}>
              Logout
            </button>
          </div>
        </header>

        <main className="dashboard-main">
          <div className="max-w-6xl mx-auto">
            {isLoading ? (
              <div className="bg-white rounded-xl shadow-lg p-8">
                <div className="text-center py-12">
                  <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500 mx-auto mb-4"></div>
                  <p className="text-gray-600">Loading expense categories...</p>
                </div>
              </div>
            ) : expenseCategories.length > 0 ? (
              <div className="bg-white rounded-xl shadow-lg">
                {/* Tabs */}
                <div className="border-b border-gray-200">
                  <nav className="flex space-x-8 px-6" aria-label="Tabs">
                    {expenseCategories.map((category, index) => (
                      <button
                        key={index}
                        onClick={() => handleTabClick(index)}
                        className={`py-4 px-1 border-b-2 font-medium text-sm ${
                          activeTab === index
                            ? 'border-primary-500 text-primary-600'
                            : 'border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300'
                        }`}
                      >
                        {category.categoryName || category.name || `Category ${index + 1}`}
                      </button>
                    ))}
                  </nav>
                </div>

                                       {/* Tab Content */}
                       <div className="p-6">

                  {/* Add Expense Form */}
                  {showAddExpenseForm && (
                    <div className="bg-white rounded-lg p-6 shadow-sm border border-gray-200 mb-6">
                      <div className="flex justify-between items-center mb-4">
                        <h3 className="text-lg font-semibold text-gray-800">Add New Expense</h3>
                        <button
                          onClick={handleCloseForm}
                          className="text-gray-400 hover:text-gray-600 text-2xl font-bold"
                        >
                          ×
                        </button>
                      </div>

                      <form onSubmit={handleSubmit}>
                        <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
                          {/* Category Name (Auto-filled) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Category *
                            </label>
                            <input
                              type="text"
                              name="categoryName"
                              value={expenseCategories[activeTab]?.categoryName || expenseCategories[activeTab]?.name || 'Unknown Category'}
                              readOnly
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600"
                            />
                          </div>

                          {/* User Name (Auto-filled) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              User *
                            </label>
                            <input
                              type="text"
                              name="userName"
                              value={userData?.userName || 'Unknown User'}
                              readOnly
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600"
                            />
                          </div>

                          {/* Expense Date */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Expense Date *
                            </label>
                            <input
                              type="datetime-local"
                              name="expenseDate"
                              value={expenseForm.expenseDate}
                              onChange={handleInputChange}
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Payment Mode */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Payment Mode *
                            </label>
                            <select
                              name="paymentMode"
                              value={expenseForm.paymentMode}
                              onChange={handleInputChange}
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            >
                              <option value="CASH">Cash</option>
                              <option value="CARD">Card</option>
                              <option value="BANK_TRANSFER">Bank Transfer</option>
                              <option value="CHEQUE">Cheque</option>
                              <option value="ONLINE">Online</option>
                            </select>
                          </div>

                          {/* Expense Company Name */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Expense Company Name *
                            </label>
                            <input
                              type="text"
                              name="expenseCompanyName"
                              value={expenseForm.expenseCompanyName}
                              onChange={handleInputChange}
                              placeholder="e.g., ABC Supplies Ltd."
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Pay Company Name */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Pay Company Name *
                            </label>
                            <input
                              type="text"
                              name="payCompanyName"
                              value={expenseForm.payCompanyName}
                              onChange={handleInputChange}
                              placeholder="e.g., XYZ Traders Inc."
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Quantity */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Quantity *
                            </label>
                            <input
                              type="number"
                              step="0.01"
                              name="quantity"
                              value={expenseForm.quantity}
                              onChange={handleInputChange}
                              onBlur={calculateTotal}
                              placeholder="e.g., 20.0"
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Unit Price */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Unit Price *
                            </label>
                            <input
                              type="number"
                              step="0.01"
                              name="unitPrice"
                              value={expenseForm.unitPrice}
                              onChange={handleInputChange}
                              onBlur={calculateTotal}
                              placeholder="e.g., 7.50"
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Total (Auto-calculated) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Total *
                            </label>
                            <input
                              type="number"
                              step="0.01"
                              name="total"
                              value={expenseForm.total}
                              readOnly
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600"
                            />
                          </div>

                          {/* Sub Total (Auto-calculated) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Sub Total *
                            </label>
                            <input
                              type="number"
                              step="0.01"
                              name="subTotal"
                              value={expenseForm.subTotal}
                              readOnly
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600"
                            />
                          </div>

                          {/* Description */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Description *
                            </label>
                            <input
                              type="text"
                              name="description"
                              value={expenseForm.description}
                              onChange={handleInputChange}
                              placeholder="e.g., Office stationery purchase"
                              required
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Description 2 */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Description 2
                            </label>
                            <input
                              type="text"
                              name="description2"
                              value={expenseForm.description2}
                              onChange={handleInputChange}
                              placeholder="e.g., Printer paper and pens"
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            />
                          </div>

                          {/* Remarks */}
                          <div className="md:col-span-4">
                            <label className="block text-sm font-medium text-gray-700 mb-1">
                              Remarks
                            </label>
                            <textarea
                              name="remarks"
                              value={expenseForm.remarks}
                              onChange={handleInputChange}
                              rows="1"
                              placeholder="e.g., Urgent purchase for new hires"
                              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                            ></textarea>
                          </div>
                        </div>

                        {/* API Response Message */}
                        {apiResponse && (
                          <div className={`mt-6 p-4 rounded-lg ${
                            apiResponse.errorCode === 200
                              ? 'bg-green-50 border border-green-200 text-green-800'
                              : 'bg-red-50 border border-red-200 text-red-800'
                          }`}>
                            <p className="font-medium">
                              {apiResponse.errorCode === 200 ? '✅ Success!' : '❌ Failed!'}
                            </p>
                            <p className="text-sm mt-1">{apiResponse.errorMessage}</p>
                          </div>
                        )}

                        {/* Form Actions */}
                        <div className="flex gap-4 mt-4 pt-4 border-t border-gray-200">
                          <button
                            type="button"
                            onClick={handleCloseForm}
                            className="flex-1 px-4 py-3 border border-gray-300 text-gray-700 rounded-lg font-medium hover:bg-gray-50 transition-colors duration-200"
                            disabled={isSubmitting}
                          >
                            Cancel
                          </button>
                          <button
                            type="submit"
                            disabled={isSubmitting}
                            className="flex-1 px-4 py-3 bg-primary-500 text-white rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200 disabled:opacity-50 disabled:cursor-not-allowed"
                          >
                            {isSubmitting ? 'Creating...' : 'Create Expense'}
                          </button>
                        </div>
                      </form>
                    </div>
                  )}

                  {/* Expense List for Active Tab */}
                  <div className="bg-gray-50 rounded-lg p-6">
                    <div className="flex justify-between items-center mb-4">
                      <h3 className="text-lg font-medium text-gray-800">Expenses</h3>
                      <button 
                        onClick={handleAddExpense}
                        className="bg-primary-500 text-white px-4 py-2 rounded-lg text-sm font-medium hover:bg-primary-600 transition-colors"
                      >
                        {showAddExpenseForm ? '− Hide Form' : '+ Add Expense'}
                      </button>
                    </div>

                    {/* Loading State */}
                    {loadingExpenses[expenseCategories[activeTab]?.id || expenseCategories[activeTab]?.categoryId] && (
                      <div className="text-center py-8">
                        <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary-500 mx-auto mb-4"></div>
                        <p className="text-gray-600">Loading expenses...</p>
                      </div>
                    )}

                    {/* Expense List */}
                    {!loadingExpenses[expenseCategories[activeTab]?.id || expenseCategories[activeTab]?.categoryId] && (
                      <>
                        {(() => {
                          const categoryId = expenseCategories[activeTab]?.id || expenseCategories[activeTab]?.categoryId;
                          const expenses = expenseData[categoryId] || [];
                          
                          if (expenses.length > 0) {
                            return (
                              <div className="overflow-x-auto">
                                <table className="min-w-full bg-white border border-gray-200 rounded-lg">
                                  <thead className="bg-gray-50">
                                    <tr>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Date
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Expense Company
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Pay Company
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Description
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Qty
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Unit Price
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Total
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Payment Mode
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Remarks
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Actions
                                      </th>
                                    </tr>
                                  </thead>
                                  <tbody className="divide-y divide-gray-200">
                                    {expenses.map((expense, index) => (
                                      <tr key={index} className="hover:bg-gray-50">
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {new Date(expense.expenseDate).toLocaleDateString()}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="font-medium text-gray-900">
                                            {expense.expenseCompanyName || expense.companyName || 'Unknown Company'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="font-medium text-gray-900">
                                            {expense.payCompanyName || 'N/A'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div>
                                            <div className="font-medium">
                                              {expense.description || 'No description'}
                                            </div>
                                            {expense.description2 && (
                                              <div className="text-xs text-gray-500">
                                                {expense.description2}
                                              </div>
                                            )}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {expense.quantity || 0}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          ${parseFloat(expense.unitPrice || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm font-semibold text-gray-900 border-b border-gray-100">
                                          ${parseFloat(expense.total || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                                            expense.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                                            expense.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                                            expense.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                                            expense.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                                            expense.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                                            'bg-gray-100 text-gray-800'
                                          }`}>
                                            {expense.paymentMode || 'Unknown'}
                                          </span>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="max-w-48 truncate" title={expense.remarks}>
                                            {expense.remarks || '-'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <button
                                            onClick={() => handleShowExpenseDetails(expense)}
                                            className="bg-blue-500 text-white px-3 py-1 rounded text-xs hover:bg-blue-600 transition-colors"
                                          >
                                            More
                                          </button>
                                        </td>
                                      </tr>
                                    ))}
                                  </tbody>
                                </table>
                              </div>
                            );
                          } else {
                            return (
                              <div className="text-center py-8 text-gray-500">
                                <div className="text-4xl mb-4">💰</div>
                                <p className="text-lg font-medium mb-2">No expenses yet</p>
                                <p className="text-sm">Add expenses to this category to see them here.</p>
                              </div>
                            );
                          }
                        })()}
                      </>
                    )}
                  </div>
                </div>
              </div>
            ) : (
              <div className="bg-white rounded-xl shadow-lg p-8">
                <div className="text-center py-12">
                  <div className="text-6xl mb-4">📂</div>
                  <h3 className="text-lg font-semibold text-gray-800 mb-2">
                    No Expense Categories Found
                  </h3>
                  <p className="text-gray-600 mb-4">
                    No expense categories have been created yet.
                  </p>
                  <button 
                    onClick={() => navigate('/category')}
                    className="bg-primary-500 text-white px-6 py-2 rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200"
                  >
                    Create Expense Categories
                  </button>
                </div>
              </div>
            )}
          </div>
        </main>
      </div>

      {/* Expense Details Popup */}
      {showExpenseDetails && selectedExpense && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-lg p-6 max-w-2xl w-full mx-4 max-h-[90vh] overflow-y-auto">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-xl font-semibold text-gray-800">Expense Details</h2>
              <button
                onClick={handleCloseExpenseDetails}
                className="text-gray-400 hover:text-gray-600 text-2xl font-bold"
              >
                ×
              </button>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {/* Basic Information */}
              <div className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Date</label>
                  <p className="text-gray-900">{new Date(selectedExpense.expenseDate).toLocaleDateString()}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Expense Company</label>
                  <p className="text-gray-900">{selectedExpense.expenseCompanyName || selectedExpense.companyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company</label>
                  <p className="text-gray-900">{selectedExpense.payCompanyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode</label>
                  <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                    selectedExpense.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                    selectedExpense.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                    selectedExpense.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                    selectedExpense.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                    selectedExpense.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                    'bg-gray-100 text-gray-800'
                  }`}>
                    {selectedExpense.paymentMode || 'Unknown'}
                  </span>
                </div>
              </div>

              {/* Financial Information */}
              <div className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Quantity</label>
                  <p className="text-gray-900">{selectedExpense.quantity || 0}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedExpense.unitPrice || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Total</label>
                  <p className="text-gray-900 font-semibold">{`AED ${parseFloat(selectedExpense.total || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedExpense.subTotal || 0).toFixed(2)}`}</p>
                </div>
              </div>
            </div>

            {/* Description and Remarks */}
            <div className="mt-6 space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">Description</label>
                <p className="text-gray-900">{selectedExpense.description || 'No description'}</p>
              </div>
              
              {selectedExpense.description2 && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                  <p className="text-gray-900">{selectedExpense.description2}</p>
                </div>
              )}
              
              {selectedExpense.remarks && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                  <p className="text-gray-900">{selectedExpense.remarks}</p>
                </div>
              )}
            </div>

            {/* Close Button */}
            <div className="mt-6 pt-6 border-t border-gray-200">
              <button
                onClick={handleCloseExpenseDetails}
                className="w-full bg-gray-500 text-white px-4 py-2 rounded-lg font-medium hover:bg-gray-600 transition-colors"
              >
                Close
              </button>
            </div>
          </div>
        </div>
      )}

    </div>
  );
}

export default Expense;
