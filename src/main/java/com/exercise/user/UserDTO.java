package com.exercise.user;

import jakarta.validation.constraints.*;

public class UserDTO {

    @NotNull
    private Long id;

    @NotBlank
    private String name;

    @Email
    private String email;

    @Min(18)
    private int age;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
