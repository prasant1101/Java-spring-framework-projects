//package com.prasant.springBootRest.config;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//	
//	@Autowired
//	private UserDetailsService userDetailsService;
//	
//	
//	@Bean
//	public AuthenticationProvider authenticationProvider() {
//		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//		provider.setUserDetailsService(userDetailsService);
//		provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//		return provider;
//	}
//	
//	
//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
//		
////		Customizer<CsrfConfigurer<HttpSecurity>> custCsrf = new Customizer<CsrfConfigurer<HttpSecurity>>() {
////			
////			@Override
////			public void customize(CsrfConfigurer<HttpSecurity> t) {
////				t.disable();
////			}
////		};
////		http.csrf(custCsrf);
////		
////		Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> custAuth = new Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry>() {
////			
////			@Override
////			public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry t) {
////				t.anyRequest().authenticated();
////				
////			}
////		};
////		
////		http.authorizeHttpRequests(custAuth)
//		
//		http
//		.csrf(customizer->customizer.disable())
//		.authorizeHttpRequests(req->req.anyRequest().authenticated())
//		.httpBasic(Customizer.withDefaults())
//		.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//		return http.build();
//	}
//	
////	@Bean
////	public UserDetailsService userDetailsService() {
////		
////		
////		UserDetails user = User
////				.withDefaultPasswordEncoder()
////				.username("saket")
////				.password("1234")
////				.roles("USER")
////				.build();
////		
////		UserDetails admin = User
////				.withDefaultPasswordEncoder()
////				.username("admin")
////				.password("admin")
////				.roles("ADMIN")
////				.build();
////				
////				
////		return new InMemoryUserDetailsManager(user,admin);
////	}
//
//}
