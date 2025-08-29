package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.ShippingAddress;





public interface ShippingAddressDAO extends GenericDAO<ShippingAddress, Integer> {
  
	List<ShippingAddress> findAll();
	






}


