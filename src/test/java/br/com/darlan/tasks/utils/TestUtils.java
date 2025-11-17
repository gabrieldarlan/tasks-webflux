package br.com.darlan.tasks.utils;

import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.model.TaskState;

public class TestUtils {

    public static Task buildValidTask() {
        return Task.builder()
                .withId("123")
                .withTitle("Teste")
                .withTaskState(TaskState.INSERT)
                .withDescription("Test description")
                .withPriority(1)
                .build();
    }

    public static TaskDto buildValidTaskDTO() {

        TaskDto dto = new TaskDto();
        dto.setId("123");
        dto.setTitle("Test title");
        dto.setPriority(1);
        dto.setState(TaskState.INSERT);
        return dto;
    }
}
