package com.bank.account_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bank.account_service.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository <Account,Long> {

}