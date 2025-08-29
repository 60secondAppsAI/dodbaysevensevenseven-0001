package com.dodbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbaysevensevenseven.domain.Category;
import com.dodbaysevensevenseven.dto.CategoryDTO;
import com.dodbaysevensevenseven.dto.CategorySearchDTO;
import com.dodbaysevensevenseven.dto.CategoryPageDTO;
import com.dodbaysevensevenseven.dto.CategoryConvertCriteriaDTO;
import com.dodbaysevensevenseven.service.GenericService;
import com.dodbaysevensevenseven.dto.common.RequestDTO;
import com.dodbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CategoryService extends GenericService<Category, Integer> {

	List<Category> findAll();

	ResultDTO addCategory(CategoryDTO categoryDTO, RequestDTO requestDTO);

	ResultDTO updateCategory(CategoryDTO categoryDTO, RequestDTO requestDTO);

    Page<Category> getAllCategorys(Pageable pageable);

    Page<Category> getAllCategorys(Specification<Category> spec, Pageable pageable);

	ResponseEntity<CategoryPageDTO> getCategorys(CategorySearchDTO categorySearchDTO);
	
	List<CategoryDTO> convertCategorysToCategoryDTOs(List<Category> categorys, CategoryConvertCriteriaDTO convertCriteria);

	CategoryDTO getCategoryDTOById(Integer categoryId);







}





