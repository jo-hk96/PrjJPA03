package com.green.api;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.green.dto.article;
import com.green.repository.ArticleRepository;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@RestController
public class ArticleAPIController {
	
	@Autowired
	private ArticleRepository articleRepository; 
	
	@GetMapping(value = "/api/articles")
	public List<article> list() {
		List<article> list = (List<article>) articleRepository.findAll();
		log.info("list", list);
		return list;
	}
}
