package com.pedrorodrigo.library.entity;

import com.pedrorodrigo.library.entity.enums.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tb_books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Author is required")
    @Column(nullable = false)
    private String author;

    @NotBlank(message = "ISBN is required")
    @Column(unique = true, nullable = false)
    private String isbn;

    @NotNull(message = "Category is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Min(value = 1, message = "Pages must be greater than 0")
    @Column(nullable = false)
    private int pages;

    @Min(value = 1, message = "Total quantity must be at least 1")
    @Column(nullable = false)
    private int totalQuantity;

    @Min(value = 0, message = "Available quantity cannot be negative")
    @Column(nullable = false)
    private int availableQuantity;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id")
    private Loan loan;
}