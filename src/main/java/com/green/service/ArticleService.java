package com.green.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.green.dto.ArticleDTO;
import com.green.dto.article;
import com.green.repository.ArticleRepository;

@Service
public class ArticleService {

	@Autowired
	public ArticleRepository articleRepository;
	
	
	public List<article> getList(){
	
	List<article> arList = articleRepository.findAll();
	return arList;
	}	
	
	
	
	public article create(ArticleDTO articleDTO) {
	    // 1. DTO를 Entity로 변환
	    article article = articleDTO.toEntity();

	    // 2. ID가 이미 있으면 null 반환 (새로운 글을 만들 때 ID가 있으면 안됨)
	    if (article.getId() != null) {
	        return null;
	    }

	    // 3. Entity를 저장하고, 저장된 Entity를 saved 변수에 할당
	    article saved = articleRepository.save(article);
	    
	    // 4. 저장된 Entity 반환
	    return saved; 
	}
}
