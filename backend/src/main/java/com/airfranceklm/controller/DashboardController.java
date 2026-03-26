package com.airfranceklm.controller;

import com.airfranceklm.service.DashboardService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {    private final DashboardService service;
    public DashboardController(DashboardService service) { this.service = service; }
    @GetMapping("/overview")
    public ApiResponse<?> overview() { return ApiResponse.ok(service.execute("overview"), "Success"); }
    @GetMapping("/revenue")
    public ApiResponse<?> revenue() { return ApiResponse.ok(service.execute("revenue"), "Success"); }
    @GetMapping("/fleet")
    public ApiResponse<?> fleet() { return ApiResponse.ok(service.execute("fleet"), "Success"); }
    @GetMapping("/on-time-performance")
    public ApiResponse<?> ontimeperformance() { return ApiResponse.ok(service.execute("on-time-performance"), "Success"); }
    @GetMapping("/top-routes")
    public ApiResponse<?> toproutes() { return ApiResponse.ok(service.execute("top-routes"), "Success"); }
    @GetMapping("/bookings-trend")
    public ApiResponse<?> bookingstrend() { return ApiResponse.ok(service.execute("bookings-trend"), "Success"); }
    @GetMapping("/seat-load-factor")
    public ApiResponse<?> seatloadfactor() { return ApiResponse.ok(service.execute("seat-load-factor"), "Success"); }
}