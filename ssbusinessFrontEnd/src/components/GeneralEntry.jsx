import { useState, useEffect } from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import { API_ENDPOINTS } from '../config/api';
import AppSidebar from './AppSidebar';
import './Dashboard.css';

function GeneralEntry() {
  const navigate = useNavigate();
  const location = useLocation();
  const [generalEntryCategories, setGeneralEntryCategories] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [activeTab, setActiveTab] = useState(0);
  const [generalEntryData, setGeneralEntryData] = useState({});
  const [userData, setUserData] = useState(null);
  const [loadingGeneralEntries, setLoadingGeneralEntries] = useState({});
  const [showAddGeneralEntryForm, setShowAddGeneralEntryForm] = useState(false);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [apiResponse, setApiResponse] = useState(null);
  const [showGeneralEntryDetails, setShowGeneralEntryDetails] = useState(false);
  const [selectedGeneralEntry, setSelectedGeneralEntry] = useState(null);

  const [generalEntryForm, setGeneralEntryForm] = useState({
    categoryId: '',
    userId: '',
    entryDate: new Date().toISOString().slice(0, 16), // Current date and time
    companyName: '',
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

  // Function to fetch general entry categories
  const fetchGeneralEntryCategories = async () => {
    setIsLoading(true);
    try {
      const response = await fetch(API_ENDPOINTS.LIST_CATEGORY, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ categoryType: 2 }) // 2 for GeneralEntry
      });

      console.log('General Entry Categories Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('General Entry Categories Response:', result);
        const categories = result.data || result || [];
        setGeneralEntryCategories(categories);
        
        // Initialize general entry data for each category
        const initialData = {};
        const initialLoading = {};
        categories.forEach(category => {
          const categoryId = category.id || category.categoryId;
          initialData[categoryId] = [];
          initialLoading[categoryId] = false;
        });
        setGeneralEntryData(initialData);
        setLoadingGeneralEntries(initialLoading);
        
        // Set first tab as active if categories exist and fetch its general entries
        if (categories.length > 0) {
          setActiveTab(0);
          // Fetch general entries for the first category
          setTimeout(() => fetchGeneralEntriesForCategory(0), 100);
        }
      } else {
        console.error('Failed to fetch general entry categories');
        setGeneralEntryCategories([]);
      }
    } catch (error) {
      console.error('Error fetching general entry categories:', error);
      setGeneralEntryCategories([]);
    } finally {
      setIsLoading(false);
    }
  };

  // Function to fetch general entries for a specific category
  const fetchGeneralEntriesForCategory = async (tabIndex) => {
    const category = generalEntryCategories[tabIndex];
    if (!category || !userData) return;

    const categoryId = category.id || category.categoryId;
    const userId = userData.userDataId;

    console.log(`Fetching general entries for category ${categoryId}, user ${userId}`);

    // Set loading state for this category
    setLoadingGeneralEntries(prev => ({
      ...prev,
      [categoryId]: true
    }));

    try {
      const response = await fetch(API_ENDPOINTS.LIST_GENERAL_ENTRY, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          categoryId: categoryId,
          userId: userId
        })
      });

      console.log('List General Entry Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('List General Entry Response:', result);
        
        // Update general entry data for this category
        setGeneralEntryData(prev => ({
          ...prev,
          [categoryId]: result.data || result || []
        }));
      } else {
        console.error('Failed to fetch general entries for category:', categoryId);
        setGeneralEntryData(prev => ({
          ...prev,
          [categoryId]: []
        }));
      }
    } catch (error) {
      console.error('Error fetching general entries for category:', categoryId, error);
      setGeneralEntryData(prev => ({
        ...prev,
        [categoryId]: []
      }));
    } finally {
      // Clear loading state for this category
      setLoadingGeneralEntries(prev => ({
        ...prev,
        [categoryId]: false
      }));
    }
  };

  useEffect(() => {
    console.log('General Entry component loaded');
    fetchGeneralEntryCategories();
    
    // Get user data from localStorage
    const storedUserData = localStorage.getItem('userData');
    if (storedUserData) {
      try {
        const parsedUserData = JSON.parse(storedUserData);
        setUserData(parsedUserData);
        // Set userId in form
        setGeneralEntryForm(prev => ({
          ...prev,
          userId: parsedUserData.userDataId || ''
        }));
      } catch (error) {
        console.error('Error parsing user data:', error);
      }
    }
  }, []);

  // Fetch general entries when active tab changes or when categories are loaded
  useEffect(() => {
    if (generalEntryCategories.length > 0 && userData && activeTab >= 0) {
      console.log('Fetching general entries for active tab:', activeTab);
      fetchGeneralEntriesForCategory(activeTab);
    }
  }, [activeTab, generalEntryCategories.length, userData]);

  const handleTabClick = (index) => {
    setActiveTab(index);
  };

  const handleAddGeneralEntry = () => {
    // Set the categoryId based on the active tab
    const activeCategory = generalEntryCategories[activeTab];
    if (activeCategory) {
      setGeneralEntryForm(prev => ({
        ...prev,
        categoryId: activeCategory.id || activeCategory.categoryId || ''
      }));
    }
    setShowAddGeneralEntryForm(!showAddGeneralEntryForm);
    setApiResponse(null);
  };

  const handleCloseForm = () => {
    setShowAddGeneralEntryForm(false);
    setGeneralEntryForm({
      categoryId: '',
      userId: userData?.userDataId || '',
      entryDate: new Date().toISOString().slice(0, 16),
      companyName: '',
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

  const handleShowGeneralEntryDetails = (generalEntry) => {
    setSelectedGeneralEntry(generalEntry);
    setShowGeneralEntryDetails(true);
  };

  const handleCloseGeneralEntryDetails = () => {
    setShowGeneralEntryDetails(false);
    setSelectedGeneralEntry(null);
  };

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setGeneralEntryForm(prev => ({
      ...prev,
      [name]: value
    }));
    
    // Clear API response when user starts typing
    if (apiResponse) setApiResponse(null);
  };

  const calculateTotal = () => {
    const quantity = parseFloat(generalEntryForm.quantity) || 0;
    const unitPrice = parseFloat(generalEntryForm.unitPrice) || 0;
    const total = quantity * unitPrice;
    const subTotal = total * 0.9; // Assuming 10% tax/discount
    
    setGeneralEntryForm(prev => ({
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
        ...generalEntryForm,
        categoryId: parseInt(generalEntryForm.categoryId),
        userId: parseInt(generalEntryForm.userId),
        quantity: parseFloat(generalEntryForm.quantity),
        unitPrice: parseFloat(generalEntryForm.unitPrice),
        total: parseFloat(generalEntryForm.total),
        subTotal: parseFloat(generalEntryForm.subTotal),
        entryDate: new Date(generalEntryForm.entryDate).toISOString()
      };

      console.log('Submitting general entry:', requestBody);

      const response = await fetch(API_ENDPOINTS.CREATE_GENERAL_ENTRY, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(requestBody)
      });

      console.log('Create General Entry Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('Create General Entry Response:', result);
        setApiResponse(result);
        
        if (result.errorCode === 200) {
          // Success - close form after 2 seconds
          setTimeout(() => {
            handleCloseForm();
            // Refresh the general entry list for the current category
            fetchGeneralEntriesForCategory(activeTab);
          }, 2000);
        }
      } else {
        setApiResponse({
          errorCode: response.status,
          errorMessage: 'Network error. Please try again.'
        });
      }
    } catch (error) {
      console.error('Create General Entry Error:', error);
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
            <h1>General Entry Management</h1>
            <div className="user-info">
              <span>Welcome, {userData?.userName || 'User'}!</span>
              <button onClick={handleLogout} className="logout-btn">Logout</button>
            </div>
          </div>
        </header>

        <main className="dashboard-main">
          <div className="max-w-6xl mx-auto">
            {isLoading ? (
              <div className="bg-white rounded-xl shadow-lg p-8">
                <div className="text-center py-12">
                  <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500 mx-auto mb-4"></div>
                  <p className="text-gray-600">Loading general entry categories...</p>
                </div>
              </div>
            ) : generalEntryCategories.length > 0 ? (
              <div className="bg-white rounded-xl shadow-lg">
                {/* Tabs */}
                <div className="border-b border-gray-200">
                  <nav className="flex space-x-8 px-6">
                    {generalEntryCategories.map((category, index) => (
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
                  {/* Add General Entry Form */}
                  {showAddGeneralEntryForm && (
                    <div className="bg-white rounded-lg p-6 shadow-sm border border-gray-200 mb-6">
                      <div className="flex justify-between items-center mb-4">
                        <h3 className="text-lg font-semibold text-gray-800">Add New General Entry</h3>
                        <button onClick={handleCloseForm} className="text-gray-400 hover:text-gray-600 text-2xl font-bold">×</button>
                      </div>

                      <form onSubmit={handleSubmit}>
                        <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
                          {/* Category Name (Auto-filled) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Category *</label>
                            <input type="text" name="categoryName" value={generalEntryCategories[activeTab]?.categoryName || generalEntryCategories[activeTab]?.name || 'Unknown Category'} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          {/* User Name (Auto-filled) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">User *</label>
                            <input type="text" name="userName" value={userData?.userName || 'Unknown User'} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          {/* Entry Date */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Entry Date *</label>
                            <input type="datetime-local" name="entryDate" value={generalEntryForm.entryDate} onChange={handleInputChange} required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Payment Mode */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode *</label>
                            <select name="paymentMode" value={generalEntryForm.paymentMode} onChange={handleInputChange} required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500">
                              <option value="CASH">Cash</option>
                              <option value="CARD">Card</option>
                              <option value="BANK_TRANSFER">Bank Transfer</option>
                              <option value="CHEQUE">Cheque</option>
                              <option value="ONLINE">Online</option>
                            </select>
                          </div>

                          {/* Company Name */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Company Name *</label>
                            <input type="text" name="companyName" value={generalEntryForm.companyName} onChange={handleInputChange} placeholder="e.g., ABC Company Ltd." required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Pay Company Name */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company Name *</label>
                            <input type="text" name="payCompanyName" value={generalEntryForm.payCompanyName} onChange={handleInputChange} placeholder="e.g., XYZ Traders Inc." required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Quantity */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Quantity *</label>
                            <input type="number" step="0.01" name="quantity" value={generalEntryForm.quantity} onChange={handleInputChange} onBlur={calculateTotal} placeholder="e.g., 20.0" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Unit Price */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price *</label>
                            <input type="number" step="0.01" name="unitPrice" value={generalEntryForm.unitPrice} onChange={handleInputChange} onBlur={calculateTotal} placeholder="e.g., 7.50" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Total (Auto-calculated) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Total *</label>
                            <input type="number" step="0.01" name="total" value={generalEntryForm.total} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          {/* Sub Total (Auto-calculated) */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total *</label>
                            <input type="number" step="0.01" name="subTotal" value={generalEntryForm.subTotal} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          {/* Description */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Description *</label>
                            <input type="text" name="description" value={generalEntryForm.description} onChange={handleInputChange} placeholder="e.g., General business transaction" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Description 2 */}
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                            <input type="text" name="description2" value={generalEntryForm.description2} onChange={handleInputChange} placeholder="e.g., Additional details" className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          {/* Remarks */}
                          <div className="md:col-span-4">
                            <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                            <textarea name="remarks" value={generalEntryForm.remarks} onChange={handleInputChange} rows="1" placeholder="e.g., Important notes about this entry" className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"></textarea>
                          </div>
                        </div>

                        {/* API Response Message */}
                        {apiResponse && (
                          <div className={`mt-4 p-4 rounded-lg ${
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
                          <button type="button" onClick={handleCloseForm} className="flex-1 px-4 py-3 border border-gray-300 text-gray-700 rounded-lg font-medium hover:bg-gray-50 transition-colors duration-200" disabled={isSubmitting}>Cancel</button>
                          <button type="submit" disabled={isSubmitting} className="flex-1 px-4 py-3 bg-primary-500 text-white rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200 disabled:opacity-50 disabled:cursor-not-allowed">{isSubmitting ? 'Creating...' : 'Create General Entry'}</button>
                        </div>
                      </form>
                    </div>
                  )}

                  {/* General Entry List for Active Tab */}
                  <div className="bg-gray-50 rounded-lg p-6">
                    <div className="flex justify-between items-center mb-4">
                      <h3 className="text-lg font-medium text-gray-800">General Entries</h3>
                      <button 
                        onClick={handleAddGeneralEntry}
                        className="bg-primary-500 text-white px-4 py-2 rounded-lg text-sm font-medium hover:bg-primary-600 transition-colors"
                      >
                        {showAddGeneralEntryForm ? '− Hide Form' : '+ Add General Entry'}
                      </button>
                    </div>

                    {/* Loading State */}
                    {loadingGeneralEntries[generalEntryCategories[activeTab]?.id || generalEntryCategories[activeTab]?.categoryId] && (
                      <div className="text-center py-8">
                        <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary-500 mx-auto mb-4"></div>
                        <p className="text-gray-600">Loading general entries...</p>
                      </div>
                    )}

                    {/* General Entry List */}
                    {!loadingGeneralEntries[generalEntryCategories[activeTab]?.id || generalEntryCategories[activeTab]?.categoryId] && (
                      <>
                        {(() => {
                          const categoryId = generalEntryCategories[activeTab]?.id || generalEntryCategories[activeTab]?.categoryId;
                          const generalEntries = generalEntryData[categoryId] || [];
                          
                          if (generalEntries.length > 0) {
                            return (
                              <div className="overflow-x-auto">
                                <table className="min-w-full bg-white border border-gray-200 rounded-lg">
                                  <thead className="bg-gray-50">
                                    <tr>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Date
                                      </th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">
                                        Company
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
                                    {generalEntries.map((generalEntry, index) => (
                                      <tr key={index} className="hover:bg-gray-50">
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {new Date(generalEntry.entryDate).toLocaleDateString()}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="font-medium text-gray-900">
                                            {generalEntry.companyName || 'N/A'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="font-medium text-gray-900">
                                            {generalEntry.payCompanyName || 'N/A'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div>
                                            <div className="font-medium">
                                              {generalEntry.description || 'No description'}
                                            </div>
                                            {generalEntry.description2 && (
                                              <div className="text-xs text-gray-500">
                                                {generalEntry.description2}
                                              </div>
                                            )}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {generalEntry.quantity || 0}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          ${parseFloat(generalEntry.unitPrice || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm font-semibold text-gray-900 border-b border-gray-100">
                                          ${parseFloat(generalEntry.total || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                                            generalEntry.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                                            generalEntry.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                                            generalEntry.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                                            generalEntry.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                                            generalEntry.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                                            'bg-gray-100 text-gray-800'
                                          }`}>
                                            {generalEntry.paymentMode || 'Unknown'}
                                          </span>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="max-w-48 truncate" title={generalEntry.remarks}>
                                            {generalEntry.remarks || '-'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <button
                                            onClick={() => handleShowGeneralEntryDetails(generalEntry)}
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
                                <div className="text-4xl mb-4">📝</div>
                                <p className="text-lg font-medium mb-2">No general entries yet</p>
                                <p className="text-sm">Add general entries to this category to see them here.</p>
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
                    No General Entry Categories Found
                  </h3>
                  <p className="text-gray-600 mb-4">
                    No general entry categories have been created yet.
                  </p>
                  <button 
                    onClick={() => navigate('/category')}
                    className="bg-primary-500 text-white px-6 py-2 rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200"
                  >
                    Create General Entry Categories
                  </button>
                </div>
              </div>
            )}
          </div>
        </main>
      </div>

      {/* General Entry Details Popup */}
      {showGeneralEntryDetails && selectedGeneralEntry && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-lg p-6 max-w-2xl w-full mx-4 max-h-[90vh] overflow-y-auto">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-xl font-semibold text-gray-800">General Entry Details</h2>
              <button
                onClick={handleCloseGeneralEntryDetails}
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
                  <p className="text-gray-900">{new Date(selectedGeneralEntry.entryDate).toLocaleDateString()}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Company</label>
                  <p className="text-gray-900">{selectedGeneralEntry.companyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company</label>
                  <p className="text-gray-900">{selectedGeneralEntry.payCompanyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode</label>
                  <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                    selectedGeneralEntry.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                    selectedGeneralEntry.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                    selectedGeneralEntry.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                    selectedGeneralEntry.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                    selectedGeneralEntry.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                    'bg-gray-100 text-gray-800'
                  }`}>
                    {selectedGeneralEntry.paymentMode || 'Unknown'}
                  </span>
                </div>
              </div>

              {/* Financial Information */}
              <div className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Quantity</label>
                  <p className="text-gray-900">{selectedGeneralEntry.quantity || 0}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedGeneralEntry.unitPrice || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Total</label>
                  <p className="text-gray-900 font-semibold">{`AED ${parseFloat(selectedGeneralEntry.total || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedGeneralEntry.subTotal || 0).toFixed(2)}`}</p>
                </div>
              </div>
            </div>

            {/* Description and Remarks */}
            <div className="mt-6 space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">Description</label>
                <p className="text-gray-900">{selectedGeneralEntry.description || 'No description'}</p>
              </div>
              
              {selectedGeneralEntry.description2 && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                  <p className="text-gray-900">{selectedGeneralEntry.description2}</p>
                </div>
              )}
              
              {selectedGeneralEntry.remarks && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                  <p className="text-gray-900">{selectedGeneralEntry.remarks}</p>
                </div>
              )}
            </div>

            {/* Close Button */}
            <div className="mt-6 pt-6 border-t border-gray-200">
              <button
                onClick={handleCloseGeneralEntryDetails}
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

export default GeneralEntry;
