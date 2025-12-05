package com.bank.account_service.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bank.account_service.client.NotificationClientService;
import com.bank.account_service.dto.AccountRequestDto;
import com.bank.account_service.dto.AccountResponseDto;
import com.bank.account_service.dto.NotificationRequestDto;
import com.bank.account_service.entity.Account;
import com.bank.account_service.mapper.AccountMapper;
import com.bank.account_service.repository.AccountRepository;
import com.bank.account_service.service.AccountService;
import com.bank.account_service.util.MessageConstants;

import ch.qos.logback.core.util.StringUtil;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {
	
    @Autowired
    AccountRepository accountRepository;
    
    @Autowired
    NotificationClientService notificationServiceClient;
    
    Account account;
    Optional<Account> optionalAccount;  
    AccountResponseDto accountResponseDto;
    Optional<AccountResponseDto> optionalAccountResponseDto;
    NotificationRequestDto notificationServiceDto;
    
    @Transactional
    @Override
    public AccountResponseDto createAccount(AccountRequestDto accountRequestDto) {  
    	
    	try {
		    	account = AccountMapper.requestToEntity(accountRequestDto) ;  // converting request dto to entity.  	
		    	account = accountRepository.save(account);    	 // Save entity into database;
		    	accountResponseDto = AccountMapper.entitytoResponse(account);    // Converting entity to response dto; 	
		    	
		    	// Notification sent to Notification Service on created account
		    	// We have multiple option to communicate to another service 
		    	// (Https call or Message Broker)
		    	if(!StringUtil.isNullOrEmpty(accountResponseDto.getEmail()))
		    	{
		    	  notificationServiceDto=new NotificationRequestDto(accountResponseDto.getEmail(), MessageConstants.CREATED_ACCOUNT);
		    	  notificationServiceClient.sendNotification(notificationServiceDto);
		    	}   	    	
    	} 
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	return accountResponseDto;
    }

    @Override
    public Optional<AccountResponseDto> getAccountById(Long accountNumber) {    	
    	optionalAccount = accountRepository.findById(accountNumber);    	 // Save entity into database;
    	optionalAccountResponseDto = AccountMapper.optionalEntitytoResponse(optionalAccount);    // Converting entity to response dto; 	
    	return optionalAccountResponseDto;    	
    }

    @Override
    public List<AccountResponseDto> getAllAccounts() {    	
    	List<Account> accountList=accountRepository.findAll();  // Find list of accounts    	
    	return AccountMapper.entityListtoResponseList(accountList);  // Map list of entity account to account response dto;
    }

    @Override
    @Transactional
    public AccountResponseDto updateAccount(AccountRequestDto accountRequestDto) {
    	account = AccountMapper.requestToEntity(accountRequestDto) ;  // converting request dto to entity.  	
    	account = accountRepository.save(account);    	 // Save entity into database;
    	accountResponseDto = AccountMapper.entitytoResponse(account);    // Converting entity to response dto; 	
    	return accountResponseDto;       
    }

    @Override
    @Transactional
    public void deleteAccount(Long accountNumber) {
    	accountRepository.deleteById(accountNumber);
    }
    
    @Override
    public Page<AccountResponseDto> getAccountByPageable(Pageable pageable) {    	
    	Page<Account> pageableAccount=accountRepository.findAll(pageable); // Find pageable accounts     	
    	return AccountMapper.entityPageListtoResponseList(pageableAccount);  // Map list of entity account to account response dto;    	
    }
}

