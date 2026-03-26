import { createSlice } from "@reduxjs/toolkit";
const adminSlice = createSlice({ name: "admin", initialState: {}, reducers: { setState: (state, action) => ({ ...state, ...action.payload }) } });
export const { setState } = adminSlice.actions;
export default adminSlice.reducer;
