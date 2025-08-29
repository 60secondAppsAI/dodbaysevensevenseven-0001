package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.Advertisement;





public interface AdvertisementDAO extends GenericDAO<Advertisement, Integer> {
  
	List<Advertisement> findAll();
	






}


