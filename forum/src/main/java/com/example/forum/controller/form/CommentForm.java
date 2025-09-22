package com.example.forum.controller.form;


import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CommentForm{
    private int id;
    private int reportId;
    private String comment;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}
