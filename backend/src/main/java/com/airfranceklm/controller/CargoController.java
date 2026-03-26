package com.airfranceklm.controller;

import com.airfranceklm.service.CargoService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cargo")
public class CargoController {    private final CargoService service;
    public CargoController(CargoService service) { this.service = service; }
    @PostMapping("/create")
    public ApiResponse<?> create() { return ApiResponse.ok(service.execute("create"), "Success"); }
    @GetMapping("/track")
    public ApiResponse<?> track() { return ApiResponse.ok(service.execute("track"), "Success"); }
    @GetMapping("/flight")
    public ApiResponse<?> flight() { return ApiResponse.ok(service.execute("flight"), "Success"); }
    @PutMapping("/update-status")
    public ApiResponse<?> updatestatus() { return ApiResponse.ok(service.execute("update-status"), "Success"); }
    @GetMapping("/my-shipments")
    public ApiResponse<?> myshipments() { return ApiResponse.ok(service.execute("my-shipments"), "Success"); }
}