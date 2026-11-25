package com.example.classprojectjava;

import org.springframework.boot.SpringApplication;

public class TestClassProjectJavaApplication {

    public static void main(String[] args) {
        SpringApplication.from(ClassProjectJavaApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
