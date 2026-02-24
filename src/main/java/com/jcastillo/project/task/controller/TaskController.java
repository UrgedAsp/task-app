package com.jcastillo.project.task.controller;

import com.jcastillo.project.task.excepciones.TaskException;
import com.jcastillo.project.task.excepciones.TaskValidationException;
import com.jcastillo.project.task.model.Task;
import com.jcastillo.project.task.model.TaskRepository;

import java.util.List;

public class TaskController {
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void addkTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        Task task = new Task(id, title, description, completed);
        this.taskRepository.save(task);
        System.out.println("La tarea se agrego con éxito");
    }

    public void removeTask(String id) throws TaskValidationException, TaskException {
        if(id == null || id.trim().isEmpty()){
            throw new TaskValidationException("El id no puede estar vacío");
        }
        this.taskRepository.remove(id);
    }

    public void showTasks() throws TaskValidationException, TaskException {
        List<Task> tasks = this.taskRepository.findAll();
        if(tasks.isEmpty()) throw new TaskValidationException("La lista no puede estar vacía");
        for (Task task: tasks){
            System.out.println(task);
        }
    }

    public void updateTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        Task task = new Task(id, title, description, completed);
        this.taskRepository.updateTask(task);
        System.out.println("La tarea se actualizo con éxito");
    }

    public void completeTask(String id) throws TaskException, TaskValidationException{
        if(id == null || id.trim().isEmpty()){
            throw new TaskValidationException("El id no puede estar vacío");
        }
        Task task = taskRepository.findById(id);
        this.taskRepository.completeTask(task);
        System.out.println("La tarea se completo con éxito");
    }

    private void validateTaskData(String id, String title, String description, Boolean completed) throws TaskValidationException{
        if(id == null || id.trim().isEmpty()){
            throw new TaskValidationException("El id no puede estar vacío");
        }
        if(title == null || title.trim().isEmpty()){
            throw new TaskValidationException("El titulo no puede estar vacío");
        }
        if(description == null || description.trim().isEmpty()){
            throw new TaskValidationException("La descripción no puede estar vacío");
        }
        if(completed == null){
            throw new TaskValidationException("El estado no puede estar vacío");
        }
    }
}
