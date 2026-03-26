import { createSlice } from "@reduxjs/toolkit";
const flightSlice = createSlice({ name: "flight", initialState: {}, reducers: { setState: (state, action) => ({ ...state, ...action.payload }) } });
export const { setState } = flightSlice.actions;
export default flightSlice.reducer;
