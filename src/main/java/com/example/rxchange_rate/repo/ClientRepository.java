package com.example.rxchange_rate.repo;

import com.example.rxchange_rate.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Client findByLogin(String login);
}
