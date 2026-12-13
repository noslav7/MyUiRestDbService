package ru.itlearn.MyUiRestDbService.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import ru.itlearn.MyUiRestDbService.dao.StudyGroupRepository;
import ru.itlearn.MyUiRestDbService.entity.StudyGroup;

/**
 * Обрабатывает запросы раздела учебных групп по адресу {@code /groups}.
 * Формирует список, открывает формы, проверяет введённые данные и сохраняет изменения.
 */
@Controller
@RequestMapping("/groups")
public class StudyGroupController {

    /** Репозиторий, через который контроллер читает и изменяет записи учебных групп. */
    private final StudyGroupRepository studyGroupRepository;

    /**
     * Создаёт контроллер с репозиторием, который внедряет Spring.
     *
     * @param studyGroupRepository репозиторий учебных групп
     */
    public StudyGroupController(StudyGroupRepository studyGroupRepository) {
        this.studyGroupRepository = studyGroupRepository;
    }

    /**
     * Загружает все учебные группы для таблицы на странице списка.
     *
     * @return шаблон списка с коллекцией групп в атрибуте {@code studyGroups}
     */
    @GetMapping
    public ModelAndView getAllGroups() {
        return new ModelAndView("list-study-groups", "studyGroups", studyGroupRepository.findAll());
    }

    /**
     * Открывает пустую форму для создания учебной группы.
     *
     * @return шаблон формы с новой группой в атрибуте {@code studyGroup}
     */
    @GetMapping("/add")
    public ModelAndView addGroupForm() {
        return new ModelAndView("add-study-group-form", "studyGroup", new StudyGroup());
    }

    /**
     * Загружает учебную группу по идентификатору и подставляет её текущие данные в форму.
     *
     * @param groupId идентификатор учебной группы из пути запроса
     * @return шаблон формы с найденной группой в атрибуте {@code studyGroup}
     * @throws ResponseStatusException с кодом 404, если группа с таким идентификатором отсутствует
     */
    @GetMapping("/{groupId}/edit")
    public ModelAndView showUpdateForm(@PathVariable("groupId") Integer groupId) {
        return new ModelAndView("add-study-group-form", "studyGroup", findGroup(groupId));
    }

    /**
     * Проверяет обязательное название и допустимую длину названия и факультета.
     * Если данные корректны, создаёт группу при пустом идентификаторе или обновляет существующую.
     *
     * @param studyGroup идентификатор, название и факультет, полученные из формы
     * @param bindingResult ошибки заполнения формы, к которым добавляются ошибки проверки полей
     * @return перенаправление на {@code /groups} после сохранения или шаблон формы при ошибках
     * @throws ResponseStatusException с кодом 404, если обновляемая группа отсутствует
     */
    @PostMapping
    public String saveGroup(@ModelAttribute("studyGroup") StudyGroup studyGroup, BindingResult bindingResult) {
        if (studyGroup.getName() == null || studyGroup.getName().isBlank()) {
            bindingResult.rejectValue("name", "required", "Enter a group name.");
        } else if (studyGroup.getName().length() > 50) {
            bindingResult.rejectValue("name", "tooLong", "Use at most 50 characters.");
        }
        if (studyGroup.getFaculty() != null && studyGroup.getFaculty().length() > 100) {
            bindingResult.rejectValue("faculty", "tooLong", "Use at most 100 characters.");
        }
        if (bindingResult.hasErrors()) {
            return "add-study-group-form";
        }

        StudyGroup groupToSave = studyGroup.getId() == null ? new StudyGroup() : findGroup(studyGroup.getId());
        groupToSave.setName(studyGroup.getName());
        groupToSave.setFaculty(studyGroup.getFaculty());
        studyGroupRepository.save(groupToSave);
        return "redirect:/groups";
    }

    /**
     * Удаляет указанную учебную группу и возвращает пользователя к списку.
     *
     * @param groupId идентификатор удаляемой учебной группы из пути запроса
     * @return перенаправление на {@code /groups}
     */
    @PostMapping("/{groupId}/delete")
    public String deleteGroup(@PathVariable("groupId") Integer groupId) {
        studyGroupRepository.deleteById(groupId);
        return "redirect:/groups";
    }

    /**
     * Ищет запись группы для редактирования или сохранения изменений.
     *
     * @param groupId идентификатор искомой учебной группы
     * @return группа, загруженная из базы данных
     * @throws ResponseStatusException с кодом 404, если группа с таким идентификатором отсутствует
     */
    private StudyGroup findGroup(Integer groupId) {
        return studyGroupRepository.findById(groupId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
