package br.ufrn.imd.seleniumwebdriver;

import org.springframework.boot.SpringApplication;

public class TestSeleniumwebdriverApplication {

    public static void main(String[] args) {
        SpringApplication.from(SeleniumwebdriverApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
