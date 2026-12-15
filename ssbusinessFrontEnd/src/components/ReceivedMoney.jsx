import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { API_ENDPOINTS } from '../config/api';
import AppSidebar from './AppSidebar';
import './Dashboard.css';

function ReceivedMoney() {
  const navigate = useNavigate();
  const [receivedMoneyCategories, setReceivedMoneyCategories] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [activeTab, setActiveTab] = useState(0);
  const [receivedMoneyData, setReceivedMoneyData] = useState({});
  const [userData, setUserData] = useState(null);
  const [loadingReceivedMoney, setLoadingReceivedMoney] = useState({});
  const [showAddReceivedMoneyForm, setShowAddReceivedMoneyForm] = useState(false);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [apiResponse, setApiResponse] = useState(null);
  const [showReceivedMoneyDetails, setShowReceivedMoneyDetails] = useState(false);
  const [selectedReceivedMoney, setSelectedReceivedMoney] = useState(null);

  const [receivedMoneyForm, setReceivedMoneyForm] = useState({
    categoryId: '',
    userId: '',
    receivedDate: new Date().toISOString().slice(0, 16),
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
    localStorage.removeItem('userData');
    navigate('/');
  };

  const fetchReceivedMoneyCategories = async () => {
    setIsLoading(true);
    try {
      const response = await fetch('API_ENDPOINTS.LIST_CATEGORY', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ categoryType: 6 })
      });
      
      if (response.ok) {
        const result = await response.json();
        const categories = result.data || result || [];
        setReceivedMoneyCategories(categories);
        
        const initialData = {};
        const initialLoading = {};
        categories.forEach(category => {
          const categoryId = category.id || category.categoryId;
          initialData[categoryId] = [];
          initialLoading[categoryId] = false;
        });
        setReceivedMoneyData(initialData);
        setLoadingReceivedMoney(initialLoading);
        
        if (categories.length > 0) {
          setActiveTab(0);
          setTimeout(() => fetchReceivedMoneyForCategory(0), 100);
        }
      }
    } catch (error) {
      console.error('Error fetching received money categories:', error);
      setReceivedMoneyCategories([]);
    } finally {
      setIsLoading(false);
    }
  };

  const fetchReceivedMoneyForCategory = async (tabIndex) => {
    const category = receivedMoneyCategories[tabIndex];
    if (!category || !userData) return;

    const categoryId = category.id || category.categoryId;
    const userId = userData.userDataId;

    setLoadingReceivedMoney(prev => ({ ...prev, [categoryId]: true }));

    try {
      const response = await fetch('API_ENDPOINTS.LIST_RECEIVED_MONEY', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ categoryId: categoryId, userId: userId })
      });

      if (response.ok) {
        const result = await response.json();
        setReceivedMoneyData(prev => ({ ...prev, [categoryId]: result.data || result || [] }));
      }
    } catch (error) {
      console.error('Error fetching received money:', error);
      setReceivedMoneyData(prev => ({ ...prev, [categoryId]: [] }));
    } finally {
      setLoadingReceivedMoney(prev => ({ ...prev, [categoryId]: false }));
    }
  };

  useEffect(() => {
    fetchReceivedMoneyCategories();
    const storedUserData = localStorage.getItem('userData');
    if (storedUserData) {
      try {
        const parsedUserData = JSON.parse(storedUserData);
        setUserData(parsedUserData);
        setReceivedMoneyForm(prev => ({ ...prev, userId: parsedUserData.userDataId || '' }));
      } catch (error) {
        console.error('Error parsing user data:', error);
      }
    }
  }, []);

  useEffect(() => {
    if (receivedMoneyCategories.length > 0 && userData && activeTab >= 0) {
      fetchReceivedMoneyForCategory(activeTab);
    }
  }, [activeTab, receivedMoneyCategories.length, userData]);

  const handleTabClick = (index) => {
    setActiveTab(index);
  };

  const handleAddReceivedMoney = () => {
    const activeCategory = receivedMoneyCategories[activeTab];
    if (activeCategory) {
      setReceivedMoneyForm(prev => ({
        ...prev,
        categoryId: activeCategory.id || activeCategory.categoryId || ''
      }));
    }
    setShowAddReceivedMoneyForm(!showAddReceivedMoneyForm);
    setApiResponse(null);
  };

  const handleCloseForm = () => {
    setShowAddReceivedMoneyForm(false);
    setReceivedMoneyForm({
      categoryId: '',
      userId: userData?.userDataId || '',
      receivedDate: new Date().toISOString().slice(0, 16),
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

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setReceivedMoneyForm(prev => ({ ...prev, [name]: value }));
    if (apiResponse) setApiResponse(null);
  };

  const calculateTotal = () => {
    const quantity = parseFloat(receivedMoneyForm.quantity) || 0;
    const unitPrice = parseFloat(receivedMoneyForm.unitPrice) || 0;
    const total = quantity * unitPrice;
    const subTotal = total * 0.9;
    
    setReceivedMoneyForm(prev => ({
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
      const requestBody = {
        ...receivedMoneyForm,
        categoryId: parseInt(receivedMoneyForm.categoryId),
        userId: parseInt(receivedMoneyForm.userId),
        quantity: parseFloat(receivedMoneyForm.quantity),
        unitPrice: parseFloat(receivedMoneyForm.unitPrice),
        total: parseFloat(receivedMoneyForm.total),
        subTotal: parseFloat(receivedMoneyForm.subTotal),
        receivedDate: new Date(receivedMoneyForm.receivedDate).toISOString()
      };

      const response = await fetch('API_ENDPOINTS.CREATE_RECEIVED_MONEY', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(requestBody)
      });

      if (response.ok) {
        const result = await response.json();
        setApiResponse(result);
        
        if (result.errorCode === 200) {
          setTimeout(() => {
            handleCloseForm();
            fetchReceivedMoneyForCategory(activeTab);
          }, 2000);
        }
      } else {
        setApiResponse({
          errorCode: response.status,
          errorMessage: 'Network error. Please try again.'
        });
      }
    } catch (error) {
      console.error('Create Received Money Error:', error);
      setApiResponse({
        errorCode: 500,
        errorMessage: 'Network error. Please try again.'
      });
    } finally {
      setIsSubmitting(false);
    }
  };

  const handleShowReceivedMoneyDetails = (receivedMoney) => {
    setSelectedReceivedMoney(receivedMoney);
    setShowReceivedMoneyDetails(true);
  };

  const handleCloseReceivedMoneyDetails = () => {
    setShowReceivedMoneyDetails(false);
    setSelectedReceivedMoney(null);
  };

  return (
    <div className="dashboard-container">
      <AppSidebar />

      
      <div className="main-content">
        <header className="dashboard-header">
          <div className="header-content">
            <h1>Received Money Management</h1>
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
                  <p className="text-gray-600">Loading received money categories...</p>
                </div>
              </div>
            ) : receivedMoneyCategories.length > 0 ? (
              <div className="bg-white rounded-xl shadow-lg">
                <div className="border-b border-gray-200">
                  <nav className="flex space-x-8 px-6">
                    {receivedMoneyCategories.map((category, index) => (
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

                <div className="p-6">
                  {showAddReceivedMoneyForm && (
                    <div className="bg-white rounded-lg p-6 shadow-sm border border-gray-200 mb-6">
                      <div className="flex justify-between items-center mb-4">
                        <h3 className="text-lg font-semibold text-gray-800">Add New Received Money</h3>
                        <button onClick={handleCloseForm} className="text-gray-400 hover:text-gray-600 text-2xl font-bold">×</button>
                      </div>

                      <form onSubmit={handleSubmit}>
                        <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Category *</label>
                            <input type="text" name="categoryName" value={receivedMoneyCategories[activeTab]?.categoryName || receivedMoneyCategories[activeTab]?.name || 'Unknown Category'} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">User *</label>
                            <input type="text" name="userName" value={userData?.userName || 'Unknown User'} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Received Date *</label>
                            <input type="datetime-local" name="receivedDate" value={receivedMoneyForm.receivedDate} onChange={handleInputChange} required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode *</label>
                            <select name="paymentMode" value={receivedMoneyForm.paymentMode} onChange={handleInputChange} required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500">
                              <option value="CASH">Cash</option>
                              <option value="CARD">Card</option>
                              <option value="BANK_TRANSFER">Bank Transfer</option>
                              <option value="CHEQUE">Cheque</option>
                              <option value="ONLINE">Online</option>
                            </select>
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Company Name *</label>
                            <input type="text" name="companyName" value={receivedMoneyForm.companyName} onChange={handleInputChange} placeholder="e.g., ABC Company Ltd." required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company Name *</label>
                            <input type="text" name="payCompanyName" value={receivedMoneyForm.payCompanyName} onChange={handleInputChange} placeholder="e.g., XYZ Traders Inc." required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Quantity *</label>
                            <input type="number" step="0.01" name="quantity" value={receivedMoneyForm.quantity} onChange={handleInputChange} onBlur={calculateTotal} placeholder="e.g., 20.0" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price *</label>
                            <input type="number" step="0.01" name="unitPrice" value={receivedMoneyForm.unitPrice} onChange={handleInputChange} onBlur={calculateTotal} placeholder="e.g., 7.50" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Total *</label>
                            <input type="number" step="0.01" name="total" value={receivedMoneyForm.total} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total *</label>
                            <input type="number" step="0.01" name="subTotal" value={receivedMoneyForm.subTotal} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Description *</label>
                            <input type="text" name="description" value={receivedMoneyForm.description} onChange={handleInputChange} placeholder="e.g., Payment received for services" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                            <input type="text" name="description2" value={receivedMoneyForm.description2} onChange={handleInputChange} placeholder="e.g., Additional details" className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div className="md:col-span-4">
                            <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                            <textarea name="remarks" value={receivedMoneyForm.remarks} onChange={handleInputChange} rows="1" placeholder="e.g., Important notes about this received money" className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"></textarea>
                          </div>
                        </div>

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

                        <div className="flex gap-4 mt-4 pt-4 border-t border-gray-200">
                          <button type="button" onClick={handleCloseForm} className="flex-1 px-4 py-3 border border-gray-300 text-gray-700 rounded-lg font-medium hover:bg-gray-50 transition-colors duration-200" disabled={isSubmitting}>Cancel</button>
                          <button type="submit" disabled={isSubmitting} className="flex-1 px-4 py-3 bg-primary-500 text-white rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200 disabled:opacity-50 disabled:cursor-not-allowed">{isSubmitting ? 'Creating...' : 'Create Received Money'}</button>
                        </div>
                      </form>
                    </div>
                  )}

                  <div className="bg-gray-50 rounded-lg p-6">
                    <div className="flex justify-between items-center mb-4">
                      <h3 className="text-lg font-medium text-gray-800">Received Money</h3>
                      <button 
                        onClick={handleAddReceivedMoney}
                        className="bg-primary-500 text-white px-4 py-2 rounded-lg text-sm font-medium hover:bg-primary-600 transition-colors"
                      >
                        {showAddReceivedMoneyForm ? '− Hide Form' : '+ Add Received Money'}
                      </button>
                    </div>

                    {loadingReceivedMoney[receivedMoneyCategories[activeTab]?.id || receivedMoneyCategories[activeTab]?.categoryId] && (
                      <div className="text-center py-8">
                        <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary-500 mx-auto mb-4"></div>
                        <p className="text-gray-600">Loading received money...</p>
                      </div>
                    )}

                    {!loadingReceivedMoney[receivedMoneyCategories[activeTab]?.id || receivedMoneyCategories[activeTab]?.categoryId] && (
                      <>
                        {(() => {
                          const categoryId = receivedMoneyCategories[activeTab]?.id || receivedMoneyCategories[activeTab]?.categoryId;
                          const receivedMoneyList = receivedMoneyData[categoryId] || [];
                          
                          if (receivedMoneyList.length > 0) {
                            return (
                              <div className="overflow-x-auto">
                                <table className="min-w-full bg-white border border-gray-200 rounded-lg">
                                  <thead className="bg-gray-50">
                                    <tr>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Date</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Company</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Pay Company</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Description</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Qty</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Unit Price</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Total</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Payment Mode</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Remarks</th>
                                      <th className="px-4 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider border-b border-gray-200">Actions</th>
                                    </tr>
                                  </thead>
                                  <tbody className="divide-y divide-gray-200">
                                    {receivedMoneyList.map((receivedMoney, index) => (
                                      <tr key={index} className="hover:bg-gray-50">
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {new Date(receivedMoney.receivedDate).toLocaleDateString()}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {receivedMoney.companyName || 'N/A'}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {receivedMoney.payCompanyName || 'N/A'}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {receivedMoney.description || 'No description'}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {receivedMoney.quantity || 0}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          ${parseFloat(receivedMoney.unitPrice || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm font-semibold text-gray-900 border-b border-gray-100">
                                          ${parseFloat(receivedMoney.total || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                                            receivedMoney.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                                            receivedMoney.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                                            receivedMoney.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                                            receivedMoney.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                                            receivedMoney.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                                            'bg-gray-100 text-gray-800'
                                          }`}>
                                            {receivedMoney.paymentMode || 'Unknown'}
                                          </span>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="max-w-48 truncate" title={receivedMoney.remarks}>
                                            {receivedMoney.remarks || '-'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <button
                                            onClick={() => handleShowReceivedMoneyDetails(receivedMoney)}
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
                                <div className="text-4xl mb-4">💵</div>
                                <p className="text-lg font-medium mb-2">No received money yet</p>
                                <p className="text-sm">Add received money to this category to see them here.</p>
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
                    No Received Money Categories Found
                  </h3>
                  <p className="text-gray-600 mb-4">
                    No received money categories have been created yet.
                  </p>
                  <button 
                    onClick={() => navigate('/category')}
                    className="bg-primary-500 text-white px-6 py-2 rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200"
                  >
                    Create Received Money Categories
                  </button>
                </div>
              </div>
            )}
          </div>
        </main>
      </div>

      {/* Received Money Details Popup */}
      {showReceivedMoneyDetails && selectedReceivedMoney && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-lg p-6 max-w-2xl w-full mx-4 max-h-[90vh] overflow-y-auto">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-xl font-semibold text-gray-800">Received Money Details</h2>
              <button
                onClick={handleCloseReceivedMoneyDetails}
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
                  <p className="text-gray-900">{new Date(selectedReceivedMoney.receivedDate).toLocaleDateString()}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Company</label>
                  <p className="text-gray-900">{selectedReceivedMoney.companyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company</label>
                  <p className="text-gray-900">{selectedReceivedMoney.payCompanyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode</label>
                  <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                    selectedReceivedMoney.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                    selectedReceivedMoney.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                    selectedReceivedMoney.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                    selectedReceivedMoney.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                    selectedReceivedMoney.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                    'bg-gray-100 text-gray-800'
                  }`}>
                    {selectedReceivedMoney.paymentMode || 'Unknown'}
                  </span>
                </div>
              </div>

              {/* Financial Information */}
              <div className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Quantity</label>
                  <p className="text-gray-900">{selectedReceivedMoney.quantity || 0}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedReceivedMoney.unitPrice || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Total</label>
                  <p className="text-gray-900 font-semibold">{`AED ${parseFloat(selectedReceivedMoney.total || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedReceivedMoney.subTotal || 0).toFixed(2)}`}</p>
                </div>
              </div>
            </div>

            {/* Description and Remarks */}
            <div className="mt-6 space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">Description</label>
                <p className="text-gray-900">{selectedReceivedMoney.description || 'No description'}</p>
              </div>
              
              {selectedReceivedMoney.description2 && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                  <p className="text-gray-900">{selectedReceivedMoney.description2}</p>
                </div>
              )}
              
              {selectedReceivedMoney.remarks && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                  <p className="text-gray-900">{selectedReceivedMoney.remarks}</p>
                </div>
              )}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default ReceivedMoney;
