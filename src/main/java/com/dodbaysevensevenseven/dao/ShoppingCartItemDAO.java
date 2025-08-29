package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.ShoppingCartItem;





public interface ShoppingCartItemDAO extends GenericDAO<ShoppingCartItem, Integer> {
  
	List<ShoppingCartItem> findAll();
	






}


