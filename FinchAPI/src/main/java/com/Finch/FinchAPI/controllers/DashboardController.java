package com.Finch.FinchAPI.controllers;

import com.Finch.FinchAPI.dto.dashboard.DashboardResponse;
import com.Finch.FinchAPI.services.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public ResponseEntity<DashboardResponse> getSummary(@RequestAttribute("authenticatedUserId") Long userId) {
        return ResponseEntity.ok(dashboardService.getSummary(userId));
    }
}
