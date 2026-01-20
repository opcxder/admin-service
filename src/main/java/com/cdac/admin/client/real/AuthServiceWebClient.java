package com.cdac.admin.client.real;

import java.time.Duration;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.cdac.admin.client.AuthServiceClient;
import com.cdac.admin.dto.PendingUserDto;
import com.cdac.admin.dto.RejectUserDto;

@Service
@Profile("prod")
public class AuthServiceWebClient implements AuthServiceClient {
    
	private final WebClient  webClient;
	
	public AuthServiceWebClient(WebClient.Builder builder ,
			 @Value("${auth.service.url}") String baseUrl
			) {
		       this.webClient =  builder.baseUrl(baseUrl).build();
        	}
	
	
	@Override
	public List<PendingUserDto> getPendingUser() {
		 return  webClient.get()
				 .uri("/api/users/pending")
				 .retrieve()
		          .bodyToFlux(PendingUserDto.class)
		          .collectList()
		          .block(Duration.ofSeconds(5));
				 
	}

	@Override
	public void approveUser(Long userId) {
	   webClient.post()
	   .uri("/api/users/{id}/approve", userId)
	   .retrieve()
	   .toBodilessEntity()
	   .block();
		
	}

	@Override
	public void rejectUser(Long userId, String message) {
		  webClient.post()
		   .uri("/api/users/{id}/reject", userId)
		   .bodyValue(new RejectUserDto(message))
		   .retrieve()
		   .toBodilessEntity().block();	
	}
 
}
