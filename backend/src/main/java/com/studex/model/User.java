package com.studex.model;
import jakarta.persistence.*;
@Entity @Table(name="users") public class User{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; @Column(unique=true) public String email; public String password; public int xp=120; public int level=2; public int streak=5; }
