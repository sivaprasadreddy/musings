package dev.sivalabs.musings.posts;

import dev.sivalabs.musings.shared.BaseEntity;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.relational.core.mapping.Table;

@Table("posts")
class PostEntity extends BaseEntity {
    @Id
    private Long id;

    private String title;
    private String content;
    private Long authorId;

    @PersistenceCreator
    protected PostEntity() {}

    public PostEntity(String title, String content, Long authorId) {
        this.title = title;
        this.content = content;
        this.authorId = authorId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Long getAuthorId() {
        return authorId;
    }
}
