package br.com.darlan.tasks.controller.converter;

import br.com.darlan.tasks.controller.dto.TaskDto;
import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.model.TaskState;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;

import static br.com.darlan.tasks.utils.TestUtils.buildValidTask;
import static br.com.darlan.tasks.utils.TestUtils.buildValidTaskDTO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class TaskDtoConverterTest {

    @InjectMocks
    private TaskDtoConverter converter;

    @Test
    void converter_mustReturnTaskDTO_whenInputTask() {

        Task task = buildValidTask();

        TaskDto dto = converter.convert(task);

        assertEquals(dto.getId(), task.getId());
        assertEquals(dto.getState(), task.getState());
        assertEquals(dto.getDescription(), task.getDescription());
        assertEquals(dto.getTitle(), task.getTitle());
        assertEquals(dto.getPriority(), task.getPriority());
    }

    @Test
    void converter_mustReturnTask_whenInputTaskDTO() {
        TaskDto dto = buildValidTaskDTO();
        Task task = converter.convert(dto);

        assertEquals(task.getId(), dto.getId());
        assertEquals(task.getState(), dto.getState());
        assertEquals(task.getTitle(), dto.getTitle());
        assertEquals(task.getDescription(), dto.getDescription());
        assertEquals(task.getPriority(), dto.getPriority());
    }

    @Test
    void converter_mustReturnTask_whenInputFilteredParameter() {
        String id = "1234";
        String title = "test";
        String description = "Test description";
        int priority = 1;
        TaskState state = TaskState.INSERT;

        Task task = converter.convert(id, title, description, priority, state);

        assertNotNull(task);

    }

}