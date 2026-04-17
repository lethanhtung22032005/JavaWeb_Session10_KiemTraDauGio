package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private List<TaskItem> taskList = new ArrayList<>();

    @RequestMapping("/list")
    public String listTasks(org.springframework.ui.Model model) {
        taskList.add(new TaskItem("1", "Task 1", "2024-06-30", "High"));
        taskList.add(new TaskItem("2", "Task 2", "2024-07-15", "Medium"));
        taskList.add(new TaskItem("3", "Task 3", "2024-08-01", "Low"));
        model.addAttribute("taskList", taskList);
        return "task_form";
    }

    @RequestMapping("/add")
    public String addTasks(org.springframework.ui.Model model) {
        taskList.add(new TaskItem("1", "Task 1", "2024-06-30", "High"));
        taskList.add(new TaskItem("2", "Task 2", "2024-07-15", "Medium"));
        taskList.add(new TaskItem("3", "Task 3", "2024-08-01", "Low"));
        model.addAttribute("taskList", taskList);
        return "task_add";
    }


}
