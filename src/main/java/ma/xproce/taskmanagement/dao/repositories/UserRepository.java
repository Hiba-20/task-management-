package ma.xproce.taskmanagement.dao.repositories;

import ma.xproce.taskmanagement.dao.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
