package com.studex.model;
import jakarta.persistence.*;
@Entity public class Flashcard{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long courseId; public String topic; @Column(length=1000) public String question; @Column(length=1000) public String answer; }
