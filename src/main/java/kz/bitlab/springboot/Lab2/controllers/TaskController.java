package kz.bitlab.springboot.Lab2.controllers;

import kz.bitlab.springboot.Lab2.Task;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Controller
@RequestMapping("/")
public class TaskController {

    private static final List<Task> tasks = new ArrayList<>();
    private static final AtomicLong idCounter = new AtomicLong(1);

    static {
        addInitialTask(new Task(null, "Complete Task 7 from Spring Boot till the end of lesson",
                "23.10.2020", true));
        addInitialTask(new Task(null, "Clear home and buy foods", "25.10.2020", true));
        addInitialTask(new Task(null, "Complete all home tasks at the weekend", "28.10.2020", false));
        addInitialTask(new Task(null, "Develop simple project in Spring Boot for the final", "12.12.2020", false));
        addInitialTask(new Task(null, "Learn Italian Language",  "01.05.2021", false));
    }

    private static void addInitialTask(Task task) {
        task.setId(idCounter.getAndIncrement());
        tasks.add(task);
    }



    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "list";
    }

    @GetMapping("/new")
    public String newTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "new";
    }

    @PostMapping
    public String createTask(@ModelAttribute Task task) {
        task.setId(idCounter.getAndIncrement());
        tasks.add(task);
        return "redirect:/";
    }

    @GetMapping("/{id}")
    public String viewTask(@PathVariable Long id, Model model) {
        Task task = tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("task", task);
        return "view";
    }

    @GetMapping("/{id}/edit")
    public String editTask(@PathVariable Long id, Model model) {
        Task task = tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("task", task);
        return "edit";
    }

    @PostMapping("/{id}/edit")
    public String updateTask(@PathVariable Long id, @ModelAttribute Task updatedTask) {
        updatedTask.setId(id);
        tasks.replaceAll(t -> t.getId().equals(id) ? updatedTask : t);
        return "redirect:/";
    }

    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
        return "redirect:/";
    }
}
