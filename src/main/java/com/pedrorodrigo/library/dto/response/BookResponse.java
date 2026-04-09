package com.pedrorodrigo.library.dto.response;

import com.pedrorodrigo.library.entity.enums.Category;

import java.util.UUID;

public record BookResponse(
        UUID id,
        String title,
        String author,
        String isbn,
        Category category,
        int pages,
        int totalQuantity,
        int availableQuantity
) {}
