package ma.xproce.taskmanagement.dao.repositories;

import ma.xproce.taskmanagement.dao.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TaskRepository extends JpaRepository<Task, Long> {
}
