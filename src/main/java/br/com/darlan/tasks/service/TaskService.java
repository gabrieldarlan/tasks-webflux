package br.com.darlan.tasks.service;

import br.com.darlan.tasks.model.Task;
import br.com.darlan.tasks.repository.TaskCustomRepository;
import br.com.darlan.tasks.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class TaskService {


    private final TaskRepository repository;
    private final TaskCustomRepository taskCustomRepository;

    public TaskService(TaskRepository repository, TaskCustomRepository taskCustomRepository) {
        this.repository = repository;
        this.taskCustomRepository = taskCustomRepository;
    }

    public Mono<Task> insert(Task task) {
        return Mono.just(task)
                .map(Task::insert)
                .flatMap(this::save);
    }

    public Page<Task> findPaginated(Task task, Integer pageNumber, Integer pageSize) {
        return taskCustomRepository.findPaginated(task, pageNumber, pageSize);
    }

    private Mono<Task> save(Task task) {
        return Mono.just(task)
                .map(repository::save);
    }

    public Mono<Task> findById(String id) {

        return Mono.just(repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID not found")));
    }

    public Mono<Void> deleteById(String id) {
        return Mono.fromRunnable(() -> repository.deleteById(id)); // é utilizado quando uma outra rotina retorna void
    }
}
