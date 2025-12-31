package com.example.myapp.Repository;

import com.example.myapp.model.Anu;

import org.springframework.data.jpa.repository. JpaRepository;
public interface UserRepository extends JpaRepository<Anu, Long> {
}