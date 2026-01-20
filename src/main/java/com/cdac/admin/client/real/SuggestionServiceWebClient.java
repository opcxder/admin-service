package com.cdac.admin.client.real;

import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.cdac.admin.client.SuggestionServiceClient;
import com.cdac.admin.dto.SuggestionDto;

@Service
@Profile("prod")
public class SuggestionServiceWebClient implements SuggestionServiceClient {

	private static final Logger log = LoggerFactory.getLogger(SuggestionServiceWebClient.class);

	private final WebClient webClient;

	public SuggestionServiceWebClient(WebClient.Builder builder, @Value("${suggestion.service.url}") String baseUrl) {
		this.webClient = builder.baseUrl(baseUrl).build();
	}

	@Override
	public List<SuggestionDto> getSuggestions() {
		log.info("Calling suggesting service : ");
		return webClient.get().uri("/api/suggestions").retrieve().bodyToFlux(SuggestionDto.class).collectList().block(Duration.ofSeconds(5));
	}

}
