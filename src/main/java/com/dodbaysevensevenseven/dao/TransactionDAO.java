package com.dodbaysevensevenseven.dao;

import java.util.List;

import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.domain.Transaction;





public interface TransactionDAO extends GenericDAO<Transaction, Integer> {
  
	List<Transaction> findAll();
	






}


