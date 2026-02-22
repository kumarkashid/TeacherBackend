package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.TeacherDashboardResponse;
import upsc.upse.entity.Teacher;
import upsc.upse.service.TeacherDashboardService;

@RestController
@RequestMapping("/api/teacher/dashboard")
@RequiredArgsConstructor
public class TeacherDashboardController {

    private final TeacherDashboardService dashboardService;

    @GetMapping
    public TeacherDashboardResponse getDashboard(
            @AuthenticationPrincipal Teacher teacher) {

        return dashboardService.getDashboard(teacher);
    }
}
