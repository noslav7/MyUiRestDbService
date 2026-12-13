package ru.itlearn.MyUiRestDbService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLException;

import org.h2.tools.Server;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MyUiRestDbServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyUiRestDbServiceApplication.class, args);
    }

    @Bean(destroyMethod = "stop")
    Server h2TcpServer() throws SQLException {
        return Server.createTcpServer("-tcpPort", "9092", "-key", "mem", "mem:mem").start();
    }
}
