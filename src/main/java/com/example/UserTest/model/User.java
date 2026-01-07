package com.example.UserTest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name is necessary it's can't be blank")
    @Size(min = 2, message = "in Name must be include minimum two character")
    private String name;

    @NotBlank(message = "Email can't be blank")
    @Email(message = "Valid format email is must be necessary")
    @Column(unique = true)
    private String email;

    @NotNull(message = "Age must be include")
    @Min(value = 18, message = "Age Must be greater than 18 or 18")
    private Integer age;
}
