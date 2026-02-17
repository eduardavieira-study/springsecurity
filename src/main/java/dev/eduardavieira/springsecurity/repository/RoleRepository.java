package dev.eduardavieira.springsecurity.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import dev.eduardavieira.springsecurity.entities.Role;

public interface RoleRepository  extends JpaRepository<Role, Long> {
    
}
