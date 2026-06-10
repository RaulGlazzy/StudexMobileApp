package com.studex.model;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity public class TaskItem{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String title; @Column(length=1000) public String description; public LocalDate dueDate; public int xpReward; public String status="pending"; }
