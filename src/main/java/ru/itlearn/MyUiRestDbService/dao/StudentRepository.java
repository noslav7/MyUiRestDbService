package ru.itlearn.MyUiRestDbService.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.itlearn.MyUiRestDbService.entity.Student;

/**
 * Предоставляет доступ к записям студентов по целочисленному идентификатору.
 * Spring Data JPA создаёт реализацию унаследованных операций поиска, сохранения и удаления.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
