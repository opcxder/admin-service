package com.cdac.admin.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.admin.dto.SuggestionDto;
import com.cdac.admin.service.SuggestionAdminService;

@RestController
@RequestMapping("/api/admin/suggestions")
public class SuggestionAdminController {

     private final  SuggestionAdminService suggestionAdminService;
     
     public SuggestionAdminController(SuggestionAdminService suggestionAdminService) {
    	 this.suggestionAdminService = suggestionAdminService;
     }
     
     @GetMapping
     public  ResponseEntity< List<SuggestionDto>> getSuggestions(){
    	 List<SuggestionDto> suggestions =  suggestionAdminService.getSuggestions();
       return  ResponseEntity.ok(suggestions);
     }
	
}
