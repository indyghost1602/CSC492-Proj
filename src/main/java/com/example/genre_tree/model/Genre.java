package com.example.genre_tree.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Integer originYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonIgnore
    private Genre parent;

    @OneToMany(mappedBy = "parent")
    @OrderBy("name ASC")
    @JsonIgnore
    private List<Genre> children = new ArrayList<>();

    public Genre() {
    }

    public Genre(
            String name,
            String description,
            Integer originYear) {

        this.name = name;
        this.description = description;
        this.originYear = originYear;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getOriginYear() {
        return originYear;
    }

    public void setOriginYear(Integer originYear) {
        this.originYear = originYear;
    }

    public Genre getParent() {
        return parent;
    }

    public void setParent(Genre parent) {
        this.parent = parent;
    }

    public List<Genre> getChildren() {
        return children;
    }

    public void setChildren(List<Genre> children) {
        this.children = children;
    }
}