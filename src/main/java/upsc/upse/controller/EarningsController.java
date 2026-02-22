package upsc.upse.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upsc.upse.dto.EarningsResponse;
import upsc.upse.service.EarningsService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teacher/earnings")
@RequiredArgsConstructor
public class EarningsController {

    private final EarningsService earningsService;

    /* GET EARNINGS BY TEACHER */
    @GetMapping("/{teacherId}")
    public ResponseEntity<List<EarningsResponse>> getByTeacher(@PathVariable Long teacherId) {
        return ResponseEntity.ok(earningsService.getEarningsByTeacher(teacherId));
    }

    /* GET TOTAL EARNINGS BY TEACHER */
    @GetMapping("/{teacherId}/total")
    public ResponseEntity<Map<String, Object>> getTotalEarnings(@PathVariable Long teacherId) {
        Double total = earningsService.getTotalEarnings(teacherId);
        Map<String, Object> response = new HashMap<>();
        response.put("teacherId", teacherId);
        response.put("totalEarnings", total);
        return ResponseEntity.ok(response);
    }
}
