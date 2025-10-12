package br.com.darlan.tasks.controller.converter;

import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.model.TaskState;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class TaskDtoConverter {
    public List<TaskDto> convertList(List<Task> taskList) {
        return Optional.ofNullable(taskList)
                .map(array -> array.stream().map(this::convert).collect(Collectors.toList()))
                .orElse(new ArrayList<>());
    }

    public TaskDto convert(Task task) {
        return Optional.ofNullable(task)
                .map(source -> {
                    TaskDto dto = new TaskDto();
                    dto.setId(source.getId());
                    dto.setTitle(source.getTitle());
                    dto.setDescription(source.getDescription());
                    dto.setPriority(source.getPriority());
                    dto.setState(source.getState());
                    return dto;
                })
                .orElse(null);

    }

    public Task convert(TaskDto taskDto) {
        return Optional.ofNullable(taskDto)
                .map(source -> Task.builder()
                        .withId(source.getId())
                        .withTitle(source.getTitle())
                        .withTaskState(source.getState())
                        .withDescription(source.getDescription())
                        .withPriority(source.getPriority())
                        .build()).orElse(null);
    }

    public Task convert(String id, String title, String description, int priority, TaskState taskState) {
        return Task.builder()
                .withId(id)
                .withTitle(title)
                .withDescription(description)
                .withPriority(priority)
                .withTaskState(taskState)
                .build();
    }
}
