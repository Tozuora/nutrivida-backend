package cl.nutrivida.security;
import cl.nutrivida.repo.UsuarioRepository;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;
@Component public class JwtFilter extends OncePerRequestFilter {
 private final JwtService jwt; private final UsuarioRepository users;
 public JwtFilter(JwtService jwt, UsuarioRepository users){this.jwt=jwt;this.users=users;}
 @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
  String auth=req.getHeader("Authorization");
  if(auth!=null && auth.startsWith("Bearer ")){
   try {Claims claims=jwt.verify(auth.substring(7));users.findByCorreo(claims.getSubject()).ifPresent(u->{
    var token=new UsernamePasswordAuthenticationToken(u.correo,null,List.of(new SimpleGrantedAuthority("ROLE_"+u.rol)));
    SecurityContextHolder.getContext().setAuthentication(token);
   });}catch(Exception ignored){SecurityContextHolder.clearContext();}
  }
  chain.doFilter(req,res);
 }
}
