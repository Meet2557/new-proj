package com.airfranceklm.controller;

import com.airfranceklm.service.FlightService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/flight")
public class FlightController {    private final FlightService service;
    public FlightController(FlightService service) { this.service = service; }
    @GetMapping("/search")
    public ApiResponse<?> search() { return ApiResponse.ok(service.execute("search"), "Success"); }
    @GetMapping("/by-id")
    public ApiResponse<?> byid() { return ApiResponse.ok(service.execute("by-id"), "Success"); }
    @GetMapping("/seats")
    public ApiResponse<?> seats() { return ApiResponse.ok(service.execute("seats"), "Success"); }
    @GetMapping("/by-number")
    public ApiResponse<?> bynumber() { return ApiResponse.ok(service.execute("by-number"), "Success"); }
    @GetMapping("/status")
    public ApiResponse<?> status() { return ApiResponse.ok(service.execute("status"), "Success"); }
    @GetMapping("/departures")
    public ApiResponse<?> departures() { return ApiResponse.ok(service.execute("departures"), "Success"); }
    @GetMapping("/arrivals")
    public ApiResponse<?> arrivals() { return ApiResponse.ok(service.execute("arrivals"), "Success"); }
    @PostMapping("/create")
    public ApiResponse<?> create() { return ApiResponse.ok(service.execute("create"), "Success"); }
    @PutMapping("/update")
    public ApiResponse<?> update() { return ApiResponse.ok(service.execute("update"), "Success"); }
    @PutMapping("/update-status")
    public ApiResponse<?> updatestatus() { return ApiResponse.ok(service.execute("update-status"), "Success"); }
    @DeleteMapping("/cancel")
    public ApiResponse<?> cancel() { return ApiResponse.ok(service.execute("cancel"), "Success"); }
}