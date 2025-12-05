package com.bank.account_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.bank.account_service.dto.AccountRequestDto;
import com.bank.account_service.dto.AccountResponseDto;

@Service
public interface AccountService {
	
    public AccountResponseDto createAccount(AccountRequestDto accountRequestDto);

    public Optional<AccountResponseDto> getAccountById(Long accountNumber);

    public List<AccountResponseDto> getAllAccounts();
    
    public AccountResponseDto updateAccount(AccountRequestDto accountRequestDto);

    public void deleteAccount(Long accountNumber);
    
    public Page<AccountResponseDto> getAccountByPageable(Pageable pageable);
}

