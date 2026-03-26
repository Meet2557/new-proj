import { configureStore } from "@reduxjs/toolkit";
import auth from "./authSlice";
import flight from "./flightSlice";
import booking from "./bookingSlice";
import loyalty from "./loyaltySlice";
import notification from "./notificationSlice";
import admin from "./adminSlice";

export default configureStore({ reducer: { auth, flight, booking, loyalty, notification, admin } });
