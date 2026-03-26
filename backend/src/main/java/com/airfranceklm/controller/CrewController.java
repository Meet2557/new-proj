package com.airfranceklm.controller;

import com.airfranceklm.service.CrewService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/crew")
public class CrewController {    private final CrewService service;
    public CrewController(CrewService service) { this.service = service; }
    @GetMapping("/list")
    public ApiResponse<?> list() { return ApiResponse.ok(service.execute("list"), "Success"); }
    @GetMapping("/by-id")
    public ApiResponse<?> byid() { return ApiResponse.ok(service.execute("by-id"), "Success"); }
    @PostMapping("/create")
    public ApiResponse<?> create() { return ApiResponse.ok(service.execute("create"), "Success"); }
    @PutMapping("/update")
    public ApiResponse<?> update() { return ApiResponse.ok(service.execute("update"), "Success"); }
    @GetMapping("/schedule")
    public ApiResponse<?> schedule() { return ApiResponse.ok(service.execute("schedule"), "Success"); }
    @PostMapping("/assign")
    public ApiResponse<?> assign() { return ApiResponse.ok(service.execute("assign"), "Success"); }
    @DeleteMapping("/unassign")
    public ApiResponse<?> unassign() { return ApiResponse.ok(service.execute("unassign"), "Success"); }
}