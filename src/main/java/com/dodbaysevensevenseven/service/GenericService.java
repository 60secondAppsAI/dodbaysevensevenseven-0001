package com.dodbaysevensevenseven.service;

import com.dodbaysevensevenseven.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}