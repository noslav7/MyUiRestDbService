package ru.itlearn.MyUiRestDbService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Представляет учебную группу из таблицы {@code STUDY_GROUPS}. Используется в списке групп и веб-форме.
 *
 * <p>Lombok создаёт конструктор без аргументов для JPA и пустой формы. Методы чтения и изменения
 * описаны у полей. Сгенерированные {@code equals} и {@code hashCode} учитывают все поля,
 * {@code canEqual} участвует в проверке допустимого типа при сравнении,
 * а {@code toString} выводит значения полей.
 */
@Data
@Entity
@Table(name = "STUDY_GROUPS")
public class StudyGroup {

    /**
     * Первичный ключ учебной группы. База присваивает его при создании записи.
     * -- GETTER --
     * Возвращает идентификатор учебной группы или {@code null}, если запись ещё не создана.
     * @return идентификатор учебной группы
     * -- SETTER --
     * Задаёт идентификатор, по которому форма редактирования связывает данные с записью.
     * @param id идентификатор записи учебной группы
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Обязательное название учебной группы длиной до 50 символов.
     * -- GETTER --
     * Возвращает название учебной группы.
     * @return название учебной группы
     * -- SETTER --
     * Задаёт название учебной группы, которое контроллер проверяет при сохранении.
     * @param name название учебной группы
     */
    @Column(nullable = false, length = 50)
    private String name;

    /**
     * Необязательное название факультета учебной группы длиной до 100 символов.
     * -- GETTER --
     * Возвращает название факультета учебной группы.
     * @return название факультета или {@code null}, если значение отсутствует в записи
     * -- SETTER --
     * Задаёт название факультета учебной группы.
     * @param faculty название факультета или {@code null} для отсутствующего значения
     */
    @Column(length = 100)
    private String faculty;
}
