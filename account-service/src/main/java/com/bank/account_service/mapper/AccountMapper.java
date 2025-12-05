package com.bank.account_service.mapper;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;

import com.bank.account_service.dto.AccountRequestDto;
import com.bank.account_service.dto.AccountResponseDto;
import com.bank.account_service.entity.Account;
import com.bank.account_service.entity.Address;
import com.bank.account_service.util.ObjectUtil;

public class AccountMapper {	
	
	public static Account requestToEntity(AccountRequestDto accountRequestDto) {
		    
		 Account account= new Account();
		 Address address=new Address();
		 if(!ObjectUtil.isNullOrEmpty(accountRequestDto))
		 {
			 account.setAccountNumber(accountRequestDto.getAccountNumber());
			 account.setEmail(accountRequestDto.getEmail());  
			 account.setAccountTitle(accountRequestDto.getAccountTitle());
			 account.setAccountType(accountRequestDto.getAccountType());
			 account.setStatus(accountRequestDto.getStatus());
			 
			 if(!ObjectUtil.isNullOrEmpty(accountRequestDto.getAddress()))
			 {			 
				 address.setCity(accountRequestDto.getAddress().getCity());
				 address.setState(accountRequestDto.getAddress().getState());
				 address.setStreet(accountRequestDto.getAddress().getStreet());
				 address.setZipCode(accountRequestDto.getAddress().getZipCode());				 
				 account.setAddress(address);	
			 }
		 }
		 
	     return account;	     
	}
	
	public static AccountResponseDto entitytoResponse(Account account) {
	    
		 AccountResponseDto accountResponseDto=new AccountResponseDto();
		 Address address=new Address();
		 if(!ObjectUtil.isNullOrEmpty(account))
		 {
			 accountResponseDto.setAccountNumber(account.getAccountNumber());
			 accountResponseDto.setEmail(account.getEmail());  
			 accountResponseDto.setAccountTitle(account.getAccountTitle());
			 accountResponseDto.setAccountType(account.getAccountType());
			 accountResponseDto.setStatus(account.getStatus());
			 accountResponseDto.setCreatedBy(account.getCreatedBy());
			 accountResponseDto.setCreatedDate(account.getCreatedDate());
			 accountResponseDto.setModifiedBy(account.getModifiedBy());
			 accountResponseDto.setModifiedDate(account.getModifiedDate());
			 
			 if(!ObjectUtil.isNullOrEmpty(account.getAddress()))
			 {			 
				 address.setCity(account.getAddress().getCity());
				 address.setState(account.getAddress().getState());
				 address.setStreet(account.getAddress().getStreet());
				 address.setZipCode(account.getAddress().getZipCode());				 
				 accountResponseDto.setAddress(address);	
			 }
		 }
		 
	     return accountResponseDto;	     
	}
	
	public static Optional<AccountResponseDto> optionalEntitytoResponse(Optional<Account> account) {
	    
		 AccountResponseDto accountResponseDto=new AccountResponseDto();
		 Address address=new Address();		 
		
		 if(account.isPresent())
		 {
			 accountResponseDto.setAccountNumber(account.get().getAccountNumber());
			 accountResponseDto.setEmail(account.get().getEmail());  
			 accountResponseDto.setAccountTitle(account.get().getAccountTitle());
			 accountResponseDto.setAccountType(account.get().getAccountType());
			 accountResponseDto.setStatus(account.get().getStatus());			 
			 accountResponseDto.setCreatedBy(account.get().getCreatedBy());
			 accountResponseDto.setCreatedDate(account.get().getCreatedDate());
			 accountResponseDto.setModifiedBy(account.get().getModifiedBy());
			 accountResponseDto.setModifiedDate(account.get().getModifiedDate());
			 
			 
			 if(!ObjectUtil.isNullOrEmpty(account.get().getAddress()))
			 {			 
				 address.setCity(account.get().getAddress().getCity());
				 address.setState(account.get().getAddress().getState());
				 address.setStreet(account.get().getAddress().getStreet());
				 address.setZipCode(account.get().getAddress().getZipCode());				 
				 accountResponseDto.setAddress(address);	
			 }
		 }
		 
		 Optional<AccountResponseDto> optionalAccountResponseDto = Optional.of(
				 accountResponseDto        
		 );
		 
	     return optionalAccountResponseDto;	     
	}
	
	
	public static List<AccountResponseDto> entityListtoResponseList(List<Account> accountList) {
	    
		List<AccountResponseDto> accountResponseDtoList = accountList.stream()
		        .map(account -> new AccountResponseDto(
		                account.getAccountNumber(),
		                account.getAccountTitle(),
		                account.getAccountType(),
		                account.getStatus(),
		                account.getAddress(),
		                account.getCreatedDate(),
		                account.getCreatedBy(),
		                account.getModifiedDate(),
		                account.getModifiedBy(),
		                account.getEmail())
		        )
		        .collect(Collectors.toList()); 
		return accountResponseDtoList;
		
	}
	
    public static Page<AccountResponseDto> entityPageListtoResponseList(Page<Account> pageableAccount) {
	    
    	Page<AccountResponseDto> pageAccountResponseDto = pageableAccount.map(account -> new AccountResponseDto(
    			account.getAccountNumber(),
                account.getAccountTitle(),
                account.getAccountType(),
                account.getStatus(),
                account.getAddress(),
                account.getCreatedDate(),
                account.getCreatedBy(),
                account.getModifiedDate(),
                account.getModifiedBy(),
                account.getEmail())
    	); 
    	
		return pageAccountResponseDto;		
	}
	
}