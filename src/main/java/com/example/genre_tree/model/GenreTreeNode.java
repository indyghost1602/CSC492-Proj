package com.example.genre_tree.model;

import java.util.List;

public record GenreTreeNode(
        Long id,
        String name,
        String description,
        Integer originYear,
        List<GenreTreeNode> children
) {

    public static GenreTreeNode from(Genre genre) {
        List<GenreTreeNode> childNodes =
                genre.getChildren()
                        .stream()
                        .map(GenreTreeNode::from)
                        .toList();

        return new GenreTreeNode(
                genre.getId(),
                genre.getName(),
                genre.getDescription(),
                genre.getOriginYear(),
                childNodes
        );
    }
}