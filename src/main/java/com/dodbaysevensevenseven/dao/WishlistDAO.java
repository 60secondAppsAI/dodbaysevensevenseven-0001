package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


