package com.prasant.springAICode;

import java.net.ContentHandler;
import java.text.Format;
import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {
	
private ChatClient chatClient;
	
	
	public MovieController(OpenAiChatModel chatModel) { //this is for multiple models
		this.chatClient = ChatClient.create(chatModel);
	}
	
	
	@GetMapping("movies")
	public List<String> getMovies(@RequestParam String name){
		
		String message = """
				List Top 5 movies of {name}
			{format}
				""";
		
		ListOutputConverter opCon = new ListOutputConverter(new DefaultConversionService());
		
		PromptTemplate template = new PromptTemplate(message);
		Message message2 = template.createMessage(Map.of("name", name, "format", opCon.getFormat()));
		Prompt prompt = new Prompt(List.of(message2));
		
		
	return	opCon.convert(chatClient.prompt(prompt).call().content());
		
	}
	
	
	@GetMapping("movie")
	public Movie getMovieData(@RequestParam String name) {
		String message = """
				Give me the best movie of {{name}}
			{{format}}
				""";
		
		BeanOutputConverter<Movie> bCon = new BeanOutputConverter<>(Movie.class);
		
		PromptTemplate template = new PromptTemplate(message);
		Message message2 = template.createMessage(Map.of("name", name, "format", bCon.getFormat()));
		Prompt prompt = new Prompt(List.of(message2));
		
		Movie movie = bCon.convert(chatClient.prompt(prompt).call().content());
		return movie;
	}
	
	
	@GetMapping("moviesList")
	public List<Movie> getMoviesList(@RequestParam String name){
		
		String message = """
				5 best movie of {name}
			{format}
				""";
		
		BeanOutputConverter<List<Movie>> bCon = new BeanOutputConverter<>(
				new ParameterizedTypeReference<List<Movie>>() {
				});
		
		PromptTemplate template = new PromptTemplate(message);
		Message message2 = template.createMessage(Map.of("name", name, "format", bCon.getFormat()));
		Prompt prompt = new Prompt(List.of(message2));
		
		List<Movie> movies = bCon.convert(chatClient.prompt(prompt).call().content());
		return movies;
	}
	

}
