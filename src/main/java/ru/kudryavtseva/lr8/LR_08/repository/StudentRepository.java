package ru.kudryavtseva.lr8.LR_08.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kudryavtseva.lr8.LR_08.entity.Student;

@Repository
public interface StudentRepository extends  JpaRepository<Student, Long> {
}
