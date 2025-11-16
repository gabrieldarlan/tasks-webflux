package br.com.darlan.tasks.controller;

import br.com.darlan.tasks.controller.converter.TaskDtoConverter;
import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.model.TaskState;
import br.com.darlan.tasks.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

import java.net.URI;

import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.http.HttpStatus.OK;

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
    @ResponseStatus(OK)
    public ResponseEntity<Page<TaskDto>> getTasks(@RequestParam(required = false) String id,
                                                  @RequestParam(required = false) String title,
                                                  @RequestParam(required = false) String description,
                                                  @RequestParam(required = false, defaultValue = "0") int priority,
                                                  @RequestParam(required = false) TaskState taskState,
                                                  @RequestParam(value = "pageNumber", defaultValue = "0") Integer pageNumber,
                                                  @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        Task task = converter.convert(id, title, description, priority, taskState);
        return ResponseEntity.ok(service.findPaginated(task, pageNumber, pageSize).map(converter::convert));
    }

    @PostMapping
    public Mono<ResponseEntity<TaskDto>> createTask(@RequestBody TaskDto dto, UriComponentsBuilder uriComponentsBuilder) {

        return service.insert(converter.convert(dto))
                .map(converter::convert)
                .map(response -> {
                    URI uri = uriComponentsBuilder.path("/task/{id}")
                            .buildAndExpand(response.getId())
                            .toUri();
                    return ResponseEntity.created(uri).body(response);
                });

    }

    @GetMapping("/{id}")
    @ResponseStatus(OK)
    public Mono<TaskDto> findById(@PathVariable("id") String id) {
        return service.findById(id).map(converter::convert);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public Mono<Void> delete(@PathVariable("id") String id) {
        return Mono.just(id)
                .flatMap(service::deleteById);
    }


}
