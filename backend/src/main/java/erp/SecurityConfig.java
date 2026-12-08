package erp;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.*;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;
@Configuration public class SecurityConfig {
 @Bean SecurityFilterChain security(HttpSecurity http,UserRepository users) throws Exception {
  return http.addFilterBefore(new org.springframework.web.filter.OncePerRequestFilter() {
   @Override protected void doFilterInternal(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse res, jakarta.servlet.FilterChain chain) throws jakarta.servlet.ServletException, java.io.IOException {
    var a=org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
    if(a!=null && a.getPrincipal() instanceof org.springframework.security.oauth2.core.oidc.user.OidcUser p){
     var account=users.findByEmailIgnoreCase(p.getEmail());
     if(account.isEmpty() || !a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_"+account.get().role))){
      new org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler().logout(req,res,a);
      if(req.getServletPath().startsWith("/api/")){res.setStatus(403);res.setContentType("application/json");res.getWriter().write("{\"message\":\"Account authorization revoked. Sign in again.\"}");}else res.sendRedirect("/?loginError=1");
      return;
     }
    }
    chain.doFilter(req,res);
   }
  },org.springframework.security.web.access.intercept.AuthorizationFilter.class).authorizeHttpRequests(a->a.requestMatchers("/","/index.html","/assets/**","/error","/oauth2/**","/login/**").permitAll().requestMatchers("/api/admin/**").hasRole("ADMIN").requestMatchers("/api/faculty/**").hasRole("USER").requestMatchers(org.springframework.http.HttpMethod.POST,"/api/departments","/api/courses").hasRole("ADMIN").anyRequest().authenticated())
          .csrf(c -> c
                  .csrfTokenRepository(
                          CookieCsrfTokenRepository.withHttpOnlyFalse()
                  )
                  .csrfTokenRequestHandler(
                          new CsrfTokenRequestAttributeHandler()
                  )
          )
  .exceptionHandling(e->e.defaultAuthenticationEntryPointFor((req,res,ex)->res.sendError(401),new org.springframework.security.web.util.matcher.AntPathRequestMatcher("/api/**")))
  .oauth2Login(o->o.defaultSuccessUrl("/",true).failureUrl("/?loginError=1").userInfoEndpoint(u->u.oidcUserService(req->{var p=new OidcUserService().loadUser(req); if(!Boolean.TRUE.equals(p.getEmailVerified())) throw new OAuth2AuthenticationException(new OAuth2Error("unverified_email")); var user=users.findByEmailIgnoreCase(p.getEmail()).orElseThrow(()->new OAuth2AuthenticationException(new OAuth2Error("not_registered"))); if(!List.of("ADMIN","USER").contains(user.role)) throw new OAuth2AuthenticationException(new OAuth2Error("not_registered")); return new DefaultOidcUser(List.of(new SimpleGrantedAuthority("ROLE_"+user.role)),p.getIdToken(),p.getUserInfo(),"email");}))).build();
 }
}
