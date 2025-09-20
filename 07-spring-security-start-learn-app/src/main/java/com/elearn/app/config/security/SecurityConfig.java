package com.elearn.app.config.security;

import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.CorsBeanDefinitionParser;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.elearn.app.exceptions.CustomMessage;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity(debug = true)
@EnableMethodSecurity(prePostEnabled = true) //For Adding Authorization at method Level
public class SecurityConfig {
	
/**	For InMemory User Creation and Login
 * @SuppressWarnings("deprecation")
	@Bean
	public UserDetailsService userDetailsService() {
		
		UserDetailsManager userDetailsManager = new InMemoryUserDetailsManager();
		
		//Create User
		
		userDetailsManager.createUser(User.withDefaultPasswordEncoder()
										  .username("raj")
										  .password("raj")
										  .roles("ADMIN")
										  .build());
		
		userDetailsManager.createUser(User.withDefaultPasswordEncoder()
				  .username("ram")
				  .password("ram")
				  .roles("ADMIN")
				  .build());
		
		return userDetailsManager;
	}
*/
	
	//For 
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	@Autowired
	AuthenticationEntryPoint customAuthenticationEntryPoint;
	
	@Autowired
	JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		
		return config.getAuthenticationManager();
		
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

		httpSecurity.csrf(csrf -> csrf.disable());
		httpSecurity.cors(cors -> cors.disable());

		//Configuration for Cors in frontend
	/*		httpSecurity.cors(cors ->{
				CorsConfiguration config = new CorsConfiguration();
				config.addAllowedOrigin("http://localhost:8080");
				config.addAllowedMethod("*");
				config.addAllowedHeader("*");
				config.setMaxAge(300L);
				
				
				UrlBasedCorsConfigurationSource configSrc = new UrlBasedCorsConfigurationSource();
				configSrc.registerCorsConfiguration("/**", config);
				
				cors.configurationSource(configSrc);
			});
	
		
	*/		
//		httpSecurity.cors().co
		
		//routes-urls
//		httpSecurity.authorizeHttpRequests(auth -> {
//			auth.requestMatchers(HttpMethod.GET, "/api/v1/categories").permitAll()
//					.requestMatchers("/client-login", "/client-login-process","/api/v1/users/**").permitAll()
//					//	.requestMatchers(HttpMethod.GET ,"/api/v1/courses").permitAll()
//					.anyRequest().authenticated();
//		});
		
		httpSecurity.authorizeHttpRequests(auth ->{
			auth.requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-resources/**").permitAll()
				.requestMatchers("/api/v1/auth/login", "/api/v1/categories").permitAll()
			    .requestMatchers(HttpMethod.GET, "/api/v1/**").hasAnyRole("GUEST","ADMIN")
				.requestMatchers(HttpMethod.POST, "/api/v1/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.PUT, "/api/v1/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/api/v1/**").hasRole("ADMIN")
				.requestMatchers("/api/v1/**").permitAll()
				.anyRequest()
				.authenticated();
				
			
		});
		
		httpSecurity.sessionManagement(e -> e.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		httpSecurity.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		httpSecurity.exceptionHandling(
				ex -> ex.authenticationEntryPoint(customAuthenticationEntryPoint)
					    .accessDeniedHandler((request, response, accessDeniedException) -> {
						
					    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
						response.setContentType(MediaType.APPLICATION_JSON_VALUE);
						CustomMessage msg = new CustomMessage();
						msg.setMessage("Restricted: "+ accessDeniedException.getMessage());
						msg.setSuccess(false);
						
						PrintWriter printWriter = response.getWriter();
						ObjectMapper mapper = new ObjectMapper();
						String jsonObject = mapper.writeValueAsString(msg);
						
						printWriter.println(jsonObject);
				})
		);
		
		

//		httpSecurity.formLogin(form -> {
//			form.loginPage("/client-login");
//			form.usernameParameter("username");
//			form.passwordParameter("userpassword");
//			form.loginProcessingUrl("/client-login-process");
//			form.successForwardUrl("/success"); //- forwards (Post Request)
//			//form.defaultSuccessUrl("/success", true); - redirects (Get Request)
//
//		});//Customizer.withDefaults()

		//httpSecurity.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/client-login"));

		httpSecurity.logout(logout -> logout.logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET")) // Allow GET logout
				.logoutSuccessUrl("/client-login?logout"));

//		httpSecurity.httpBasic(Customizer.withDefaults());
		
//		httpSecurity.httpBasic(basic ->  basic.authenticationEntryPoint(customAuthenticationEntryPoint));
//		httpSecurity.exceptionHandling(ex -> ex.authenticationEntryPoint(customAuthenticationEntryPoint));

		return httpSecurity.build();
	}

}
