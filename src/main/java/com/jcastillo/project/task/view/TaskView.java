package com.jcastillo.project.task.view;

import com.jcastillo.project.task.controller.TaskController;
import com.jcastillo.project.task.excepciones.TaskException;
import com.jcastillo.project.task.excepciones.TaskValidationException;
import com.jcastillo.project.task.model.Task;

import java.util.Scanner;

public class TaskView {

    private final TaskController taskController;
    private final Scanner scanner;

    public TaskView(TaskController taskController) {
        this.taskController = taskController;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n Gestión de Tareas");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Eliminar Tarea");
            System.out.println("3. Actualizar Tarea");
            System.out.println("4. Marcar Tarea Completada");
            System.out.println("5. Mostrar Tareas");
            System.out.println("6. Salir");

            String option = scanner.nextLine();
            switch (option) {
                case "1":
                    addTaskView();
                    break;
                case "2":
                    removeTaskView();
                    break;
                case "3":
                    updateTaskView();
                    break;
                case "4":
                    completeTaskView();
                case "5":
                    showTaskView();
                    break;
                case "6":
                    System.out.println("Saliendo del sistema");
                    return;
                default:
                    System.out.println("Opción invalida, intente nuevamente");
            }
        }
    }

    public void addTaskView() {
        try {
            Task task = getTaskInput();
            taskController.addkTask(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
            System.out.println("Tarea agregada correctamente");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.fillInStackTrace();
        }
    }

    public void removeTaskView() {
        try {
            System.out.println("Ingrese el ID a eliminar");
            String id = scanner.nextLine();
            this.taskController.removeTask(id);
            System.out.println("Tarea eliminada correctamente");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.fillInStackTrace();
        }
    }

    public void showTaskView() {
        try {
            System.out.println("\n La lista de Tareas:");
            this.taskController.showTasks();
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.fillInStackTrace();
        }
    }

    public void updateTaskView() {
        try {
            Task task = getTaskInput();
            taskController.updateTask(task.getId(), task.getTitle(), task.getDescription(), task.getCompleted());
            System.out.println("Tarea actualizada correctamente");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado, contacte con el soporte");
            e.fillInStackTrace();
        }
    }

    public void completeTaskView(){
        try{
            System.out.println("Ingrese el ID de la tarea a completar");
            String id = scanner.nextLine();
            taskController.completeTask(id);
        }catch (TaskException | TaskValidationException e){
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e){
            System.out.println("Error inesperado, contacte con el soporte");
            e.fillInStackTrace();
        }
    }

    private Task getTaskInput() {
        String id = notEmptyInput("Ingresar ID", "El ID no puede estar vacío");
        String title = notEmptyInput("Ingresa el titulo", "El titulo no puede estar vacío");
        String description = notEmptyInput("Ingresa la descripción", "La descripción no puede estar vacía");
        boolean completed = Boolean.parseBoolean(notEmptyInput("¿Está completada? true/false", "El estado no puede estar vacío"));
        return new Task(id, title, description, completed);
    }

    private String notEmptyInput(String message, String errorMessage) {
        System.out.println(message);
        String field;
        do {
            field = scanner.nextLine();
            if (field.isEmpty()) {
                System.out.println(errorMessage);
            }
        } while (field.isEmpty());
        return field;
    }
}
