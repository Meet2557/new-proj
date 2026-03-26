package com.airfranceklm.controller;

import com.airfranceklm.service.BookingService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {    private final BookingService service;
    public BookingController(BookingService service) { this.service = service; }
    @PostMapping("/create")
    public ApiResponse<?> create() { return ApiResponse.ok(service.execute("create"), "Success"); }
    @GetMapping("/by-id")
    public ApiResponse<?> byid() { return ApiResponse.ok(service.execute("by-id"), "Success"); }
    @GetMapping("/by-pnr")
    public ApiResponse<?> bypnr() { return ApiResponse.ok(service.execute("by-pnr"), "Success"); }
    @GetMapping("/my-bookings")
    public ApiResponse<?> mybookings() { return ApiResponse.ok(service.execute("my-bookings"), "Success"); }
    @DeleteMapping("/cancel")
    public ApiResponse<?> cancel() { return ApiResponse.ok(service.execute("cancel"), "Success"); }
    @PutMapping("/confirm")
    public ApiResponse<?> confirm() { return ApiResponse.ok(service.execute("confirm"), "Success"); }
    @PostMapping("/check-in")
    public ApiResponse<?> checkin() { return ApiResponse.ok(service.execute("check-in"), "Success"); }
    @GetMapping("/boarding-pass")
    public ApiResponse<?> boardingpass() { return ApiResponse.ok(service.execute("boarding-pass"), "Success"); }
    @PostMapping("/add-baggage")
    public ApiResponse<?> addbaggage() { return ApiResponse.ok(service.execute("add-baggage"), "Success"); }
    @PostMapping("/select-seat")
    public ApiResponse<?> selectseat() { return ApiResponse.ok(service.execute("select-seat"), "Success"); }
    @PostMapping("/upgrade")
    public ApiResponse<?> upgrade() { return ApiResponse.ok(service.execute("upgrade"), "Success"); }
}