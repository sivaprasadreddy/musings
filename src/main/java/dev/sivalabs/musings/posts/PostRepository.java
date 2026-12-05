package dev.sivalabs.musings.posts;

import java.util.List;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

interface PostRepository extends ListCrudRepository<PostEntity, Long> {
    @Query("""
            select p.id, p.title, p.content, u.name as author_name, p.created_at
            from posts p join users u on u.id = p.author_id
            order by p.created_at desc, p.id desc
            limit :limit offset :offset
            """)
    List<PostDto> findLatest(int limit, long offset);

    @Query("select count(*) from posts p join users u on u.id = p.author_id")
    long countLatest();
}
