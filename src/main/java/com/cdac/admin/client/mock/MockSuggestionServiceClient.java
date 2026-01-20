package com.cdac.admin.client.mock;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import com.cdac.admin.client.SuggestionServiceClient;
import com.cdac.admin.dto.SuggestionDto;

@Service
@Profile("dev")
public class MockSuggestionServiceClient implements SuggestionServiceClient{

	private static final Logger log = LoggerFactory.getLogger(MockSuggestionServiceClient.class);

	@Override
	public List<SuggestionDto> getSuggestions() {
		log.info("Mock Suggestion service is getting suggestions");
		List<SuggestionDto> suggestions = new ArrayList<>();
		suggestions.add(new SuggestionDto(1L , "this is first suggestion" , "alphaking" , "2025-05-03" ));
		suggestions.add(new SuggestionDto(2L , "this is second suggestion" , "alphaqueen" , "2025-05-02" ));
		
		return suggestions;
	} 
	
	
	
}
