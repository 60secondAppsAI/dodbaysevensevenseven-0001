package com.dodbaysevensevenseven.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.dodbaysevensevenseven.dao.GenericDAO;
import com.dodbaysevensevenseven.service.GenericService;
import com.dodbaysevensevenseven.service.impl.GenericServiceImpl;
import com.dodbaysevensevenseven.dao.ShippingAddressDAO;
import com.dodbaysevensevenseven.domain.ShippingAddress;
import com.dodbaysevensevenseven.dto.ShippingAddressDTO;
import com.dodbaysevensevenseven.dto.ShippingAddressSearchDTO;
import com.dodbaysevensevenseven.dto.ShippingAddressPageDTO;
import com.dodbaysevensevenseven.dto.ShippingAddressConvertCriteriaDTO;
import com.dodbaysevensevenseven.dto.common.RequestDTO;
import com.dodbaysevensevenseven.dto.common.ResultDTO;
import com.dodbaysevensevenseven.service.ShippingAddressService;
import com.dodbaysevensevenseven.util.ControllerUtils;





@Service
public class ShippingAddressServiceImpl extends GenericServiceImpl<ShippingAddress, Integer> implements ShippingAddressService {

    private final static Logger logger = LoggerFactory.getLogger(ShippingAddressServiceImpl.class);

	@Autowired
	ShippingAddressDAO shippingAddressDao;

	


	@Override
	public GenericDAO<ShippingAddress, Integer> getDAO() {
		return (GenericDAO<ShippingAddress, Integer>) shippingAddressDao;
	}
	
	public List<ShippingAddress> findAll () {
		List<ShippingAddress> shippingAddresss = shippingAddressDao.findAll();
		
		return shippingAddresss;	
		
	}

