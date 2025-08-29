package com.dodbaysevensevenseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.dodbaysevensevenseven.domain.ShippingAddress;
import com.dodbaysevensevenseven.dto.ShippingAddressDTO;
import com.dodbaysevensevenseven.dto.ShippingAddressSearchDTO;
import com.dodbaysevensevenseven.dto.ShippingAddressPageDTO;
import com.dodbaysevensevenseven.dto.ShippingAddressConvertCriteriaDTO;
import com.dodbaysevensevenseven.service.GenericService;
import com.dodbaysevensevenseven.dto.common.RequestDTO;
import com.dodbaysevensevenseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShippingAddressService extends GenericService<ShippingAddress, Integer> {

	List<ShippingAddress> findAll();

	ResultDTO addShippingAddress(ShippingAddressDTO shippingAddressDTO, RequestDTO requestDTO);

	ResultDTO updateShippingAddress(ShippingAddressDTO shippingAddressDTO, RequestDTO requestDTO);

    Page<ShippingAddress> getAllShippingAddresss(Pageable pageable);

    Page<ShippingAddress> getAllShippingAddresss(Specification<ShippingAddress> spec, Pageable pageable);

	ResponseEntity<ShippingAddressPageDTO> getShippingAddresss(ShippingAddressSearchDTO shippingAddressSearchDTO);
	
	List<ShippingAddressDTO> convertShippingAddresssToShippingAddressDTOs(List<ShippingAddress> shippingAddresss, ShippingAddressConvertCriteriaDTO convertCriteria);

	ShippingAddressDTO getShippingAddressDTOById(Integer shippingAddressId);







}





