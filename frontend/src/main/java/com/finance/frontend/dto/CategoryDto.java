package com.finance.frontend.dto;

public class CategoryDto {
    private Long id;
    private String name;
    private OperationType type;

    public CategoryDto() {}

    public CategoryDto(Long id, String name, OperationType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public static CategoryDtoBuilder builder() {
        return new CategoryDtoBuilder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public OperationType getType() { return type; }
    public void setType(OperationType type) { this.type = type; }

    public static class CategoryDtoBuilder {
        private Long id;
        private String name;
        private OperationType type;

        public CategoryDtoBuilder id(Long id) { this.id = id; return this; }
        public CategoryDtoBuilder name(String name) { this.name = name; return this; }
        public CategoryDtoBuilder type(OperationType type) { this.type = type; return this; }
        public CategoryDto build() {
            return new CategoryDto(id, name, type);
        }
    }
}
