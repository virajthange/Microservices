package com.viraj.rating.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "raring_table")
@Getter
@Setter
@ToString
public class Rating {
    @Id
    private String id;
    @Column(nullable = false)
    private Integer rating;
    @Column(nullable = false)
    private String feedback;
}