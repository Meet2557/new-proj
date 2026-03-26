package com.airfranceklm.controller;

import com.airfranceklm.service.NotificationService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notification")
public class NotificationController {    private final NotificationService service;
    public NotificationController(NotificationService service) { this.service = service; }
    @GetMapping("/list")
    public ApiResponse<?> list() { return ApiResponse.ok(service.execute("list"), "Success"); }
    @PutMapping("/read")
    public ApiResponse<?> read() { return ApiResponse.ok(service.execute("read"), "Success"); }
    @PutMapping("/read-all")
    public ApiResponse<?> readall() { return ApiResponse.ok(service.execute("read-all"), "Success"); }
    @DeleteMapping("/delete")
    public ApiResponse<?> deleteOne() { return ApiResponse.ok(service.execute("delete"), "Success"); }
}