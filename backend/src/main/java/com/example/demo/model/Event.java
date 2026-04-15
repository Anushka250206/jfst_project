
package com.example.demo.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Event {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String title;
 private String description;
 private String category;
 private String status;
 private LocalDateTime date;
 private int seats;
}
