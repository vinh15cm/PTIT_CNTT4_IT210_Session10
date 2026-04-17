package org.example.project_base_spring_mvc.Controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        // Mock data
        tasks.add(new TaskItem("1", "Học Spring MVC", LocalDate.now().plusDays(2), "HIGH"));
        tasks.add(new TaskItem("2", "Làm bài tập", LocalDate.now().plusDays(3), "MEDIUM"));
    }

    // ✅ Hiển thị list
    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    // ✅ Hiển thị form
    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    // ✅ Xử lý submit
    @PostMapping("/tasks")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem task,
                           BindingResult result) {

        // ❌ Nếu lỗi
        if (result.hasErrors()) {
            return "task-form"; // giữ lại dữ liệu + show lỗi
        }

        // ✅ Nếu đúng
        tasks.add(task);

        return "redirect:/tasks"; // tránh duplicate khi F5
    }
}