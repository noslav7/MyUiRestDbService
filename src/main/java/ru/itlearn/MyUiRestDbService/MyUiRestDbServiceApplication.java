package ru.itlearn.MyUiRestDbService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLException;

import org.h2.tools.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

/**
 * Запускает веб-приложение на Spring Boot и регистрирует TCP-сервер для доступа к базе H2
 * из внешнего клиента, например из IntelliJ IDEA или DBeaver.
 */
@SpringBootApplication
public class MyUiRestDbServiceApplication {

    /**
     * Запускает Spring, который создаёт контекст приложения и поднимает веб-сервер.
     *
     * @param args аргументы командной строки, в том числе параметры настройки Spring Boot
     */
    public static void main(String[] args) {
        SpringApplication.run(MyUiRestDbServiceApplication.class, args);
    }

    /**
     * Запускает TCP-сервер H2 и открывает доступ к базе в памяти по псевдониму {@code mem}.
     * Spring останавливает сервер при закрытии контекста приложения.
     *
     * @param port TCP-порт H2, по умолчанию 9092. Значение 0 позволяет выбрать свободный порт
     * @return запущенный TCP-сервер H2
     * @throws SQLException если сервер H2 не удалось запустить
     */
    @Bean(destroyMethod = "stop")
    Server h2TcpServer(@Value("${app.h2.tcp-port:9092}") int port) throws SQLException {
        return Server.createTcpServer("-tcpPort", Integer.toString(port), "-key", "mem", "mem:mem").start();
    }
}
