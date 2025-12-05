package com.bank.account_service.controller;

import org.springframework.web.bind.annotation.RestController;

import com.bank.account_service.dto.AccountRequestDto;
import com.bank.account_service.dto.AccountResponseDto;
import com.bank.account_service.dto.ApiResponseDto;
import com.bank.account_service.dto.PageRequestDto;
import com.bank.account_service.service.AccountService;
import com.bank.account_service.util.MessageConstants;

import tools.jackson.databind.ObjectMapper;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
@SuppressWarnings({"rawtypes","pageable","unchecked"})
public class AccountController {
	
	private static final Logger logger = LogManager.getLogger(AccountController.class);
	
	@Autowired
	ObjectMapper objectMapper;
	
    @Autowired
    private AccountService accountService;
    
    Optional<AccountResponseDto> accountResponseDto;
    ApiResponseDto<Optional<AccountResponseDto>> apiResponse;
    
    String requestJson;
    
    	
	@PostMapping
    public ResponseEntity<ApiResponseDto> createAccount(@RequestBody AccountRequestDto accountRequestDto) {

		 // Log incoming request
		// Log request as JSON
        logger.info("Received request: {}", objectMapper.writeValueAsString(accountRequestDto));      
       	
        AccountResponseDto accountResponseDto = accountService.createAccount(accountRequestDto);
       
        ApiResponseDto<AccountResponseDto> response =
                ApiResponseDto.success(MessageConstants.CREATED_ACCOUNT, accountResponseDto);

        // Log response as JSON
        logger.info("Api Response : {}", objectMapper.writeValueAsString(response));
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<ApiResponseDto> getAccountById(@PathVariable Long accountNumber) {
        
    	 // Log incoming request
		// Log request as JSON
        logger.info("Received request: {}", objectMapper.writeValueAsString(accountNumber));
        
    	accountResponseDto = accountService.getAccountById(accountNumber);
        
        if (!accountResponseDto.isPresent() || accountResponseDto.get().getAccountNumber() == null) {      	
            apiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_NOT_FOUND, accountResponseDto);
            // Log response as JSON
            logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
        } 
        
        apiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_FOUND, accountResponseDto);
        
        // Log response as JSON
        logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
        
        return ResponseEntity.status(HttpStatus.FOUND).body(apiResponse);  

    }

    @GetMapping
    public ResponseEntity<ApiResponseDto<List<AccountResponseDto>>> getAllAccounts() {
        
   	    // Log incoming request
		// Log request as JSON
       logger.info("All accounts request are received");
    	List<AccountResponseDto> listOfAccounts = accountService.getAllAccounts();
        
        ApiResponseDto<List<AccountResponseDto>> apiResponse;
        if (!listOfAccounts.isEmpty()) {        	
        	apiResponse =
                    ApiResponseDto.success(MessageConstants.ACCOUNT_FOUND, listOfAccounts);
        	 // Log response as JSON
            logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
        	return ResponseEntity.ok(apiResponse);           
        }
        
        apiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_NOT_FOUND, listOfAccounts);
        // Log response as JSON
        logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);        
        
    }

    @PutMapping
    public ResponseEntity<ApiResponseDto> updateAccount(@RequestBody AccountRequestDto accountRequestDto) {
       
   	    // Log incoming request
		// Log request as JSON
        logger.info("Received request: {}", objectMapper.writeValueAsString(accountRequestDto));
        
        accountResponseDto = accountService.getAccountById(accountRequestDto.getAccountNumber());

        if (!accountResponseDto.isPresent() || accountResponseDto.get().getAccountNumber() == null) {   
        	apiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_NOT_FOUND, accountResponseDto);
        	
        	// Log response as JSON
            logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);           
        }
        
        AccountResponseDto updatedAccountResponseDto = accountService.updateAccount(accountRequestDto);
        
        ApiResponseDto<AccountResponseDto> apiUpdateResponse =
                ApiResponseDto.success(MessageConstants.UPDATED_ACCOUNT, updatedAccountResponseDto);

        // Log response as JSON
        logger.info("Api Response : {}", objectMapper.writeValueAsString(apiUpdateResponse));
        return ResponseEntity.status(HttpStatus.OK).body(apiUpdateResponse); 
    }

    @DeleteMapping("/{accountNumber}")
    public ResponseEntity<ApiResponseDto> deleteAccount(@PathVariable Long accountNumber) {
    	
    	// Log incoming request
    	// Log request as JSON
        logger.info("Received request: {}", objectMapper.writeValueAsString(accountNumber));
    	
	    accountResponseDto = accountService.getAccountById(accountNumber);
        
        if (!accountResponseDto.isPresent() || accountResponseDto.get().getAccountNumber() == null) {      	
            apiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_NOT_FOUND, accountResponseDto);
            
            // Log response as JSON
            logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
        }
        
        accountService.deleteAccount(accountResponseDto.get().getAccountNumber());
        
        apiResponse =ApiResponseDto.success(MessageConstants.DELETED_ACCOUNT, accountResponseDto);
        
        // Log response as JSON
        logger.info("Api Response : {}", objectMapper.writeValueAsString(apiResponse));
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }
    
    @GetMapping("/pageable")    
    public ResponseEntity<ApiResponseDto<Page<AccountResponseDto>>> getAllUsersByPageable(
    		@RequestBody PageRequestDto pageRequestDto
    		) {
        
    	 // Log incoming request
		// Log request as JSON
        logger.info("Received request: {}", objectMapper.writeValueAsString(pageRequestDto));
        
    	Sort sort = pageRequestDto.getDirection().equalsIgnoreCase("ASC")
                ? Sort.by(pageRequestDto.getSortBy()).ascending()
                : Sort.by(pageRequestDto.getSortBy()).descending();
    	
    	Pageable pageable = PageRequest.of(pageRequestDto.getPage(), pageRequestDto.getSize(), sort);
    	
        Page<AccountResponseDto> pageableAccountResponseDto = accountService.getAccountByPageable(pageable);
        
        ApiResponseDto<Page<AccountResponseDto>> pagableApiResponse;
        if (pageableAccountResponseDto ==null) {      	
        	pagableApiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_NOT_FOUND, pageableAccountResponseDto);
        	
        	// Log response as JSON
            logger.info("Api Response : {}", objectMapper.writeValueAsString(pagableApiResponse));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(pagableApiResponse);
        } 
                
        pagableApiResponse =ApiResponseDto.success(MessageConstants.ACCOUNT_FOUND, pageableAccountResponseDto);
        
        // Log response as JSON
        logger.info("Api Response : {}", objectMapper.writeValueAsString(pagableApiResponse));
        return ResponseEntity.status(HttpStatus.FOUND).body(pagableApiResponse);  
    }
}