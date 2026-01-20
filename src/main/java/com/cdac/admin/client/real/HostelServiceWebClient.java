package com.cdac.admin.client.real;

import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.cdac.admin.client.HostelServiceClient;
import com.cdac.admin.dto.PendingHostelDto;
import com.cdac.admin.dto.RejectHostelDto;

@Service
@Profile("prod")
public class HostelServiceWebClient implements HostelServiceClient {

	private static final Logger log = LoggerFactory.getLogger(HostelServiceWebClient.class);

	private final WebClient webClient;

	public HostelServiceWebClient(WebClient.Builder builder, @Value("${hostel.service.url}") String baseUrl) {
		this.webClient = builder.baseUrl(baseUrl).build();
	}

	@Override
	public List<PendingHostelDto> getPendingHostel() {
		log.info("Calling Hostel Service: pending hostels");
		return webClient.get().uri("/api/hostels/pending").retrieve()
				.onStatus(HttpStatusCode::isError,
						response -> response.bodyToMono(String.class).defaultIfEmpty("")
								.map(body -> new WebClientResponseException(response.statusCode().value(),
										"Hostel Service: failed to fetch the pending hostels",

										response.headers().asHttpHeaders(), body.getBytes(), null)))
				.bodyToFlux(PendingHostelDto.class).collectList().block(Duration.ofSeconds(5));
	}

	@Override
	public void approveHostel(Long hostelId) {
		log.info("Calling Hostel Service: approve {}", hostelId);
		webClient.post().uri("/api/hostels/{id}/approve", hostelId).retrieve()
				.onStatus(HttpStatusCode::isError,
						response -> response.bodyToMono(String.class).defaultIfEmpty("")
								.map(body -> new WebClientResponseException(

										response.statusCode().value(), "Hostel Service: failed to approve the hostel",

										response.headers().asHttpHeaders(), body.getBytes(), null)))
				.toBodilessEntity().block(Duration.ofSeconds(5));
	}

	@Override
	public void rejectHostel(Long hostelId, String reason) {
		log.info("Calling Hostel Service: reject {} for {}", hostelId, reason);
		webClient.post().uri("/api/hostels/{id}/reject", hostelId).bodyValue(new RejectHostelDto(reason)).retrieve()
				.onStatus(HttpStatusCode::isError,
						response -> response.bodyToMono(String.class).defaultIfEmpty("")
								.map(body -> new WebClientResponseException(

										response.statusCode().value(), "Hostel Service: failed to reject the hostel",

										response.headers().asHttpHeaders(), body.getBytes(), null))

				).toBodilessEntity().block(Duration.ofSeconds(5));
	}
}
