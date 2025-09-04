package com.ProductContoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.Employee.entity.EmployeeEntity;
import com.ProductName.ProductEntity;
import com.ProductService.ProductService;


@RestController
@RequestMapping(value="/pro/api")

public class ProductController {
@Autowired
ProductService es;
@PostMapping(value="/Post value")
public String postobj(@RequestBody List<ProductEntity>e)
{
	return es.postobj(e);
}
@GetMapping(value="/getObj")
public List<ProductEntity> getobj()
{
	return es.getobj();
}
}
