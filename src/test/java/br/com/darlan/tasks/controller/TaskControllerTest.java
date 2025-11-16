package br.com.darlan.tasks.controller;

import br.com.darlan.tasks.controller.converter.TaskDtoConverter;
import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class TaskControllerTest {

    public static final String TASK_URI = "/task";

    @InjectMocks
    private TaskController controller;

    @Mock
    private TaskService service;

    @Mock
    private TaskDtoConverter converter;

    @Test
    public void controller_mustReturnOk_whenSaveSuccessfully() {
        // Arranged
        when(service.insert(any())).thenReturn(Mono.just(new Task()));
        when(converter.convert(any(Task.class))).thenReturn(new TaskDto());

        // Action
        WebTestClient client = WebTestClient.bindToController(controller).build();

        // Assert
        client.post()
                .uri(TASK_URI)
                .bodyValue(new TaskDto())
                .exchange()
                .expectStatus().isCreated()
                .expectBody(TaskDto.class);
    }

    @Test
    public void controller_mustReturnOk_whenFindByIdSuccessfully() {
        // Arranged
        when(service.findById(any())).thenReturn(Mono.just(new Task()));
        when(converter.convert(any(Task.class))).thenReturn(new TaskDto());

        WebTestClient client = WebTestClient.bindToController(controller).build();

        String id = "68ebc9e94039787228c2c1ab";

        client.get()
                .uri(String.format(TASK_URI + "/%s", id))
                .exchange()
                .expectStatus().isOk()
                .expectBody(TaskDto.class);
    }

    @Test
    public void controller_mustReturnNoContent_whenDeleteSuccessfully() {

        when(service.deleteById(any())).thenReturn(Mono.empty());
        when(converter.convert(any(Task.class))).thenReturn(new TaskDto());

        WebTestClient client = WebTestClient.bindToController(controller).build();

        String id = "68ebc9e94039787228c2c1ab";

        client.delete()
                .uri(String.format(TASK_URI + "/%s", id))
                .exchange()
                .expectStatus().isNoContent()
                .expectBody(TaskDto.class);
    }

    @Test
    public void controller_mustReturnOk_whenGetTasksSuccessfully() {

        List<Task> tasks = List.of(new Task());
        Page<Task> taskPage = new PageImpl<>(tasks);

        when(service.findPaginated(any(), any(), any())).thenReturn(taskPage);

        WebTestClient client = WebTestClient.bindToController(controller).build();

        client.get()
                .uri(uriBuilder -> uriBuilder
                        .path(TASK_URI)
                        .queryParam("pageNumber", 0)
                        .queryParam("pageSize", 0)
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody(TaskDto.class);
    }

}