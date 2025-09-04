package com.ProductDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
//import org.springframework.web.bind.annotation.RequestBody;

//import com.Employee.entity.EmployeeEntity;
import com.ProductName.ProductEntity;
import com.ProductRespository.ProductRespository;

@Repository
public class ProductDao{
	@Autowired
	ProductRespository es;
	public String postobj(List<ProductEntity>e)
	{
		es.saveAll(e);
		return "Saved Sucessfully";
	}
	public List<ProductEntity> getobj()
	{
		return es.findAll();
	}
}
