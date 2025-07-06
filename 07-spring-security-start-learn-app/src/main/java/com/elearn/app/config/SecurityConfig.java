package com.elearn.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.CorsBeanDefinitionParser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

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
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

		httpSecurity.csrf(csrf -> csrf.disable());
		httpSecurity.cors(cors -> cors.disable());
		
		//routes-urls
//		httpSecurity.authorizeHttpRequests(auth -> {
//			auth.requestMatchers(HttpMethod.GET, "/api/v1/categories").permitAll()
//					.requestMatchers("/client-login", "/client-login-process","/api/v1/users/**").permitAll()
//					//	.requestMatchers(HttpMethod.GET ,"/api/v1/courses").permitAll()
//					.anyRequest().authenticated();
//		});
		
		httpSecurity.authorizeHttpRequests(auth ->{
			auth.requestMatchers(HttpMethod.GET, "/api/v1/**").hasAnyRole("GUEST","ADMIN")
				.requestMatchers(HttpMethod.POST, "/api/v1/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.PUT, "/api/v1/**").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/api/v1/**").hasRole("ADMIN")
				.requestMatchers("/all**").permitAll()
				.anyRequest()
				.authenticated();
				;
			
		});
		
		
		

		httpSecurity.formLogin(form -> {
			form.loginPage("/client-login");
			form.usernameParameter("username");
			form.passwordParameter("userpassword");
			form.loginProcessingUrl("/client-login-process");
			form.successForwardUrl("/success"); //- forwards (Post Request)
			//form.defaultSuccessUrl("/success", true); - redirects (Get Request)

		});//Customizer.withDefaults()

		//httpSecurity.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/client-login"));

		httpSecurity.logout(logout -> logout.logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET")) // Allow GET logout
				.logoutSuccessUrl("/client-login?logout"));

		httpSecurity.httpBasic(Customizer.withDefaults());
		
		httpSecurity.httpBasic(basic ->  basic.authenticationEntryPoint(customAuthenticationEntryPoint));
//		httpSecurity.exceptionHandling(ex -> ex.authenticationEntryPoint(customAuthenticationEntryPoint));

		return httpSecurity.build();
	}

}
