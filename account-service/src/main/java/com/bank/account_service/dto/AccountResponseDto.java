package com.bank.account_service.dto;

import java.time.LocalDateTime;
import com.bank.account_service.entity.Address;
import com.bank.account_service.entity.Account.AccountStatus;
import com.bank.account_service.entity.Account.AccountType;

public class AccountResponseDto {

	private Long accountNumber;
    private String accountTitle;
    private AccountType accountType;
    private AccountStatus status;
    private Address address;
    private LocalDateTime createdDate;
    private String createdBy;
    private LocalDateTime modifiedDate;
    private String modifiedBy;
    private String email;
            
    public AccountResponseDto() { }
	public AccountResponseDto(Long accountNumber,String accountTitle, AccountType accountType,
			AccountStatus status, Address address, LocalDateTime createdDate, String createdBy,
			LocalDateTime modifiedDate, String modifiedBy,String email) {
		super();
		this.accountNumber = accountNumber;
		this.accountTitle = accountTitle;
		this.accountType = accountType;
		this.status = status;
		this.address = address;
		this.createdDate = createdDate;
		this.createdBy = createdBy;
		this.modifiedDate = modifiedDate;
		this.modifiedBy = modifiedBy;
		this.email=email;
	}
	public Long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getAccountTitle() {
		return accountTitle;
	}
	public void setAccountTitle(String accountTitle) {
		this.accountTitle = accountTitle;
	}
	public AccountType getAccountType() {
		return accountType;
	}
	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}
	public AccountStatus getStatus() {
		return status;
	}
	public void setStatus(AccountStatus status) {
		this.status = status;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

    
}
