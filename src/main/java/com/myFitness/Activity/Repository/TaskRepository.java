package com.myFitness.Activity.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myFitness.Activity.Model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}
