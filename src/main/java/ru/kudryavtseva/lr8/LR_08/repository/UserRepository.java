package ru.kudryavtseva.lr8.LR_08.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kudryavtseva.lr8.LR_08.entity.User;


public interface UserRepository extends JpaRepository<User, Long>{
    User findByEmail(String email);

}
