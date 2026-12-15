import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { API_ENDPOINTS } from '../config/api';
import AppSidebar from './AppSidebar';
import './Dashboard.css';

function Purchase() {
  const navigate = useNavigate();
  const [purchaseCategories, setPurchaseCategories] = useState([]);
  const [isLoading, setIsLoading] = useState(true);
  const [activeTab, setActiveTab] = useState(0);
  const [purchaseData, setPurchaseData] = useState({});
  const [userData, setUserData] = useState(null);
  const [loadingPurchases, setLoadingPurchases] = useState({});
  const [showAddPurchaseForm, setShowAddPurchaseForm] = useState(false);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [apiResponse, setApiResponse] = useState(null);
  const [showPurchaseDetails, setShowPurchaseDetails] = useState(false);
  const [selectedPurchase, setSelectedPurchase] = useState(null);

  const [purchaseForm, setPurchaseForm] = useState({
    categoryId: '',
    userId: '',
    purchaseDate: new Date().toISOString().slice(0, 16),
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

  const fetchPurchaseCategories = async () => {
    setIsLoading(true);
    try {
      const response = await fetch('API_ENDPOINTS.LIST_CATEGORY', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ categoryType: 5 })
      });
      
      if (response.ok) {
        const result = await response.json();
        const categories = result.data || result || [];
        setPurchaseCategories(categories);
        
        const initialData = {};
        const initialLoading = {};
        categories.forEach(category => {
          const categoryId = category.id || category.categoryId;
          initialData[categoryId] = [];
          initialLoading[categoryId] = false;
        });
        setPurchaseData(initialData);
        setLoadingPurchases(initialLoading);
        
        if (categories.length > 0) {
          setActiveTab(0);
          setTimeout(() => fetchPurchasesForCategory(0), 100);
        }
      }
    } catch (error) {
      console.error('Error fetching purchase categories:', error);
      setPurchaseCategories([]);
    } finally {
      setIsLoading(false);
    }
  };

  const fetchPurchasesForCategory = async (tabIndex) => {
    const category = purchaseCategories[tabIndex];
    if (!category || !userData) return;

    const categoryId = category.id || category.categoryId;
    const userId = userData.userDataId;

    setLoadingPurchases(prev => ({ ...prev, [categoryId]: true }));

    try {
      const response = await fetch('API_ENDPOINTS.LIST_PURCHASE', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ categoryId: categoryId, userId: userId })
      });

      if (response.ok) {
        const result = await response.json();
        setPurchaseData(prev => ({ ...prev, [categoryId]: result.data || result || [] }));
      }
    } catch (error) {
      console.error('Error fetching purchases:', error);
      setPurchaseData(prev => ({ ...prev, [categoryId]: [] }));
    } finally {
      setLoadingPurchases(prev => ({ ...prev, [categoryId]: false }));
    }
  };

  useEffect(() => {
    fetchPurchaseCategories();
    const storedUserData = localStorage.getItem('userData');
    if (storedUserData) {
      try {
        const parsedUserData = JSON.parse(storedUserData);
        setUserData(parsedUserData);
        setPurchaseForm(prev => ({ ...prev, userId: parsedUserData.userDataId || '' }));
      } catch (error) {
        console.error('Error parsing user data:', error);
      }
    }
  }, []);

  useEffect(() => {
    if (purchaseCategories.length > 0 && userData && activeTab >= 0) {
      fetchPurchasesForCategory(activeTab);
    }
  }, [activeTab, purchaseCategories.length, userData]);

  const handleTabClick = (index) => {
    setActiveTab(index);
  };

  const handleAddPurchase = () => {
    const activeCategory = purchaseCategories[activeTab];
    if (activeCategory) {
      setPurchaseForm(prev => ({
        ...prev,
        categoryId: activeCategory.id || activeCategory.categoryId || ''
      }));
    }
    setShowAddPurchaseForm(!showAddPurchaseForm);
    setApiResponse(null);
  };

  const handleCloseForm = () => {
    setShowAddPurchaseForm(false);
    setPurchaseForm({
      categoryId: '',
      userId: userData?.userDataId || '',
      purchaseDate: new Date().toISOString().slice(0, 16),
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
    setPurchaseForm(prev => ({ ...prev, [name]: value }));
    if (apiResponse) setApiResponse(null);
  };

  const calculateTotal = () => {
    const quantity = parseFloat(purchaseForm.quantity) || 0;
    const unitPrice = parseFloat(purchaseForm.unitPrice) || 0;
    const total = quantity * unitPrice;
    const subTotal = total * 0.9;
    
    setPurchaseForm(prev => ({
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
        ...purchaseForm,
        categoryId: parseInt(purchaseForm.categoryId),
        userId: parseInt(purchaseForm.userId),
        quantity: parseFloat(purchaseForm.quantity),
        unitPrice: parseFloat(purchaseForm.unitPrice),
        total: parseFloat(purchaseForm.total),
        subTotal: parseFloat(purchaseForm.subTotal),
        purchaseDate: new Date(purchaseForm.purchaseDate).toISOString()
      };

      const response = await fetch('API_ENDPOINTS.CREATE_PURCHASE', {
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
            fetchPurchasesForCategory(activeTab);
          }, 2000);
        }
      } else {
        setApiResponse({
          errorCode: response.status,
          errorMessage: 'Network error. Please try again.'
        });
      }
    } catch (error) {
      console.error('Create Purchase Error:', error);
      setApiResponse({
        errorCode: 500,
        errorMessage: 'Network error. Please try again.'
      });
    } finally {
      setIsSubmitting(false);
    }
  };

  const handleShowPurchaseDetails = (purchase) => {
    setSelectedPurchase(purchase);
    setShowPurchaseDetails(true);
  };

  const handleClosePurchaseDetails = () => {
    setShowPurchaseDetails(false);
    setSelectedPurchase(null);
  };

  return (
    <div className="dashboard-container">
      <AppSidebar />

      
      <div className="main-content">
        <header className="dashboard-header">
          <div className="header-content">
            <h1>Purchase Management</h1>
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
                  <p className="text-gray-600">Loading purchase categories...</p>
                </div>
              </div>
            ) : purchaseCategories.length > 0 ? (
              <div className="bg-white rounded-xl shadow-lg">
                <div className="border-b border-gray-200">
                  <nav className="flex space-x-8 px-6">
                    {purchaseCategories.map((category, index) => (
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
                  {showAddPurchaseForm && (
                    <div className="bg-white rounded-lg p-6 shadow-sm border border-gray-200 mb-6">
                      <div className="flex justify-between items-center mb-4">
                        <h3 className="text-lg font-semibold text-gray-800">Add New Purchase</h3>
                        <button onClick={handleCloseForm} className="text-gray-400 hover:text-gray-600 text-2xl font-bold">×</button>
                      </div>

                      <form onSubmit={handleSubmit}>
                        <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Category *</label>
                            <input type="text" name="categoryName" value={purchaseCategories[activeTab]?.categoryName || purchaseCategories[activeTab]?.name || 'Unknown Category'} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">User *</label>
                            <input type="text" name="userName" value={userData?.userName || 'Unknown User'} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Purchase Date *</label>
                            <input type="datetime-local" name="purchaseDate" value={purchaseForm.purchaseDate} onChange={handleInputChange} required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode *</label>
                            <select name="paymentMode" value={purchaseForm.paymentMode} onChange={handleInputChange} required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500">
                              <option value="CASH">Cash</option>
                              <option value="CARD">Card</option>
                              <option value="BANK_TRANSFER">Bank Transfer</option>
                              <option value="CHEQUE">Cheque</option>
                              <option value="ONLINE">Online</option>
                            </select>
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Company Name *</label>
                            <input type="text" name="companyName" value={purchaseForm.companyName} onChange={handleInputChange} placeholder="e.g., ABC Company Ltd." required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company Name *</label>
                            <input type="text" name="payCompanyName" value={purchaseForm.payCompanyName} onChange={handleInputChange} placeholder="e.g., XYZ Traders Inc." required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Quantity *</label>
                            <input type="number" step="0.01" name="quantity" value={purchaseForm.quantity} onChange={handleInputChange} onBlur={calculateTotal} placeholder="e.g., 20.0" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price *</label>
                            <input type="number" step="0.01" name="unitPrice" value={purchaseForm.unitPrice} onChange={handleInputChange} onBlur={calculateTotal} placeholder="e.g., 7.50" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Total *</label>
                            <input type="number" step="0.01" name="total" value={purchaseForm.total} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total *</label>
                            <input type="number" step="0.01" name="subTotal" value={purchaseForm.subTotal} readOnly className="w-full px-3 py-2 border border-gray-300 rounded-lg bg-gray-50 text-gray-600" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Description *</label>
                            <input type="text" name="description" value={purchaseForm.description} onChange={handleInputChange} placeholder="e.g., Purchase of office supplies" required className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div>
                            <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                            <input type="text" name="description2" value={purchaseForm.description2} onChange={handleInputChange} placeholder="e.g., Additional details" className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500" />
                          </div>

                          <div className="md:col-span-4">
                            <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                            <textarea name="remarks" value={purchaseForm.remarks} onChange={handleInputChange} rows="1" placeholder="e.g., Important notes about this purchase" className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"></textarea>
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
                          <button type="submit" disabled={isSubmitting} className="flex-1 px-4 py-3 bg-primary-500 text-white rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200 disabled:opacity-50 disabled:cursor-not-allowed">{isSubmitting ? 'Creating...' : 'Create Purchase'}</button>
                        </div>
                      </form>
                    </div>
                  )}

                  <div className="bg-gray-50 rounded-lg p-6">
                    <div className="flex justify-between items-center mb-4">
                      <h3 className="text-lg font-medium text-gray-800">Purchases</h3>
                      <button 
                        onClick={handleAddPurchase}
                        className="bg-primary-500 text-white px-4 py-2 rounded-lg text-sm font-medium hover:bg-primary-600 transition-colors"
                      >
                        {showAddPurchaseForm ? '− Hide Form' : '+ Add Purchase'}
                      </button>
                    </div>

                    {loadingPurchases[purchaseCategories[activeTab]?.id || purchaseCategories[activeTab]?.categoryId] && (
                      <div className="text-center py-8">
                        <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary-500 mx-auto mb-4"></div>
                        <p className="text-gray-600">Loading purchases...</p>
                      </div>
                    )}

                    {!loadingPurchases[purchaseCategories[activeTab]?.id || purchaseCategories[activeTab]?.categoryId] && (
                      <>
                        {(() => {
                          const categoryId = purchaseCategories[activeTab]?.id || purchaseCategories[activeTab]?.categoryId;
                          const purchases = purchaseData[categoryId] || [];
                          
                          if (purchases.length > 0) {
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
                                    {purchases.map((purchase, index) => (
                                      <tr key={index} className="hover:bg-gray-50">
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {new Date(purchase.purchaseDate).toLocaleDateString()}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {purchase.companyName || 'N/A'}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {purchase.payCompanyName || 'N/A'}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {purchase.description || 'No description'}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          {purchase.quantity || 0}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          ${parseFloat(purchase.unitPrice || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm font-semibold text-gray-900 border-b border-gray-100">
                                          ${parseFloat(purchase.total || 0).toFixed(2)}
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                                            purchase.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                                            purchase.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                                            purchase.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                                            purchase.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                                            purchase.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                                            'bg-gray-100 text-gray-800'
                                          }`}>
                                            {purchase.paymentMode || 'Unknown'}
                                          </span>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <div className="max-w-48 truncate" title={purchase.remarks}>
                                            {purchase.remarks || '-'}
                                          </div>
                                        </td>
                                        <td className="px-4 py-3 text-sm text-gray-900 border-b border-gray-100">
                                          <button
                                            onClick={() => handleShowPurchaseDetails(purchase)}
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
                                <div className="text-4xl mb-4">🛒</div>
                                <p className="text-lg font-medium mb-2">No purchases yet</p>
                                <p className="text-sm">Add purchases to this category to see them here.</p>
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
                    No Purchase Categories Found
                  </h3>
                  <p className="text-gray-600 mb-4">
                    No purchase categories have been created yet.
                  </p>
                  <button 
                    onClick={() => navigate('/category')}
                    className="bg-primary-500 text-white px-6 py-2 rounded-lg font-medium hover:bg-primary-600 transition-colors duration-200"
                  >
                    Create Purchase Categories
                  </button>
                </div>
              </div>
            )}
          </div>
        </main>
      </div>

      {/* Purchase Details Popup */}
      {showPurchaseDetails && selectedPurchase && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-lg p-6 max-w-2xl w-full mx-4 max-h-[90vh] overflow-y-auto">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-xl font-semibold text-gray-800">Purchase Details</h2>
              <button
                onClick={handleClosePurchaseDetails}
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
                  <p className="text-gray-900">{new Date(selectedPurchase.purchaseDate).toLocaleDateString()}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Company</label>
                  <p className="text-gray-900">{selectedPurchase.companyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Pay Company</label>
                  <p className="text-gray-900">{selectedPurchase.payCompanyName || 'N/A'}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Payment Mode</label>
                  <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${
                    selectedPurchase.paymentMode === 'CASH' ? 'bg-green-100 text-green-800' :
                    selectedPurchase.paymentMode === 'CARD' ? 'bg-blue-100 text-blue-800' :
                    selectedPurchase.paymentMode === 'BANK_TRANSFER' ? 'bg-purple-100 text-purple-800' :
                    selectedPurchase.paymentMode === 'CHEQUE' ? 'bg-yellow-100 text-yellow-800' :
                    selectedPurchase.paymentMode === 'ONLINE' ? 'bg-indigo-100 text-indigo-800' :
                    'bg-gray-100 text-gray-800'
                  }`}>
                    {selectedPurchase.paymentMode || 'Unknown'}
                  </span>
                </div>
              </div>

              {/* Financial Information */}
              <div className="space-y-4">
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Quantity</label>
                  <p className="text-gray-900">{selectedPurchase.quantity || 0}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Unit Price</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedPurchase.unitPrice || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Total</label>
                  <p className="text-gray-900 font-semibold">{`AED ${parseFloat(selectedPurchase.total || 0).toFixed(2)}`}</p>
                </div>
                
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Sub Total</label>
                  <p className="text-gray-900">{`AED ${parseFloat(selectedPurchase.subTotal || 0).toFixed(2)}`}</p>
                </div>
              </div>
            </div>

            {/* Description and Remarks */}
            <div className="mt-6 space-y-4">
              <div>
                <label className="block text-sm font-medium text-gray-700 mb-1">Description</label>
                <p className="text-gray-900">{selectedPurchase.description || 'No description'}</p>
              </div>
              
              {selectedPurchase.description2 && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Description 2</label>
                  <p className="text-gray-900">{selectedPurchase.description2}</p>
                </div>
              )}
              
              {selectedPurchase.remarks && (
                <div>
                  <label className="block text-sm font-medium text-gray-700 mb-1">Remarks</label>
                  <p className="text-gray-900">{selectedPurchase.remarks}</p>
                </div>
              )}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default Purchase;
