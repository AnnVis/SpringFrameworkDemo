package unitask.spring.demo.Model;

import jakarta.validation.constraints.NotBlank;

public class Student {

    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    public Student() {}

    public Student(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}