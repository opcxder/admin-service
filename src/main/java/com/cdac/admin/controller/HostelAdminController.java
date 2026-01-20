package com.cdac.admin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.admin.dto.PendingHostelDto;
import com.cdac.admin.dto.RejectHostelDto;
import com.cdac.admin.service.HostelAdminService;

@RestController
@RequestMapping("/api/admin/hostels")
public class HostelAdminController {
  
	 private final HostelAdminService hostelAdminService;
	 
	 public HostelAdminController ( HostelAdminService hostelAdminService) {
		 this.hostelAdminService = hostelAdminService;
	 }
	 
	 @GetMapping("/pending")
	 public List<PendingHostelDto> getPendingHostels(){
		     return hostelAdminService.getPendingHostels();
	 }
	 
	 
	 @PostMapping("/{id}/approve")
	 public void approveHostel( @PathVariable("id") Long hostelId ) {
		 hostelAdminService.approveHostel(hostelId);
	 }
	 
	 @PostMapping("/{id}/reject")
	 public  void  rejectHostel(@PathVariable("id") Long id , @RequestBody RejectHostelDto rejectHostel  )  {
		 hostelAdminService.rejectHostel(id, rejectHostel.getRejectReason());
	 }
	 
	 
	 
	
}
