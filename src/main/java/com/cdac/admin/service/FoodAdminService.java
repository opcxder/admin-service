package com.cdac.admin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cdac.admin.client.FoodServiceClient;
import com.cdac.admin.dto.PendingFoodDto;


@Service
public class FoodAdminService {
  
	  private final FoodServiceClient foodServiceClient;
	  
	  public FoodAdminService( FoodServiceClient foodServiceClient) {
		  this.foodServiceClient = foodServiceClient;
	  }
	  
	  
	  public  List<PendingFoodDto> getPendingFoods() {
			return foodServiceClient.getPendingFood();
		}
		
		
		public void approveFood(Long foodId) {
			    foodServiceClient.approveFood(foodId);
		}
		
		public void rejectFood(Long foodId , String message) {
			foodServiceClient.rejectFood(foodId, message);
		}
}
