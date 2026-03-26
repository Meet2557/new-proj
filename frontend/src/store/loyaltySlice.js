import { createSlice } from "@reduxjs/toolkit";
const loyaltySlice = createSlice({ name: "loyalty", initialState: {}, reducers: { setState: (state, action) => ({ ...state, ...action.payload }) } });
export const { setState } = loyaltySlice.actions;
export default loyaltySlice.reducer;
