package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.client.EnableOAuth2Sso;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
@EnableOAuth2Sso
public class AppSecurityConfig  {
	
	@Autowired
	private UserDetailsService userDetailsService;

//       //basic model of creating a user with id and password 
//	    @Bean
//	    public UserDetailsService userDetailsService() {
//	        UserDetails user = User.withUsername("nazi")
//	                .password(passwordEncoder().encode("1234"))
//	                .roles("USER")
//	                .build();
//	        return new InMemoryUserDetailsManager(user);
//	    }
//	  
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }

	    //tofetch from db 
	    // to save encrypted password use Bcrypt one also u can save online browserling bcrypt password generator to store in db
		// in db id nasreen pw:abcd
	    @Bean
	    public AuthenticationProvider authProvider() {
	    	DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
	    	provider.setUserDetailsService(userDetailsService);
	    	//provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); // no encrytption
	    	provider.setPasswordEncoder(new BCryptPasswordEncoder());
			return provider;
	    }
	    
	//for using oauth2
//	    protected void configure(HttpSecurity http) throws Exception {
//	    	http
//	    		.csrf().disable()
//	    		.authorizeRequests().requestMatchers("/login").permitAll()
//	    		.anyRequest().authenticated()
//	    		.and().httpBasic();
//	    }

}

	
