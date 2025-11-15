package br.com.darlan.tasks.controller;

import br.com.darlan.tasks.controller.converter.TaskDtoConverter;
import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class TaskControllerTest {

    @InjectMocks
    private TaskController controller;

    @Mock
    private TaskService service;

    @Mock
    private TaskDtoConverter converter;

    @Test
    public void controller_mustReturnOk_whenSaveSuccessfully(){
        // Arranged
        when(service.insert(any())).thenReturn(Mono.just(new Task()));
        when(converter.convert(any(Task.class))).thenReturn(new TaskDto());

        // Action
        WebTestClient client = WebTestClient.bindToController(controller).build();

        // Assert
        client.post()
                .uri("/task")
                .bodyValue(new Task())
                .exchange()
                .expectStatus().isCreated()
                .expectBody(Task.class);
    }
}