package com.ProductService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.ProductDao.ProductDao;
import com.ProductName.ProductEntity;


@Service
public class ProductService{
	@Autowired
	ProductDao ed;
	public String postobj(@RequestBody List<ProductEntity>e)
{
	return ed.postobj(e);
}
	public List<ProductEntity> getobj() {
       return ed.getobj();
	}
}
