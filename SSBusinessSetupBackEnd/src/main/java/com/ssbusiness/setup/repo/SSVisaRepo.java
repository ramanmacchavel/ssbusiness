package com.ssbusiness.setup.repo;

import java.sql.Date;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSVisa;

public interface SSVisaRepo extends CrudRepository<SSVisa, Integer>{

	List<SSVisa> findByVisaCategoryIdAndVisaTypeNumberOrderBySsVisaIdDesc(int visaCategoryId, int visaTypeNumber);
	
	List<SSVisa> findByVisaTypeNumberOrderBySsVisaIdDesc(int visaTypeNumber);
	
	List<SSVisa> findByVisaTypeNumberAndVisaCategoryIdAndApplicationDateBetweenOrderBySsVisaIdDesc(int visaTypeNumber, int visaCategoryId, Date startDate, Date endDate);
}
