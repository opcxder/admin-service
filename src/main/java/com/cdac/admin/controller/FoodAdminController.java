package com.cdac.admin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.admin.dto.PendingFoodDto;
import com.cdac.admin.dto.RejectFoodDto;
import com.cdac.admin.service.FoodAdminService;

@RestController
@RequestMapping("/api/admin/foods")
public class FoodAdminController {
  
	
	 private final FoodAdminService foodAdminService;
	 
	 public FoodAdminController(FoodAdminService foodAdminService) {
		 this.foodAdminService = foodAdminService;
	 }
	 
	 
	 @GetMapping("/pending")
	 public List<PendingFoodDto> getPendingFood(){
		     return foodAdminService.getPendingFoods();
	 }
	 
	 
	 @PostMapping("/{id}/approve")
	 public void approveFood( @PathVariable("id") Long foodId ) {
		  foodAdminService.approveFood(foodId);
	 }
	 
	 @PostMapping("/{id}/reject")
	 public  void  rejectFood(@PathVariable("id") Long id , @RequestBody RejectFoodDto rejectFood  )  {
		 foodAdminService.rejectFood(id, rejectFood.getFoodReason());
	 }
	 
	
}
