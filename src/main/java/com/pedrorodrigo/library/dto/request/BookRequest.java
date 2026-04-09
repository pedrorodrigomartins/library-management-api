package com.pedrorodrigo.library.dto.request;

import com.pedrorodrigo.library.entity.enums.Category;

public record BookRequest(
        String title,
        String author,
        String isbn,
        Category category,
        int pages,
        int totalQuantity
) {}
