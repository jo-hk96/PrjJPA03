package com.green.api;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.green.dto.ArticleDTO;
import com.green.dto.article;
import com.green.repository.ArticleRepository;
import com.green.service.ArticleService;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@RestController
public class ArticleAPIController {
	
	@Autowired
	private ArticleRepository articleRepository; 
	
	@Autowired
	private ArticleService articleService; 
	
	@GetMapping(value = "/api/articles",produces = "application/json;charset = utf-8")
			/*produces = MediaType.APPLICATION_JSON_VALUE)*/
	public List<article> list() {
		List<article> list = (List<article>) articleRepository.findAll();
		log.info("list", list);
		return list;
	}
	
	@PostMapping("/api/articles")
	public ResponseEntity<article> create( 
 
	
	
	
}
