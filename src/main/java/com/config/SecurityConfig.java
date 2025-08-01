package com.config;

import com.AcademixApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig 
{

    private final AcademixApplication academixApplication;

    SecurityConfig(AcademixApplication academixApplication) {
        this.academixApplication = academixApplication;
    }
	@Bean
	public InMemoryUserDetailsManager userDetailService(PasswordEncoder encoder)
	{
		return new InMemoryUserDetailsManager
			(
				User.withUsername("admin")
					.password(encoder.encode("admin123"))
					.roles("ADMIN")
					.build()
			);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
	{
		http
			.authorizeHttpRequests( auth -> auth
					.requestMatchers("/","/student/**","/uploads/**").permitAll()
					.requestMatchers("/admin/**").hasRole("ADMIN")
					.anyRequest().authenticated()
					)
			
			.formLogin(form -> form
					.permitAll()					
					)
			.logout(logout -> logout
					.logoutSuccessUrl("/student/courses")
					.permitAll()
					)
			.csrf(csrf -> csrf.disable());
		
		return http.build();
	}
	
}
