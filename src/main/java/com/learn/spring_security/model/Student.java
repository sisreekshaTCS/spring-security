package com.learn.spring_security.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name="Student")
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String username;
    private String password;
    private int age;

}
