package com.prasant.springAICode;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class OPenAIController {
	
//	private OpenAiChatModel chatModel;
//	
//	public OPenAIController(OpenAiChatModel chatModel) {
//		this.chatModel = chatModel;
//	}
	
	private ChatClient chatClient;
	
	@Autowired
	private VectorStore vectorStore;
	
	@Autowired
	@Qualifier("openAiEmbeddingModel")
	private EmbeddingModel embeddingModel;
	
	public OPenAIController(OpenAiChatModel chatModel) { //this is for multiple models
		this.chatClient = ChatClient.create(chatModel);
	}
	
//	ChatMemory chatMemory = MessageWindowChatMemory.builder().build();
//
//	public OPenAIController(ChatClient.Builder builder) {
//		this.chatClient = builder
//				.defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
//				.build();
//	} // only want to use for one model then it can work
	

	@GetMapping("/api/{message}")
	public ResponseEntity<String> getAnswer(@PathVariable String message) {
		
//		String response = chatModel.call(message);
//		String response = chatClient
//				.prompt(message)
//				.call()
//				.content();// Give us String response
		
		ChatResponse chatResponse = chatClient
				.prompt(message)
				.call()
				.chatResponse();
		
		System.out.println(chatResponse.getMetadata().getModel());
		
		String response = chatResponse.getResult().getOutput().getText();
		
		
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/api/recommend")
	public String recommend(@RequestParam String type, @RequestParam String year, @RequestParam String lang) {
		
		String temp = """
				I want to watch a {type} movie tonight with a good ratting, 
				looking for movies around the year {year},
				The language I am looking for is {lang}.
				
				Suggest one specific movie and tell me the cast and length of the movie.
				
				Response format should be :
				1. Movie Name
				2. Basic plot
				3. cast
				4. length
				5.IMDB rating
				""";
		
		PromptTemplate template = new PromptTemplate(temp);
		
		Prompt prompt = template.create(Map.of("type", type, "year", year, "lang", lang));
		
		String response = chatClient
				.prompt(prompt)
				.call()
				.content();
		return response;
	}
	
	
	@PostMapping("/api/embedding")
	public float[] embedding(@RequestParam String text) {
		
		return embeddingModel.embed(text);
		
	}
	
	@PostMapping("/api/similarity")
	public double getSimilarity(@RequestParam String text, @RequestParam String text1) {
		
		float[] embed1 = embeddingModel.embed(text);
		float[] embed2 = embeddingModel.embed(text1);
		
		double dotProduct =0;
		double norm1 = 0;
		double norm2 =0;
		
		for(int i =0; i<embed1.length; i++) {
			dotProduct += embed1[i]*embed2[i];
			norm1 +=Math.pow(embed1[i], 2);
			norm2 +=Math.pow(embed2[i], 2);
		}
		
		return dotProduct/(Math.sqrt(norm1) * Math.sqrt(norm2));
	}
	
	
	@PostMapping("/api/product")
    public List<Document>  getProducts(@RequestParam String text) {
        //  return vectorStore.similaritySearch(text);
        return vectorStore.similaritySearch(SearchRequest.builder().query(text).topK(2).build());
    }
	
	
	@PostMapping("/api/ask")
	public String getAnswerWithContent(@RequestParam String query) {
		
		return chatClient
				.prompt(query)
				.advisors(new QuestionAnswerAdvisor(vectorStore))
				.call()
				.content();
	}

}
