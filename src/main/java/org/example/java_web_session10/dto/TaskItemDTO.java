package org.example.java_web_session10.dto;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItemDTO {

    @NotBlank(message = "Tên công việc không được để trống")
    @Size(min = 5, message = "Tên phải ít nhất 5 ký tự")
    private String title;

    @NotNull(message = "Deadline không được để trống")
    @Future(message = "Deadline phải là ngày trong tương lai")
    @DateTimeFormat(pattern = "yy-MM-dd")
    private LocalDate deadline;

    @NotBlank(message = "Priority không được để trống")
    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Chỉ chọn một trong ba")
    private String priority;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}