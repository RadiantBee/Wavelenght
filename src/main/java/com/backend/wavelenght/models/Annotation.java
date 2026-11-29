package com.backend.wavelenght.models;

import java.util.Objects;
import java.util.UUID;

public class Annotation extends StorageItem {
    private static final long serialVersionUID = 1L;
    private String content;
    private String title;

    public Annotation(UUID owner, String content, String title) {
        this(UUID.randomUUID(), owner, content, title);
    }

    public Annotation(UUID id, UUID owner, String content, String title) {
        super(id, owner);
        setContent(content);
        setTitle(title);
    }

    public String getContent() { return content; }
    public void setContent(String content) {
        Objects.requireNonNull(content);
        if (content.length() > 1000) throw new IllegalArgumentException("Annotation exceeds 1000 characters");
        this.content = content;
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = Objects.requireNonNull(title); }

    protected void copyData(StorageItem source) {
        Annotation annotation = (Annotation) source;
        content = annotation.content;
        title = annotation.title;
    }
}
