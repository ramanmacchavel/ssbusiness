// API Configuration
const API_CONFIG = {
  // Development environment (using Vite proxy)
  development: {
    baseURL: '/api',
    fullURL: 'http://localhost:5173/api'
  },
  // Production environment (direct API calls)
  production: {
    //baseURL: 'http://66.29.149.191:8080',
    //fullURL: 'http://66.29.149.191:8080'
    baseURL: 'https://api.ssbusinesssetup.com',
    fullURL: 'https://api.ssbusinesssetup.com'
  }
};

// Determine current environment
const isDevelopment = import.meta.env.DEV;
const currentConfig = isDevelopment ? API_CONFIG.development : API_CONFIG.production;

// API Endpoints
export const API_ENDPOINTS = {
  // Authentication
  // Using dedicated auth endpoint provided by backend
  LOGIN: 'https://api.ssbusinesssetup.com/ssbusiness/v1.0/checkBackOfficeUser',
  
  // Categories
  LIST_CATEGORY: `${currentConfig.baseURL}/ssbusiness/accounts/listCategory`,
  CREATE_CATEGORY: `${currentConfig.baseURL}/ssbusiness/accounts/createCategory`,
  
  // Expenses
  LIST_EXPENSE: `${currentConfig.baseURL}/ssbusiness/accounts/listExpense`,
  CREATE_EXPENSE: `${currentConfig.baseURL}/ssbusiness/accounts/createExpense`,
  
  // General Entries
  LIST_GENERAL_ENTRY: `${currentConfig.baseURL}/ssbusiness/accounts/listGeneralEntry`,
  CREATE_GENERAL_ENTRY: `${currentConfig.baseURL}/ssbusiness/accounts/createGeneralEntry`,
  
  // Invoices
  LIST_INVOICE: `${currentConfig.baseURL}/ssbusiness/accounts/listInvoice`,
  CREATE_INVOICE: `${currentConfig.baseURL}/ssbusiness/accounts/createInvoice`,
  
  // Payments
  LIST_PAYMENT: `${currentConfig.baseURL}/ssbusiness/accounts/listPayment`,
  CREATE_PAYMENT: `${currentConfig.baseURL}/ssbusiness/accounts/createPayment`,
  
  // Purchases
  LIST_PURCHASE: `${currentConfig.baseURL}/ssbusiness/accounts/listPurchase`,
  CREATE_PURCHASE: `${currentConfig.baseURL}/ssbusiness/accounts/createPurchase`,
  
  // Received Money
  LIST_RECEIVED_MONEY: `${currentConfig.baseURL}/ssbusiness/accounts/listReceivedMoney`,
  CREATE_RECEIVED_MONEY: `${currentConfig.baseURL}/ssbusiness/accounts/createReceivedMoney`,
  
  // Users
  LIST_USER: `${currentConfig.baseURL}/ssbusiness/accounts/listUserData`,
  CREATE_USER: `${currentConfig.baseURL}/ssbusiness/accounts/createUserData`,

  // Tour operations (TourOperationsController @RequestMapping "/tour-ops", WAR context /ssbusiness)
  TOUR_OPS_BASE: `${currentConfig.baseURL}/ssbusiness/tour-ops`
};

// Helper function to get API URL
export const getApiUrl = (endpoint) => {
  return API_ENDPOINTS[endpoint];
};

// Helper function to make API calls
export const apiCall = async (endpoint, options = {}) => {
  const url = getApiUrl(endpoint);
  const defaultOptions = {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    ...options
  };

  try {
    const response = await fetch(url, defaultOptions);
    console.log(`${endpoint} Response status:`, response.status);
    
    if (response.ok) {
      const result = await response.json();
      console.log(`${endpoint} Response:`, result);
      return { success: true, data: result };
    } else {
      console.error(`Failed to fetch ${endpoint}:`, response.status, response.statusText);
      return { success: false, error: `HTTP ${response.status}: ${response.statusText}` };
    }
  } catch (error) {
    console.error(`Error fetching ${endpoint}:`, error);
    return { success: false, error: error.message };
  }
};

// Export current environment info for debugging
export const ENV_INFO = {
  isDevelopment,
  currentConfig,
  baseURL: currentConfig.baseURL
};

export default API_ENDPOINTS;
