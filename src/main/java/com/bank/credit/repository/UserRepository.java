package com.bank.credit.repository;

import com.bank.credit.entity.Customer;
import com.bank.credit.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
