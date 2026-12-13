package ru.itlearn.MyUiRestDbService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Представляет студента из таблицы {@code STUDENTS}. Используется в списке студентов и веб-форме.
 *
 * <p>Lombok создаёт конструктор без аргументов для JPA и пустой формы, а также конструктор
 * с аргументами для заполнения всех полей. Методы чтения и изменения описаны у полей.
 * Сгенерированные {@code equals} и {@code hashCode} учитывают все поля, {@code canEqual}
 * участвует в проверке допустимого типа при сравнении, а {@code toString} выводит значения полей.
 */
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "STUDENTS")
public class Student {

    /**
     * Первичный ключ студента. База присваивает его при создании записи.
     * -- GETTER --
     * Возвращает идентификатор студента или {@code null}, если запись ещё не создана.
     * @return идентификатор студента
     * -- SETTER --
     * Задаёт идентификатор, по которому форма редактирования связывает данные с записью.
     * @param id идентификатор записи студента
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Имя студента, которое отображается в списке и редактируется в форме.
     * -- GETTER --
     * Возвращает имя студента.
     * @return имя студента
     * -- SETTER --
     * Задаёт имя студента.
     * @param name имя студента
     */
    @Column(name = "name")
    private String name;

    /**
     * Фамилия студента, которая отображается в списке и редактируется в форме.
     * -- GETTER --
     * Возвращает фамилию студента.
     * @return фамилия студента
     * -- SETTER --
     * Задаёт фамилию студента.
     * @param surname фамилия студента
     */
    @Column(name = "surname")
    private String surname;

    /**
     * Название факультета, на котором учится студент.
     * -- GETTER --
     * Возвращает название факультета студента.
     * @return название факультета
     * -- SETTER --
     * Задаёт название факультета студента.
     * @param faculty название факультета
     */
    @Column(name = "faculty")
    private String faculty;

    /**
     * Возраст студента в полных годах.
     * -- GETTER --
     * Возвращает возраст студента или {@code null}, если он не указан.
     * @return возраст в полных годах
     * -- SETTER --
     * Задаёт возраст студента.
     * @param age возраст в полных годах или {@code null} для пустого значения
     */
    @Column(name = "age")
    private Integer age;
}
