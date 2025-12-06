package com.myFitness.Activity.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myFitness.Activity.Model.Task;
import com.myFitness.Activity.Repository.TaskRepository;

@Service
public class TaskService {
    @Autowired
	TaskRepository repository;
    
    
	public List<Task> getAllTasks() {
		
		return repository.findAll();
	}


	public void createTask(String title) {
		// TODO Auto-generated method stub
		Task task=new Task();
		task.setTitle(title);
		task.setCompleted(false);
		repository.save(task);
		
	}
   


}
