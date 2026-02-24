package com.jcastillo.project.task;

import com.jcastillo.project.task.controller.TaskController;
import com.jcastillo.project.task.model.TaskRepository;
import com.jcastillo.project.task.view.TaskView;

public class Main {
    public static void main(String[] args) {
        TaskRepository repository = new TaskRepository();
        TaskController controller = new TaskController(repository);
        TaskView view = new TaskView(controller);

        view.showMenu();
    }
}
