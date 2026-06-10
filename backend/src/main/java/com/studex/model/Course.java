package com.studex.model;
import jakarta.persistence.*;
@Entity public class Course{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String title; @Column(length=1000) public String description; public String category; public int progress; public boolean enrolled; }
