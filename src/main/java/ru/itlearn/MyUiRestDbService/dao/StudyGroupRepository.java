package ru.itlearn.MyUiRestDbService.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.itlearn.MyUiRestDbService.entity.StudyGroup;

/**
 * Предоставляет доступ к записям учебных групп по целочисленному идентификатору.
 * Spring Data JPA создаёт реализацию унаследованных операций поиска, сохранения и удаления.
 */
@Repository
public interface StudyGroupRepository extends JpaRepository<StudyGroup, Integer> {
}