	public ResultDTO addShippingAddress(ShippingAddressDTO shippingAddressDTO, RequestDTO requestDTO) {

		ShippingAddress shippingAddress = new ShippingAddress();

		shippingAddress.setShippingAddressId(shippingAddressDTO.getShippingAddressId());


		shippingAddress.setAddressLine1(shippingAddressDTO.getAddressLine1());


		shippingAddress.setAddressLine2(shippingAddressDTO.getAddressLine2());


		shippingAddress.setCity(shippingAddressDTO.getCity());


		shippingAddress.setPostalCode(shippingAddressDTO.getPostalCode());


		shippingAddress.setCountry(shippingAddressDTO.getCountry());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		shippingAddress = shippingAddressDao.save(shippingAddress);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ShippingAddress> getAllShippingAddresss(Pageable pageable) {
		return shippingAddressDao.findAll(pageable);
	}

	public Page<ShippingAddress> getAllShippingAddresss(Specification<ShippingAddress> spec, Pageable pageable) {
		return shippingAddressDao.findAll(spec, pageable);
	}

	public ResponseEntity<ShippingAddressPageDTO> getShippingAddresss(ShippingAddressSearchDTO shippingAddressSearchDTO) {
	
			Integer shippingAddressId = shippingAddressSearchDTO.getShippingAddressId(); 
 			String addressLine1 = shippingAddressSearchDTO.getAddressLine1(); 
 			String addressLine2 = shippingAddressSearchDTO.getAddressLine2(); 
 			String city = shippingAddressSearchDTO.getCity(); 
 			String postalCode = shippingAddressSearchDTO.getPostalCode(); 
 			String country = shippingAddressSearchDTO.getCountry(); 
 			String sortBy = shippingAddressSearchDTO.getSortBy();
			String sortOrder = shippingAddressSearchDTO.getSortOrder();
			String searchQuery = shippingAddressSearchDTO.getSearchQuery();
			Integer page = shippingAddressSearchDTO.getPage();
			Integer size = shippingAddressSearchDTO.getSize();

	        Specification<ShippingAddress> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, shippingAddressId, "shippingAddressId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, addressLine1, "addressLine1"); 
			
			spec = ControllerUtils.andIfNecessary(spec, addressLine2, "addressLine2"); 
			
			spec = ControllerUtils.andIfNecessary(spec, city, "city"); 
			
			spec = ControllerUtils.andIfNecessary(spec, postalCode, "postalCode"); 
			
			spec = ControllerUtils.andIfNecessary(spec, country, "country"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("addressLine1")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("addressLine2")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("city")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("postalCode")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("country")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ShippingAddress> shippingAddresss = this.getAllShippingAddresss(spec, pageable);
		
		//System.out.println(String.valueOf(shippingAddresss.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(shippingAddresss.getTotalPages()));
		
		List<ShippingAddress> shippingAddresssList = shippingAddresss.getContent();
		
		ShippingAddressConvertCriteriaDTO convertCriteria = new ShippingAddressConvertCriteriaDTO();
		List<ShippingAddressDTO> shippingAddressDTOs = this.convertShippingAddresssToShippingAddressDTOs(shippingAddresssList,convertCriteria);
		
		ShippingAddressPageDTO shippingAddressPageDTO = new ShippingAddressPageDTO();
		shippingAddressPageDTO.setShippingAddresss(shippingAddressDTOs);
		shippingAddressPageDTO.setTotalElements(shippingAddresss.getTotalElements());
		return ResponseEntity.ok(shippingAddressPageDTO);
	}

	public List<ShippingAddressDTO> convertShippingAddresssToShippingAddressDTOs(List<ShippingAddress> shippingAddresss, ShippingAddressConvertCriteriaDTO convertCriteria) {
		
		List<ShippingAddressDTO> shippingAddressDTOs = new ArrayList<ShippingAddressDTO>();
		
		for (ShippingAddress shippingAddress : shippingAddresss) {
			shippingAddressDTOs.add(convertShippingAddressToShippingAddressDTO(shippingAddress,convertCriteria));
		}
		
		return shippingAddressDTOs;

	}
	
	public ShippingAddressDTO convertShippingAddressToShippingAddressDTO(ShippingAddress shippingAddress, ShippingAddressConvertCriteriaDTO convertCriteria) {
		
		ShippingAddressDTO shippingAddressDTO = new ShippingAddressDTO();
		
		shippingAddressDTO.setShippingAddressId(shippingAddress.getShippingAddressId());

	
		shippingAddressDTO.setAddressLine1(shippingAddress.getAddressLine1());

	
		shippingAddressDTO.setAddressLine2(shippingAddress.getAddressLine2());

	
		shippingAddressDTO.setCity(shippingAddress.getCity());

	
		shippingAddressDTO.setPostalCode(shippingAddress.getPostalCode());

	
		shippingAddressDTO.setCountry(shippingAddress.getCountry());

	

		
		return shippingAddressDTO;
	}

	public ResultDTO updateShippingAddress(ShippingAddressDTO shippingAddressDTO, RequestDTO requestDTO) {
		
		ShippingAddress shippingAddress = shippingAddressDao.getById(shippingAddressDTO.getShippingAddressId());

		shippingAddress.setShippingAddressId(ControllerUtils.setValue(shippingAddress.getShippingAddressId(), shippingAddressDTO.getShippingAddressId()));

		shippingAddress.setAddressLine1(ControllerUtils.setValue(shippingAddress.getAddressLine1(), shippingAddressDTO.getAddressLine1()));

		shippingAddress.setAddressLine2(ControllerUtils.setValue(shippingAddress.getAddressLine2(), shippingAddressDTO.getAddressLine2()));

		shippingAddress.setCity(ControllerUtils.setValue(shippingAddress.getCity(), shippingAddressDTO.getCity()));

		shippingAddress.setPostalCode(ControllerUtils.setValue(shippingAddress.getPostalCode(), shippingAddressDTO.getPostalCode()));

		shippingAddress.setCountry(ControllerUtils.setValue(shippingAddress.getCountry(), shippingAddressDTO.getCountry()));



        shippingAddress = shippingAddressDao.save(shippingAddress);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ShippingAddressDTO getShippingAddressDTOById(Integer shippingAddressId) {
	
		ShippingAddress shippingAddress = shippingAddressDao.getById(shippingAddressId);
			
		
		ShippingAddressConvertCriteriaDTO convertCriteria = new ShippingAddressConvertCriteriaDTO();
		return(this.convertShippingAddressToShippingAddressDTO(shippingAddress,convertCriteria));
	}







}
