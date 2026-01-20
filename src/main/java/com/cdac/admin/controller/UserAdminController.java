package com.cdac.admin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.admin.dto.PendingUserDto;
import com.cdac.admin.dto.RejectUserDto;
import com.cdac.admin.service.AuthAdminService;

@RestController
@RequestMapping("/api/admin/users")
public class UserAdminController {
    
	
	 private AuthAdminService authAdminService;
	
	 public UserAdminController(AuthAdminService authAdminService) {
		  this.authAdminService = authAdminService;
	 }
	  
	 @GetMapping("/pending")
	 public List<PendingUserDto> getPendingUsers(){
		return authAdminService.getPendingUsers();
	 }
	 
	 @PostMapping("/{id}/approve")
	 public void approveUser(@PathVariable("id") Long id) {
		  authAdminService.approveUser(id);
	 }
	 
	 
	 @PostMapping("/{id}/reject")
	 public void rejectUser(@PathVariable("id") Long id , @RequestBody RejectUserDto rejectUserRequest ){
		 authAdminService.rejectUser(id,  rejectUserRequest.getReason());
	 }
}
