package com.eshare.folder_service;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eshare.folder_service.feign.UserClient;

@RestController
@RequestMapping("/api/folders")
public class FolderHealthController {
	
	private final UserClient userClient;

	public FolderHealthController(UserClient userClient) {
	    this.userClient = userClient;
	}

	@GetMapping("/user-service-check")
	public String checkUserService() {
	    return "Folder Service received: "
	            + userClient.getUserServiceHealth();
	}
	
	 @GetMapping("/health")
	    public Map<String, String> health() {
	        return Map.of(
	            "service", "folder-service",
	            "status", "UP"
	        );
	    }

}
