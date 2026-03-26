package com.airfranceklm.controller;

import com.airfranceklm.service.LoyaltyService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/loyalty")
public class LoyaltyController {    private final LoyaltyService service;
    public LoyaltyController(LoyaltyService service) { this.service = service; }
    @GetMapping("/my-account")
    public ApiResponse<?> myaccount() { return ApiResponse.ok(service.execute("my-account"), "Success"); }
    @GetMapping("/my-transactions")
    public ApiResponse<?> mytransactions() { return ApiResponse.ok(service.execute("my-transactions"), "Success"); }
    @PostMapping("/redeem")
    public ApiResponse<?> redeem() { return ApiResponse.ok(service.execute("redeem"), "Success"); }
    @GetMapping("/tiers")
    public ApiResponse<?> tiers() { return ApiResponse.ok(service.execute("tiers"), "Success"); }
    @GetMapping("/calculate-miles")
    public ApiResponse<?> calculatemiles() { return ApiResponse.ok(service.execute("calculate-miles"), "Success"); }
    @PostMapping("/transfer")
    public ApiResponse<?> transfer() { return ApiResponse.ok(service.execute("transfer"), "Success"); }
}