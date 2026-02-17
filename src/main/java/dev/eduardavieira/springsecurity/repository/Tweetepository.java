package dev.eduardavieira.springsecurity.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import dev.eduardavieira.springsecurity.entities.Tweet;

public interface Tweetepository  extends JpaRepository<Tweet, Long> {
    
}
