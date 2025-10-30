package ru.kudryavtseva.lr8.LR_08.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher; // устарело



@Configuration
@EnableWebSecurity
public class WebSecuriryConfig {


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
http.csrf().disable()
        .authoizeRequests()
        .antMatchers("/register/**").permitAll()
        .antMatchers("/index/**").permitAll()
        .antMatchers("/users/**").hasRole("ADMIN")
                .and()
        .formLogin(
                form -> form
        .loginPage("/login")
        .loginProsessingUrl("/login")
        .deafaultSussessUrl("/users")
        .printAll()
        ).logout(
             logout -> logout
                     .logoutRequestMatcher(new AntPathRequestMatcher("logout"))
                .permitAll()
        );
return http.build();
    }
}
