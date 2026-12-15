import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { API_ENDPOINTS } from '../config/api';
import AppSidebar from './AppSidebar';
import './Dashboard.css';

function Category() {
  const navigate = useNavigate();
  const [userData, setUserData] = useState(null);
  const [selectedCategory, setSelectedCategory] = useState(1);
  const [categoryList, setCategoryList] = useState([]);
  const [isLoadingList, setIsLoadingList] = useState(false);
  const [showCreateModal, setShowCreateModal] = useState(false);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [apiResponse, setApiResponse] = useState(null);
  const [newCategory, setNewCategory] = useState({
    categoryName: '',
    description: '',
    categoryType: 1
  });

  const categoryOptions = [
    { value: 1, label: 'Expense' },
    { value: 2, label: 'General Entry' },
    { value: 3, label: 'Invoice' },
    { value: 4, label: 'Payment' },
    { value: 5, label: 'Purchase' },
    { value: 6, label: 'Received Money' }
  ];

  useEffect(() => {
    const storedUserData = localStorage.getItem('userData');
    if (storedUserData) {
      try {
        const parsedUserData = JSON.parse(storedUserData);
        setUserData(parsedUserData);
        fetchCategoryList();
      } catch (error) {
        console.error('Error parsing user data:', error);
        navigate('/');
      }
    } else {
      navigate('/');
    }
  }, [navigate]);

  useEffect(() => {
    if (userData) {
      fetchCategoryList();
    }
  }, [selectedCategory, userData]);

  const fetchCategoryList = async () => {
    setIsLoadingList(true);
    try {
      const response = await fetch(API_ENDPOINTS.LIST_CATEGORY, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ categoryType: selectedCategory })
      });

      console.log('Category List Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('Category List Response:', result);
        setCategoryList(result.data || result || []);
      } else {
        console.error('Failed to fetch category list');
        setCategoryList([]);
      }
    } catch (error) {
      console.error('Error fetching category list:', error);
      setCategoryList([]);
    } finally {
      setIsLoadingList(false);
    }
  };

  const handleCreateCategory = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setApiResponse(null);

    try {
      const response = await fetch(API_ENDPOINTS.CREATE_CATEGORY, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(newCategory)
      });

      console.log('Create Category Response status:', response.status);
      
      if (response.ok) {
        const result = await response.json();
        console.log('Create Category Response:', result);
        setApiResponse(result);
        
        if (result.errorCode === 200) {
          setNewCategory({ categoryName: '', description: '', categoryType: selectedCategory });
          setShowCreateModal(false);
          fetchCategoryList(); // Refresh the list
        }
      } else {
        console.error('Failed to create category');
        setApiResponse({ errorCode: response.status, errorMessage: 'Failed to create category' });
      }
    } catch (error) {
      console.error('Error creating category:', error);
      setApiResponse({ errorCode: 500, errorMessage: 'Network error occurred' });
    } finally {
      setIsSubmitting(false);
    }
  };

  const handleLogout = () => {
    // Clear user data from localStorage
    localStorage.removeItem('userData');
    console.log('User logged out, localStorage cleared');
    navigate('/');
  };

  return (
    <div className="dashboard-container">
      <AppSidebar />

      
      {/* Main Content */}
      <div className="main-content">
        <header className="dashboard-header">
          <div className="header-content">
            <h1>Category Management</h1>
            <button className="logout-button" onClick={handleLogout}>
              Logout
            </button>
          </div>
        </header>

        <main className="dashboard-main">
          <div className="max-w-4xl mx-auto">
            {/* Category Selection Section */}
            <div className="bg-white rounded-xl shadow-lg p-8 mb-8">
              <h2 className="text-2xl font-semibold text-gray-800 mb-6 pb-3 border-b border-gray-200">
                Category Selection
              </h2>
              <div className="space-y-6">
                <div className="flex items-center gap-4">
                  <label htmlFor="category-select" className="text-gray-700 font-medium text-lg min-w-[140px]">
                    Select Category:
                  </label>
                  <select
                    id="category-select"
                    value={selectedCategory}
                    onChange={(e) => setSelectedCategory(parseInt(e.target.value))}
                    className="flex-1 max-w-md px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500 bg-white text-gray-700 text-lg"
                  >
                    <option value="">Choose a category...</option>
                    {categoryOptions.map((option) => (
                      <option key={option.value} value={option.value}>
                        {option.label}
                      </option>
                    ))}
                  </select>
                  <button
                    onClick={() => setShowCreateModal(true)}
                    className="bg-green-500 text-white px-6 py-3 rounded-lg font-medium hover:bg-green-600 transition-colors duration-200 flex items-center gap-2"
                  >
                    <span>+</span>
                    Create New
                  </button>
                </div>
                
                {selectedCategory && (
                  <div className="bg-blue-50 border border-blue-200 rounded-lg p-4">
                    <p className="text-blue-800">
                      <span className="font-semibold">Selected Category:</span> 
                      <span className="ml-2 text-lg font-bold text-primary-600">
                        {categoryOptions.find(opt => opt.value === selectedCategory)?.label}
                      </span>
                    </p>
                  </div>
                )}
              </div>
            </div>

            {/* Category List Display */}
            {selectedCategory && (
              <div className="bg-white rounded-xl shadow-lg p-8">
                <div className="flex justify-between items-center mb-6">
                  <h3 className="text-xl font-semibold text-gray-800">
                    {categoryOptions.find(opt => opt.value === selectedCategory)?.label} Items
                  </h3>
                  {isLoadingList && (
                    <div className="flex items-center gap-2 text-gray-600">
                      <div className="animate-spin rounded-full h-4 w-4 border-b-2 border-primary-500"></div>
                      <span>Loading...</span>
                    </div>
                  )}
                </div>
                
                {isLoadingList ? (
                  <div className="text-center py-12">
                    <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-500 mx-auto mb-4"></div>
                    <p className="text-gray-600">Loading category items...</p>
                  </div>
                ) : categoryList.length > 0 ? (
                  <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                    {categoryList.map((item, index) => (
                      <div key={index} className="bg-gray-50 rounded-lg p-4 border border-gray-200">
                        <div className="flex justify-between items-start mb-2">
                          <h4 className="font-semibold text-gray-800">
                            {item.categoryName || item.name || `Item ${index + 1}`}
                          </h4>
                          <span className="text-xs bg-green-100 text-green-800 px-2 py-1 rounded-full">
                            {item.status || 'Active'}
                          </span>
                        </div>
                        <p className="text-sm text-gray-600 mb-3">
                          {item.description || item.desc || 'No description available'}
                        </p>
                        <div className="flex gap-2">
                          <button className="text-xs bg-blue-500 text-white px-3 py-1 rounded hover:bg-blue-600 transition-colors">
                            Edit
                          </button>
                          <button className="text-xs bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600 transition-colors">
                            Delete
                          </button>
                        </div>
                      </div>
                    ))}
                  </div>
                ) : (
                  <div className="text-center py-8 text-gray-500">
                    <p>No items found for this category.</p>
                    <p className="text-sm mt-2">Click "Create New" to add items to this category.</p>
                  </div>
                )}
              </div>
            )}

            {/* Show message when no category is selected */}
            {!selectedCategory && (
              <div className="bg-white rounded-xl shadow-lg p-8">
                <div className="text-center py-12">
                  <div className="text-6xl mb-4">📂</div>
                  <h3 className="text-xl font-semibold text-gray-800 mb-2">
                    Select a Category
                  </h3>
                  <p className="text-gray-600">
                    Choose a category from the dropdown above to view its items.
                  </p>
                </div>
              </div>
            )}
          </div>
        </main>
      </div>

      {/* Create Category Modal */}
      {showCreateModal && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50">
          <div className="bg-white rounded-xl shadow-2xl p-8 max-w-md w-full mx-4">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-2xl font-semibold text-gray-800">Create New Category</h2>
              <button
                onClick={() => setShowCreateModal(false)}
                className="text-gray-400 hover:text-gray-600 text-2xl font-bold"
              >
                ×
              </button>
            </div>

            <form onSubmit={handleCreateCategory} className="space-y-6">
              <div>
                <label htmlFor="categoryName" className="block text-sm font-medium text-gray-700 mb-2">
                  Category Name *
                </label>
                <input
                  type="text"
                  id="categoryName"
                  name="categoryName"
                  value={newCategory.categoryName}
                  onChange={(e) => setNewCategory(prev => ({ ...prev, categoryName: e.target.value }))}
                  required
                  className="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                  placeholder="Enter category name"
                />
              </div>

              <div>
                <label htmlFor="description" className="block text-sm font-medium text-gray-700 mb-2">
                  Description *
                </label>
                <textarea
                  id="description"
                  name="description"
                  value={newCategory.description}
                  onChange={(e) => setNewCategory(prev => ({ ...prev, description: e.target.value }))}
                  required
                  rows="3"
                  className="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                  placeholder="Enter category description"
                />
              </div>

              <div>
                <label htmlFor="categoryType" className="block text-sm font-medium text-gray-700 mb-2">
                  Category Type *
                </label>
                <select
                  id="categoryType"
                  name="categoryType"
                  value={newCategory.categoryType}
                  onChange={(e) => setNewCategory(prev => ({ ...prev, categoryType: parseInt(e.target.value) }))}
                  required
                  className="w-full px-4 py-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-primary-500 focus:border-primary-500"
                >
                  {categoryOptions.map((option) => (
                    <option key={option.value} value={option.value}>
                      {option.label}
                    </option>
                  ))}
                </select>
              </div>

              {/* API Response Message */}
              {apiResponse && (
                <div className={`p-4 rounded-lg ${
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

              <div className="flex gap-4 pt-4">
                <button
                  type="button"
                  onClick={() => setShowCreateModal(false)}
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
                  {isSubmitting ? 'Creating...' : 'Create Category'}
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}

export default Category;
