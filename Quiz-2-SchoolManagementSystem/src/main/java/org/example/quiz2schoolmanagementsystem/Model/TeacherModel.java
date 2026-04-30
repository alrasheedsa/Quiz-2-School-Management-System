package org.example.quiz2schoolmanagementsystem.Model;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TeacherModel {

    @NotEmpty(message = "ID must be not empty")
    private String id;

    @NotEmpty(message = "Name must be not empty")
    private String name;

    @NotNull(message = "Salary must be not null")
    @PositiveOrZero(message = "Salary must be positive or zero number")
    private double salary;
}
