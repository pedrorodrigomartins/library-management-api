package com.pedrorodrigo.library.repository;

import com.pedrorodrigo.library.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existByEmail(String email);

    boolean existByCpf(String cpf);

    List<User> findByEmail(String email);
}
