import { createSlice } from "@reduxjs/toolkit";
const notificationSlice = createSlice({ name: "notification", initialState: {}, reducers: { setState: (state, action) => ({ ...state, ...action.payload }) } });
export const { setState } = notificationSlice.actions;
export default notificationSlice.reducer;
