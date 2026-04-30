package com.vn.Gearvn.config;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.repository.UserRepository;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private UserRepository userRepository;
	
	@Bean
	public BCryptPasswordEncoder getPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		return username -> {
			try {
                Users users = userRepository.findByUsername(username);
                if (users == null) throw new UsernameNotFoundException("Tài khoản không tồn tại!");
                System.out.println(username);

                String password = users.getPassword();
                System.out.println(password);

                String[] roles = users.getAuthorities().stream()
                        .map(authority -> authority.getRoles().getName())
                        .toArray(String[]::new);
                
                users.getAuthorities().forEach(a -> System.out.println(a.getRoles().getName()));

                return User.withUsername(username)
                        .password(password)
                        .authorities(roles)
                        .build();
            } catch (NoSuchElementException e) {
                throw new UsernameNotFoundException(username + " not found!");
            }
		};
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, CustomAuthenticationSuccessHandler successHandler) throws Exception {
		http.csrf(csrf -> csrf.disable())
			.cors(cors -> cors.disable());
		
		http.authorizeHttpRequests(authorize -> 
				authorize
					.requestMatchers("/gearvn/admin/**").hasRole("ADMIN") 
					.requestMatchers("/gearvn/cart/**", "/gearvn/orders/**", "/gearvn/order-detail/**").hasRole("CLIENT")
					.anyRequest().permitAll()
		);
		
		http.formLogin(login -> 
				login
					.loginPage("/gearvn/sign-in/")
					.loginProcessingUrl("/gearvn/sign-in")
					.successHandler(successHandler)
                    .failureUrl("/gearvn/sign-in/fail")
                    .usernameParameter("username")
                    .passwordParameter("password")
		);
		
		http.exceptionHandling(handling ->
		        handling
		                .accessDeniedHandler((request, response, accessDeniedException) -> {
		                    response.sendRedirect("/gearvn/sign-in/unauthoried");
		                })
		);
		
		http.rememberMe(remember ->
		        remember
		                .tokenValiditySeconds(86400)
		);

		http.logout(logout ->
		        logout
		                .logoutUrl("/gearvn/sign-out")
		                .logoutSuccessUrl("/gearvn/sign-out/success")
		                .invalidateHttpSession(true)
		                .deleteCookies("JSESSIONID")
		);
		
		return http.build();
	}
} 
