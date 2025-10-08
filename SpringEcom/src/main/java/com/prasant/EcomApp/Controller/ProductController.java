package com.prasant.EcomApp.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.prasant.EcomApp.model.Product;
import com.prasant.EcomApp.service.ProductService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@GetMapping("products")
	public ResponseEntity<List<Product>> getAllProducts() {
		return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
	}
	
	@GetMapping("product/{id}")
	
	public ResponseEntity<Product> getProductById(@PathVariable int id){
		Product product = service.getProductById(id);
		if(product.getId() > 0)
			return new ResponseEntity<>(product, HttpStatus.OK);
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping("product")
	public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
		Product saveProduct=null;
		try {
			saveProduct = service.addOrUpdateProduct(product, imageFile);
			return new ResponseEntity<>(saveProduct, HttpStatus.CREATED);
		} catch (IOException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@GetMapping("product/{productId}/image")
	public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
		Product product = service.getProductById(productId);
		if(product.getId() > 0)
		return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	
	@PostMapping("/product/generate-description")
	public ResponseEntity<String> generateDesc(@RequestParam String name, @RequestParam String category){
		
		
		try {
			
			String aiDesc = service.generateDesc(name, category);
			
			return new ResponseEntity<>(aiDesc, HttpStatus.OK);
			
		} catch (Exception e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@PostMapping("product/generate-image")
	public ResponseEntity<?> genImage(@RequestParam String name, @RequestParam String category, @RequestParam String desc){
		
		
		try {
			byte[] aiImage = service.genImage(name, category, desc);
			return new ResponseEntity<>(aiImage, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PutMapping("product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile){
		Product updated = null;
		try {
			updated = service.addOrUpdateProduct(product, imageFile);
			return new ResponseEntity<>("Updated", HttpStatus.OK);
					
		}
		catch(IOException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("product/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id){
		Product product = service.getProductById(id);
		if(product != null) {
			service.deleteProduct(id);
			return new ResponseEntity<>("Deleted", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("products/search")
	public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
	List<Product> products = service.searchProducts(keyword);
	System.out.println("Searching with "+ keyword);
	
	return new ResponseEntity<>(products, HttpStatus.OK);

}
}
