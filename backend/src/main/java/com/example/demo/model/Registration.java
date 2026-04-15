
package com.example.demo.model;
import jakarta.persistence.*;

@Entity
public class Registration {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private Long userId;
 private Long eventId;
}
