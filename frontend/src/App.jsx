import { Link, Route, Routes } from "react-router-dom";
import HomePage from "./pages/HomePage";
import FlightSearchResults from "./pages/FlightSearchResults";
import FlightDetails from "./pages/FlightDetails";
import BookingFlow from "./pages/BookingFlow";
import BookingConfirmation from "./pages/BookingConfirmation";
import MyBookings from "./pages/MyBookings";
import BookingDetail from "./pages/BookingDetail";
import OnlineCheckIn from "./pages/OnlineCheckIn";
import FlightStatus from "./pages/FlightStatus";
import LoyaltyPage from "./pages/LoyaltyPage";
import AdminDashboard from "./pages/AdminDashboard";
import FlightManagement from "./pages/FlightManagement";
import CrewManagement from "./pages/CrewManagement";
import CargoTracking from "./pages/CargoTracking";
import UserProfile from "./pages/UserProfile";
import NotificationsPage from "./pages/NotificationsPage";

const links = ["/","/search","/flights/1","/booking","/my-bookings","/check-in","/flight-status","/loyalty","/admin","/cargo","/profile","/notifications"];

export default function App() {
  return <div style={{fontFamily:"sans-serif",padding:16}}>
    <nav style={{display:"flex",gap:8,flexWrap:"wrap",marginBottom:12}}>{links.map(l=><Link key={l} to={l}>{l}</Link>)}</nav>
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/search" element={<FlightSearchResults />} />
      <Route path="/flights/:id" element={<FlightDetails />} />
      <Route path="/booking" element={<BookingFlow />} />
      <Route path="/booking/confirmation/:pnr" element={<BookingConfirmation />} />
      <Route path="/my-bookings" element={<MyBookings />} />
      <Route path="/bookings/:pnr" element={<BookingDetail />} />
      <Route path="/check-in" element={<OnlineCheckIn />} />
      <Route path="/flight-status" element={<FlightStatus />} />
      <Route path="/loyalty" element={<LoyaltyPage />} />
      <Route path="/admin" element={<AdminDashboard />} />
      <Route path="/admin/flights" element={<FlightManagement />} />
      <Route path="/admin/crew" element={<CrewManagement />} />
      <Route path="/cargo" element={<CargoTracking />} />
      <Route path="/profile" element={<UserProfile />} />
      <Route path="/notifications" element={<NotificationsPage />} />
    </Routes>
  </div>
}
