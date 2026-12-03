package com.eshare.folder_service;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/folders")
public class FolderHealthController {
	
	 @GetMapping("/health")
	    public Map<String, String> health() {
	        return Map.of(
	            "service", "folder-service",
	            "status", "UP"
	        );
	    }

}
