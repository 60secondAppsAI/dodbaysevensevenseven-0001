package com.dodbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbaysevensevenseven.domain.ShoppingCartItem;
import com.dodbaysevensevenseven.dto.ShoppingCartItemDTO;
import com.dodbaysevensevenseven.dto.ShoppingCartItemSearchDTO;
import com.dodbaysevensevenseven.dto.ShoppingCartItemPageDTO;
import com.dodbaysevensevenseven.dto.ShoppingCartItemConvertCriteriaDTO;
import com.dodbaysevensevenseven.service.GenericService;
import com.dodbaysevensevenseven.dto.common.RequestDTO;
import com.dodbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShoppingCartItemService extends GenericService<ShoppingCartItem, Integer> {

	List<ShoppingCartItem> findAll();

	ResultDTO addShoppingCartItem(ShoppingCartItemDTO shoppingCartItemDTO, RequestDTO requestDTO);

	ResultDTO updateShoppingCartItem(ShoppingCartItemDTO shoppingCartItemDTO, RequestDTO requestDTO);

    Page<ShoppingCartItem> getAllShoppingCartItems(Pageable pageable);

    Page<ShoppingCartItem> getAllShoppingCartItems(Specification<ShoppingCartItem> spec, Pageable pageable);

	ResponseEntity<ShoppingCartItemPageDTO> getShoppingCartItems(ShoppingCartItemSearchDTO shoppingCartItemSearchDTO);
	
	List<ShoppingCartItemDTO> convertShoppingCartItemsToShoppingCartItemDTOs(List<ShoppingCartItem> shoppingCartItems, ShoppingCartItemConvertCriteriaDTO convertCriteria);

	ShoppingCartItemDTO getShoppingCartItemDTOById(Integer shoppingCartItemId);







}





