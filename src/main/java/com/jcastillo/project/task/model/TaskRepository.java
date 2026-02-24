package com.jcastillo.project.task.model;

import com.jcastillo.project.task.excepciones.TaskException;
import com.jcastillo.project.task.persistance.TaskPersistance;

import java.util.List;

public class TaskRepository {
    List<Task> tasks;

    public TaskRepository() {
        this.tasks = TaskPersistance.loadTasks();
    }

    public void save(Task task) throws TaskException {
        if(task == null) throw new TaskException("La tarea no puede ser nula");
        tasks.add(task);
        TaskPersistance.saveTasks(tasks);
    }

    public Task findById(String id){
        for (Task task: tasks){
            if(task.getId().equals(id)){
                return task;
            }
        }
        return null;
    }

    public void remove(String id) throws TaskException {
        Task task = findById(id);
        if(task == null) throw new TaskException("La tarea no puede ser nula");
        tasks.remove(task);
        TaskPersistance.saveTasks(tasks);
    }

    public void remove(Task task) throws TaskException {
        if (task == null) throw new TaskException("La tarea no puede ser nula");
        if(!tasks.contains(task)) throw new TaskException("La tarea no existe en la lista de tareas");
        tasks.remove(task);
        TaskPersistance.saveTasks(tasks);
    }

    public List<Task> findAll() throws TaskException {
        if(tasks.isEmpty()) throw new TaskException("La lista de tareas esta vacía");
        return tasks;
    }

    public int findIndexById(String id){
        for (int i = 0; i < tasks.size(); i++) {
            if(tasks.get(i).getId().equals(id)){
                return i;
            }
        }
        return -1;
    }

    public void updateTask(Task task) throws TaskException {
        if(task == null) throw new TaskException("La tarea no puede ser nula");
        int index = findIndexById(task.getId());
        if(index == -1) throw new TaskException("El indice no es valido");
        tasks.set(index, task);
        TaskPersistance.saveTasks(tasks);
    }

    public void completeTask(Task task) throws TaskException {
        if(task == null) throw new TaskException("La tarea no puede ser nula");
        int index = findIndexById(task.getId());
        if(index == -1) throw new TaskException("El indice no es valido");
        if(task.getCompleted() == true) return;
        task.setCompleted(true);
        tasks.set(index, task);
        TaskPersistance.saveTasks(tasks);
    }

}
