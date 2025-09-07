package com.spring_app.Tienda.Seguridad;


import com.spring_app.Tienda.Servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SeguridadWeb {
    @Autowired
    UsuarioServicio usuarioServicio;

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) throws  Exception {
        http
                .authorizeRequests()
                .requestMatchers("/css/*", "/js/*", "/img/*", "/**")
                .permitAll()
                )
        .formLogin(formLogin ->
                formLogin
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParamete("password")
                        .defaultSuccesUrl("/inicio")
                        .permitAll()
        )
                .logout(logout ->
                        logout,logoutUrl("/logout")
                        .logoutSuccesUrl("/login")
                        .permitAll()
                );
        return http.build();
    }

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception{
        auth.userDetailsService(usuarioServicio)
                .passwordEncoder(new BCryptPasswordEncoder());
    }
}
