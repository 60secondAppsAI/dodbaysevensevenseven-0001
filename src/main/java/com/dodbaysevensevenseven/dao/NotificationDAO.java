package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


