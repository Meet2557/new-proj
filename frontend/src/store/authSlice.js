import { createSlice } from "@reduxjs/toolkit";
const authSlice = createSlice({ name: "auth", initialState: {}, reducers: { setState: (state, action) => ({ ...state, ...action.payload }) } });
export const { setState } = authSlice.actions;
export default authSlice.reducer;
