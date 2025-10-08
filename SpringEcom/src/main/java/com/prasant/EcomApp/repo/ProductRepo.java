package com.prasant.EcomApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.prasant.EcomApp.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{

	@Query("Select p from Product p where "+
	"Lower(p.name) like lower(concat('%', :keyword, '%')) or "+
	"Lower(p.description) like lower(concat('%', :keyword, '%')) or "+	
	"Lower(p.brand) like lower(concat('%', :keyword, '%')) or "+
	"Lower(p.category) like lower(concat('%', :keyword, '%')) ")
	List<Product> searchProducts(String keyword);

	
}
