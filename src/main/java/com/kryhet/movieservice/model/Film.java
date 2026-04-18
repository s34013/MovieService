package com.kryhet.movieservice.model;

public class Film {
    public String title;
    public Long id;
    public String category;

    public Film() {
    }

    public Film(String title, String category, Long id) {
        this.title = title;
        this.category = category;
        this.id = id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setCategory(String category) {
        this.category = category;
    }
}
