package com.mqnic.prototype8.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        // 사용자 계정 설정
        UserDetails user = User.withUsername("myUser")  // 사용자명
                .password("{noop}myPassword") // 비밀번호 (noop = 암호화 없음)
                .roles("USER")  // 역할 설정
                .build();

        UserDetails admin1 = User.withUsername("admin")
                .password("{noop}admin")
                .roles("ADMIN")
                .build();

        UserDetails admin2 = User.withUsername("adminUser")
                .password("{noop}adminPassword")
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin1, admin2);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, CookieAuthFilter cookieAuthFilter) throws Exception {
        return http
                .csrf().disable()
                .authorizeHttpRequests(auth -> auth
                        .antMatchers("/h2-console/**").permitAll() // H2 Console 허용
                        .antMatchers("/login").permitAll() // 로그인 페이지 허용
                        .antMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll() // 정적 리소스 허용
                        .anyRequest().authenticated() // 그 외 요청은 인증 필요
                )
                .headers()
                .frameOptions().disable()
                .and()
                .formLogin() // 기본 로그인 폼 사용
                .loginPage("/login") // 로그인 페이지 설정
                .and()
                .addFilterBefore(cookieAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED) // 로그인 시에만 세션 생성
                .and()
                .logout()
                .invalidateHttpSession(true)  // 세션 무효화
                .clearAuthentication(true)    // 인증 정보 제거
                .deleteCookies("JSESSIONID")  // JSESSIONID 쿠키 삭제
                .logoutSuccessUrl("/login?logout")  // 로그아웃 성공 후 리다이렉션 URL 설정
                .and()
                .build();
    }
}

