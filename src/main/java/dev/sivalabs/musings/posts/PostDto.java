package dev.sivalabs.musings.posts;

import java.time.Instant;

record PostDto(Long id, String title, String content, String authorName, Instant createdAt) {}
