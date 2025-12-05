package com.bank.account_service.client;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.bank.account_service.dto.NotificationRequestDto;


@Component
public class NotificationClientService {


	 @Autowired
	 private WebClient notificationWebClient;

	 public void sendNotification(NotificationRequestDto notificationRequestDto) {

	       notificationWebClient.post()
	                .uri("/notifications/send")
	                .bodyValue(notificationRequestDto)
	                .retrieve()
	                .bodyToMono(String.class)
	                .doOnError(error -> System.out.println("Error sending notification: " + error.getMessage()))
	                .subscribe(response -> System.out.println("Notification-Service Response: " + response));
	 }
	
	
}
