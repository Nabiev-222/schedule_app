package com.example.schedule;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ScheduleController {

    @GetMapping("/day/{day}")
    public List<Lesson> getDay(@PathVariable String day) {
        return ScheduleStorage.schedule.getOrDefault(day, new ArrayList<>());
    }
}
