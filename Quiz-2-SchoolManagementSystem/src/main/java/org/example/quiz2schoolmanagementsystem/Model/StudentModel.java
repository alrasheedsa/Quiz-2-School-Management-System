package org.example.quiz2schoolmanagementsystem.Model;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentModel {

@NotEmpty(message = "ID must be not empty")
private String id;

@NotEmpty(message = "Name must be nit empty")
private String name;

@NotNull(message = "Age must be not null")
private int age;

@NotEmpty(message = "Major must be not empty")
private String major;


}
