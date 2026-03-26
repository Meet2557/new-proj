package com.airfranceklm.controller;

import com.airfranceklm.service.AirportService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/airport")
public class AirportController {    private final AirportService service;
    public AirportController(AirportService service) { this.service = service; }
    @GetMapping("/list")
    public ApiResponse<?> list() { return ApiResponse.ok(service.execute("list"), "Success"); }
    @GetMapping("/by-id")
    public ApiResponse<?> byid() { return ApiResponse.ok(service.execute("by-id"), "Success"); }
    @GetMapping("/search")
    public ApiResponse<?> search() { return ApiResponse.ok(service.execute("search"), "Success"); }
    @GetMapping("/info")
    public ApiResponse<?> info() { return ApiResponse.ok(service.execute("info"), "Success"); }
    @PostMapping("/create")
    public ApiResponse<?> create() { return ApiResponse.ok(service.execute("create"), "Success"); }
    @PutMapping("/update")
    public ApiResponse<?> update() { return ApiResponse.ok(service.execute("update"), "Success"); }
}