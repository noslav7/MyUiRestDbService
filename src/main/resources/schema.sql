-- Записи студентов, которые отображаются в списке и открываются в форме студента.
CREATE TABLE IF NOT EXISTS STUDENTS (
    -- Идентификатор студента, который присваивает база при вставке записи.
    id INT NOT NULL AUTO_INCREMENT,
    -- Имя студента.
    name VARCHAR(15),
    -- Фамилия студента.
    surname VARCHAR(25),
    -- Название факультета студента.
    faculty VARCHAR(20),
    -- Возраст студента в полных годах.
    age INT,
    PRIMARY KEY (id)
);

-- Учебные группы, которые отображаются в отдельном списке и открываются в форме группы.
CREATE TABLE IF NOT EXISTS STUDY_GROUPS (
    -- Идентификатор группы, который присваивает база при вставке записи.
    id INT NOT NULL AUTO_INCREMENT,
    -- Обязательное название учебной группы.
    name VARCHAR(50) NOT NULL,
    -- Необязательное название факультета учебной группы.
    faculty VARCHAR(100),
    PRIMARY KEY (id)
);
