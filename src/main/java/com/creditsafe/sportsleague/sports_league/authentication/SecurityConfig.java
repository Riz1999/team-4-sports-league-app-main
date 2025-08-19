package com.creditsafe.sportsleague.sports_league.authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final AuthenticationFailureHandler authenticationFailureHandler;
    private final AuthenticationSuccessHandler authenticationSuccessHandler;

    public SecurityConfig(AuthenticationSuccessHandler authenticationSuccessHandler,AuthenticationFailureHandler authenticationFailureHandler) {
        this.authenticationSuccessHandler = authenticationSuccessHandler;
        this.authenticationFailureHandler = authenticationFailureHandler;
    }


    @Autowired
    private DataSource dataSource;
    // URL patterns list which are whitelisted for static resources and stylesheets.
    public static final String[] STYLESHEET_WHITELIST = { "/player/stylesheet/**","/profile/stylesheet/**","/admin/stylesheet/**","/rankings/**" ,"/navbarjs/**","/navbarcss/**", "/index/**","/images/**","/fixture/**","/authentication/**","/bannercss/**", "/bannerjs/**","/feedbackjs/**","/sounds/**", "/gallery/stylesheet/**","/contactUsCss/**","/contactUsjs/**","/gameRulescss/**"};
    // URL patterns list which are used for standard pages and actions that do not demand permission.
    public static final String[] ENDPOINTS_WHITELIST = { "/player/**" , "/home", "/rankings", "/fixture","/auth" ,"/register", "/feedbacks", "/feedbacks/new", "/feedbacks/save","/feedbacks/delete","/gallery", "/gallery/upload","/rules","/contact-us","/contact-us/api/submit","/delete/**","/resolve/**","/contact-us/api/messages", "/contact-us/api/about","/rules"};
    // URL patterns list which are whitelisted for user-related actions and pages.
    public static final String[] USER_ENDPOINTS_WHITELIST = { "/profile" ,"/profile/removeSport", "/profile/joinSport","/profile/updateFixture", "/gallery/upload"};
    // URL patterns list which are whitelisted that refers admin actions and pages.
    public static final String[] ADMIN_ENDPOINTS_WHITELIST = { "/admin/dashboard","/admin/editGame","/admin/updateGame","/admin/deleteFeedback/**","/admin/approveFeedback/**" ,"/admin/unapproveFeedback/**"};

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http .authorizeHttpRequests(request -> request
                        .requestMatchers("/auth/register").permitAll()
                        .requestMatchers(STYLESHEET_WHITELIST).permitAll()
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .requestMatchers(USER_ENDPOINTS_WHITELIST).hasRole("USER")
                        .requestMatchers(ADMIN_ENDPOINTS_WHITELIST).hasRole("ADMIN")
                        .anyRequest().hasRole("ADMIN"))
                .csrf(csrf -> csrf.disable() )
                .formLogin(form -> form.loginPage("/auth").permitAll()
                        .successHandler(authenticationSuccessHandler)
                        .failureHandler(authenticationFailureHandler)
                        .loginProcessingUrl("/auth/login")
                        .usernameParameter("email"))
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/home")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService() {
        JdbcDaoImpl jdbcUserDetails = new JdbcDaoImpl();
        jdbcUserDetails.setDataSource(dataSource);
        jdbcUserDetails.setUsersByUsernameQuery("select email, password, enabled from users where email=?");
        jdbcUserDetails.setAuthoritiesByUsernameQuery("select email, authority from user_authorities where email=?");
        return jdbcUserDetails;
    }
}
