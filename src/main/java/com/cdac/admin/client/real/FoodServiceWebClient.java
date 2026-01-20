package com.cdac.admin.client.real;

import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.cdac.admin.client.FoodServiceClient;
import com.cdac.admin.dto.PendingFoodDto;
import com.cdac.admin.dto.RejectFoodDto;

@Service
@Profile("prod")
public class FoodServiceWebClient implements FoodServiceClient {

	private final WebClient webClient;
	private static final Logger log = LoggerFactory.getLogger(FoodServiceWebClient.class);

	public FoodServiceWebClient(WebClient.Builder builder, @Value("${food.service.url}") String baseUrl) {
		this.webClient = builder.baseUrl(baseUrl).build();
	}

	@Override
	public List<PendingFoodDto> getPendingFood() {
		log.info("Calling Food Service: get pending foods");
		return webClient.get().uri("/api/foods/pending").retrieve().bodyToFlux(PendingFoodDto.class).collectList()
				.block(Duration.ofSeconds(5));
	}

	@Override
	public void approveFood(Long foodId) {
		log.info("Calling Food Service: approve {}", foodId);

		webClient.post().uri("/api/foods/{foodId}/approve", foodId).retrieve().toBodilessEntity().block();

	}

	@Override
	public void rejectFood(Long foodId, String reason) {
		log.info("Calling Food Service: reject {} with {}", foodId, reason);

		webClient.post().uri("/api/foods/{foodId}/reject", foodId).bodyValue(new RejectFoodDto(reason)).retrieve()
				.toBodilessEntity().block();

	}

}
