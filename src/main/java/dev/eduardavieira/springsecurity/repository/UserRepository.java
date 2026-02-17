package dev.eduardavieira.springsecurity.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.eduardavieira.springsecurity.entities.User;

public interface UserRepository  extends JpaRepository<User, UUID> {
    
}
