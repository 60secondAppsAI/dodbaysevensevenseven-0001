package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.WishlistItem;





public interface WishlistItemDAO extends GenericDAO<WishlistItem, Integer> {
  
	List<WishlistItem> findAll();
	






}


