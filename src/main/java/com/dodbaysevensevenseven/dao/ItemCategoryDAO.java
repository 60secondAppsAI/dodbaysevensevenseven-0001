package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.ItemCategory;





public interface ItemCategoryDAO extends GenericDAO<ItemCategory, Integer> {
  
	List<ItemCategory> findAll();
	






}


