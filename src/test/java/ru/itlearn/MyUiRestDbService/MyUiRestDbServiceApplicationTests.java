package ru.itlearn.MyUiRestDbService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import ru.itlearn.MyUiRestDbService.dao.StudyGroupRepository;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Проверяет запуск приложения и работу веб-форм учебных групп вместе с шаблонами и базой H2.
 * Для TCP-сервера H2 при запуске тестов выбирается свободный порт.
 */
@SpringBootTest(properties = "app.h2.tcp-port=0")
@AutoConfigureMockMvc
class MyUiRestDbServiceApplicationTests {

	/** Выполняет тестовые MVC-запросы и позволяет проверять статусы, HTML и перенаправления. */
	@Autowired
	private MockMvc mockMvc;

	/** Позволяет получить из базы идентификатор созданной группы для проверки изменения и удаления. */
	@Autowired
	private StudyGroupRepository studyGroupRepository;

	/** Проверяет, что Spring создаёт контекст приложения и его компоненты без ошибок. */
	@Test
	void contextLoads() {
	}

	/**
	 * Проверяет навигацию между списками, создание группы, заполнение формы редактирования,
	 * сохранение изменений и исчезновение группы из списка после удаления.
	 *
	 * @throws Exception если тестовый MVC-запрос завершился исключением
	 */
	@Test
	void createsEditsAndDeletesStudyGroupThroughWebForms() throws Exception {
		mockMvc.perform(get("/list"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("href=\"/groups\"")));
		mockMvc.perform(get("/groups"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("href=\"/list\"")))
				.andExpect(content().string(containsString("href=\"/groups/add\"")));
		mockMvc.perform(get("/groups/add"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("action=\"/groups\"")));

		mockMvc.perform(post("/groups").param("name", "ИРИТ-101").param("faculty", "Информатика"))
				.andExpect(redirectedUrl("/groups"));
		Integer groupId = studyGroupRepository.findAll().getFirst().getId();
		mockMvc.perform(get("/groups"))
				.andExpect(content().string(containsString("ИРИТ-101")))
				.andExpect(content().string(containsString("Информатика")))
				.andExpect(content().string(containsString("href=\"/groups/" + groupId + "/edit\"")))
				.andExpect(content().string(containsString("action=\"/groups/" + groupId + "/delete\"")));
		mockMvc.perform(get("/groups/{groupId}/edit", groupId))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("value=\"ИРИТ-101\"")))
				.andExpect(content().string(containsString("value=\"Информатика\"")));

		mockMvc.perform(post("/groups").param("id", groupId.toString()).param("name", "ИРИТ-102"))
				.andExpect(redirectedUrl("/groups"));
		mockMvc.perform(get("/groups"))
				.andExpect(content().string(containsString("ИРИТ-102")))
				.andExpect(content().string(not(containsString("ИРИТ-101"))));

		mockMvc.perform(post("/groups/{groupId}/delete", groupId))
				.andExpect(redirectedUrl("/groups"));
		mockMvc.perform(get("/groups"))
				.andExpect(content().string(not(containsString("ИРИТ-102"))));
		mockMvc.perform(get("/groups/{groupId}/edit", groupId))
				.andExpect(status().isNotFound());
	}

	/**
	 * Проверяет, что форма снова открывается и показывает ошибки при пустом названии группы
	 * и слишком длинном названии факультета.
	 *
	 * @throws Exception если тестовый MVC-запрос завершился исключением
	 */
	@Test
	void showsValidationErrorsInStudyGroupForm() throws Exception {
		mockMvc.perform(post("/groups").param("name", " ").param("faculty", "f".repeat(101)))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Enter a group name.")))
				.andExpect(content().string(containsString("Use at most 100 characters.")));
	}

}
