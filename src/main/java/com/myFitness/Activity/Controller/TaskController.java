package com.myFitness.Activity.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myFitness.Activity.Model.Task;
import com.myFitness.Activity.Service.TaskService;



@Controller
public class TaskController {
    @Autowired
	TaskService service;
    
    @GetMapping("/")
    public String getTask(Model model) {
    	List<Task> tasks= service.getAllTasks();
    	model.addAttribute("tasks", tasks);
    	return "tasks";
    }
    @PostMapping()
    public String createTask(@RequestParam String title) {
    	service.createTask(title);
    	return "redirect:/";
    }
   

}
