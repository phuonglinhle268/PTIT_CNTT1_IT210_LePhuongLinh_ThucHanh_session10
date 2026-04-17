package org.example.java_web_session10.controller;

import org.example.java_web_session10.dto.TaskItemDTO;
import org.example.java_web_session10.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new TaskItem("1", "Java Web", LocalDate.now().plusDays(3), "HIGH"));
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("taskDTO", new TaskItemDTO());
        return "task-form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("taskDTO") TaskItemDTO dto,
                       BindingResult result) {

        if (result.hasErrors()) {
            return "task-form";
        }

        TaskItem task = new TaskItem();
        task.setId(String.valueOf(tasks.size() + 1));
        task.setTitle(dto.getTitle());
        task.setDeadline(dto.getDeadline());
        task.setPriority(dto.getPriority());

        tasks.add(task);

        return "redirect:/tasks";
    }


}
