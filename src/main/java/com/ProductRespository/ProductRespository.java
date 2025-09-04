package com.ProductRespository;

	//import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

    import com.ProductName.ProductEntity;
   
	public interface ProductRespository extends JpaRepository<ProductEntity,Integer>{
}

