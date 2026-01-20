package com.cdac.admin.dto;

public class DashboardStatsDto {

	
	private long pendingUsers;
    private long pendingFoods;
    private long pendingHostels;
    private long totalSuggestions;

    public DashboardStatsDto() {
    }

    public DashboardStatsDto(long pendingUsers,
                             long pendingFoods,
                             long pendingHostels,
                             long totalSuggestions) {
        this.pendingUsers = pendingUsers;
        this.pendingFoods = pendingFoods;
        this.pendingHostels = pendingHostels;
        this.totalSuggestions = totalSuggestions;
    }

    public long getPendingUsers() {
        return pendingUsers;
    }

    public long getPendingFoods() {
        return pendingFoods;
    }

    public long getPendingHostels() {
        return pendingHostels;
    }

    public long getTotalSuggestions() {
        return totalSuggestions;
    }
}
	
	

