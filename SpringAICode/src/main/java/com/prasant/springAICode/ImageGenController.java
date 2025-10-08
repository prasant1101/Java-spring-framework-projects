package com.prasant.springAICode;

import java.io.File;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class ImageGenController {

	private ChatClient chatClient;
	
	private OpenAiImageModel openAiImageModel;
	
	public ImageGenController(OpenAiImageModel openAiImageModel,  OpenAiChatModel chatModel) {
		
		this.openAiImageModel = openAiImageModel;
		this.chatClient = ChatClient.create(chatModel);
		
	}
	
	
	@GetMapping("image/{query}")
	public String genImage(@PathVariable String query) {
		
		ImagePrompt prompt = new ImagePrompt(query, OpenAiImageOptions.builder()
				.quality("hd")
				.height(1024)
				.width(1024)
				.N(1)
				.style("natural")
				.build());
		ImageResponse response = openAiImageModel.call(prompt);
		
		return response.getResult().getOutput().getUrl();
	}
	
	@PostMapping("image/describe")
	public String imageDesc(@RequestParam MultipartFile file, @RequestParam String query) {
		
//		System.out.println(file.getOriginalFilename());
//		System.out.println(query);
		
		chatClient.prompt()
		.user(us-> us.text(query)
				.media(MimeTypeUtils.IMAGE_JPEG, file.getResource()))
		.call()
		.content();
		
		return "";
	}
}
