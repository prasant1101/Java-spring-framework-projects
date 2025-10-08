package com.prasant.EcomApp.service;

import java.io.IOException;
import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.multipart.MultipartFile;

import com.prasant.EcomApp.model.Product;
import com.prasant.EcomApp.repo.ProductRepo;

import jakarta.transaction.Transactional;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepo repo;
	
	@Autowired
	private ChatClient chatClient;
	
	@Autowired
	private AiImageGenService aiImageGenService;

	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public Product getProductById(int id) {
		return repo.findById(id).orElse(new Product(-1));
	}

	public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
		product.setImageName(image.getOriginalFilename());
		product.setImageType(image.getContentType());
		product.setImageData(image.getBytes());
		return repo.save(product);
	}

	public void deleteProduct(int id) {
		repo.deleteById(id);
		
	}

	@Transactional
	public List<Product> searchProducts(String keyword) {
		return repo.searchProducts(keyword);
	}
	
	

	public String generateDesc(String name, String category) {
		
String descPrompt = String.format("""
                
                Write a concise and professional product description for an e-commerce listing.
                
                Product Name: %s
                Category: %s
                
                Keep it simple, engaging, and highlight its primary features or benefits.
                Avoid technical jargon and keep it customer-friendly.
                Limit the description to 250 characters maximum.
                
                """, name , category );

        String desc = chatClient.prompt(descPrompt)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();

        return desc;
		
	}

	public byte[] genImage(String name, String category, String desc) {
		  String imagePrompt = String.format("""
	                Generate a highly realistic, professional-grade e-commerce product image.
	                
	                     Product Details:
	                     - Category: %s
	                     - Name: '%s'
	                     - Description: %s
	                
	                     Requirements:
	                     - Use a clean, minimalistic, white or very light grey background.
	                     - Ensure the product is well-lit with soft, natural-looking lighting.
	                     - Add realistic shadows and soft reflections to ground the product naturally.
	                     - No humans, brand logos, watermarks, or text overlays should be visible.
	                     - Showcase the product from its most flattering angle that highlights key features.
	                     - Ensure the product occupies a prominent position in the frame, centered or slightly off-centered.
	                     - Maintain a high resolution and sharpness, ensuring all textures, colors, and details are clear.
	                     - Follow the typical visual style of top e-commerce websites like Amazon, Flipkart, or Shopify.
	                     - Make the product appear life-like and professionally photographed in a studio setup.
	                     - The final image should look immediately ready for use on an e-commerce website without further editing.
	                     """, category, name, desc);

	        byte[] aiImage = aiImageGenService.generateImage(imagePrompt);
		return aiImage;
	}

//	public Product updateProduct(Product product, MultipartFile image) throws IOException {
//		product.setImageName(image.getOriginalFilename());
//		product.setImageType(image.getContentType());
//		product.setImageData(image.getBytes());
//		return repo.save(product);
//	}

}
