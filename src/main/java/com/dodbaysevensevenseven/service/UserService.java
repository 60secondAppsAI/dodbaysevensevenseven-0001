package com.dodbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbaysevensevenseven.domain.User;
import com.dodbaysevensevenseven.dto.UserDTO;
import com.dodbaysevensevenseven.dto.UserSearchDTO;
import com.dodbaysevensevenseven.dto.UserPageDTO;
import com.dodbaysevensevenseven.dto.UserConvertCriteriaDTO;
import com.dodbaysevensevenseven.service.GenericService;
import com.dodbaysevensevenseven.dto.common.RequestDTO;
import com.dodbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserService extends GenericService<User, Integer> {

	List<User> findAll();

	ResultDTO addUser(UserDTO userDTO, RequestDTO requestDTO);

	ResultDTO updateUser(UserDTO userDTO, RequestDTO requestDTO);

    Page<User> getAllUsers(Pageable pageable);

    Page<User> getAllUsers(Specification<User> spec, Pageable pageable);

	ResponseEntity<UserPageDTO> getUsers(UserSearchDTO userSearchDTO);
	
	List<UserDTO> convertUsersToUserDTOs(List<User> users, UserConvertCriteriaDTO convertCriteria);

	UserDTO getUserDTOById(Integer userId);







}





