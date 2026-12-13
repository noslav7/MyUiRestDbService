package ru.itlearn.MyUiRestDbService.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.itlearn.MyUiRestDbService.dao.StudentRepository;
import ru.itlearn.MyUiRestDbService.entity.Student;

/**
 * Обрабатывает запросы к списку студентов, формам создания и редактирования и операции удаления.
 * Передаёт данные в шаблоны Thymeleaf и сохраняет изменения через репозиторий.
 */
@Controller
public class StudentController {

    /** Репозиторий, через который контроллер читает и изменяет записи студентов. */
    private final StudentRepository studentRepository;

    /**
     * Создаёт контроллер с репозиторием, который внедряет Spring.
     *
     * @param studentRepository репозиторий студентов
     */
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Загружает всех студентов для главной страницы и страницы списка.
     *
     * @return шаблон списка с коллекцией студентов в атрибуте {@code students}
     */
    @GetMapping({"/", "/list"})
    public ModelAndView getAllStudents() {
        return new ModelAndView("list-students", "students", studentRepository.findAll());
    }

    /**
     * Открывает пустую форму для создания студента.
     *
     * @return шаблон формы с новым студентом в атрибуте {@code student}
     */
    @GetMapping("/addStudentForm")
    public ModelAndView addStudentForm() {
        return new ModelAndView("add-student-form", "student", new Student());
    }

    /**
     * Сохраняет данные из формы и возвращает пользователя к списку студентов.
     * Пустой идентификатор соответствует новой записи.
     *
     * @param student студент с полями, полученными из формы
     * @return перенаправление на {@code /list}
     */
    @PostMapping("/saveStudent")
    public RedirectView saveStudent(@ModelAttribute("student") Student student) {
        studentRepository.save(student);
        return new RedirectView("/list", true);
    }

    /**
     * Загружает студента по идентификатору и подставляет его текущие данные в форму редактирования.
     *
     * @param studentId идентификатор студента из параметра запроса
     * @return шаблон формы с найденным студентом в атрибуте {@code student}
     * @throws ResponseStatusException с кодом 404, если студент с таким идентификатором отсутствует
     */
    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam("studentId") Integer studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return new ModelAndView("add-student-form", "student", student);
    }

    /**
     * Удаляет указанного студента и возвращает пользователя к списку.
     *
     * @param studentId идентификатор удаляемого студента из параметра запроса
     * @return перенаправление на {@code /list}
     */
    @GetMapping("/deleteStudent")
    public RedirectView deleteStudent(@RequestParam("studentId") Integer studentId) {
        studentRepository.deleteById(studentId);
        return new RedirectView("/list", true);
    }
}
