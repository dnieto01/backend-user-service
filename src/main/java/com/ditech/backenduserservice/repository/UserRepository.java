package com.ditech.backenduserservice.repository;

import com.ditech.backenduserservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de acceso a datos para la entidad User.
 * Extiende JpaRepository para proporcionar operaciones CRUD básicas
 * sin necesidad de implementar código adicional.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // JpaRepository ya provee métodos como:
    // save(), findAll(), findById(), deleteById(), etc.

}