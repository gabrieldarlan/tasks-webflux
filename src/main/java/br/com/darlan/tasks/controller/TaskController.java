package br.com.darlan.tasks.controller;

import br.com.darlan.tasks.controller.converter.TaskDtoConverter;
import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.service.TaskService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService service;

    private final TaskDtoConverter converter;

    public TaskController(TaskService service, TaskDtoConverter converter) {
        this.service = service;
        this.converter = converter;
    }

    @GetMapping
    public Mono<List<TaskDto>> getTasks() {
        return service.list().map(converter::convertList);
    }

    @PostMapping
    public Mono<TaskDto> createTask(@RequestBody TaskDto dto) {
        Task task = this.converter.convert(dto);
        return service.insert(task).map(converter::convert);

    }
}
