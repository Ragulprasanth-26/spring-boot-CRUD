package dev.example.HelloWorld.Repositary;

import dev.example.HelloWorld.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repository extends JpaRepository<UserEntity,Long> {
}
