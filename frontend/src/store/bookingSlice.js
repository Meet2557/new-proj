import { createSlice } from "@reduxjs/toolkit";
const bookingSlice = createSlice({ name: "booking", initialState: {}, reducers: { setState: (state, action) => ({ ...state, ...action.payload }) } });
export const { setState } = bookingSlice.actions;
export default bookingSlice.reducer;
