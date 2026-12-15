import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import Login from './components/Login';
import Dashboard from './components/Dashboard';
import Category from './components/Category';
import Expense from './components/Expense';
import Tour from './components/Tour';
import TourEnquiryPage from './components/tour/TourEnquiryPage';
import TourEnquiryStatusPage from './components/tour/TourEnquiryStatusPage';
import ToursPage from './components/tour/ToursPage';
import DriverPage from './components/tour/DriverPage';
import VehiclePage from './components/tour/VehiclePage';
import GeneralEntry from './components/GeneralEntry';
import Invoice from './components/Invoice';
import Payment from './components/Payment';
import Purchase from './components/Purchase';
import ReceivedMoney from './components/ReceivedMoney';
import Users from './components/Users';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <Routes>
                     <Route path="/" element={<Login />} />
           <Route path="/dashboard" element={<Dashboard />} />
           <Route path="/category" element={<Category />} />
           <Route path="/tour" element={<Tour />}>
             <Route index element={<Navigate to="enquiry" replace />} />
             <Route path="enquiry" element={<TourEnquiryPage />} />
             <Route path="enquiry-status" element={<TourEnquiryStatusPage />} />
             <Route path="tours" element={<ToursPage />} />
             <Route path="driver" element={<DriverPage />} />
             <Route path="vehicle" element={<VehiclePage />} />
           </Route>
           <Route path="/expense" element={<Expense />} />
           <Route path="/generalentry" element={<GeneralEntry />} />
           <Route path="/invoice" element={<Invoice />} />
           <Route path="/payment" element={<Payment />} />
           <Route path="/purchase" element={<Purchase />} />
           <Route path="/receivedmoney" element={<ReceivedMoney />} />
           <Route path="/users" element={<Users />} />
           <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
