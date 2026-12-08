package erp;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@RestController
@RequestMapping("/api/admin/authorizations")
public class FacultyAuthorizationApi {
 private final UserRepository users;
 public FacultyAuthorizationApi(UserRepository users){this.users=users;}
 public record Request(String email) {}
 @GetMapping public List<User> list(){return users.findAll().stream().filter(u->"USER".equals(u.role)).sorted(Comparator.comparing(u->u.email)).toList();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public User authorize(@RequestBody Request request){
  String email=request.email()==null?"":request.email().trim().toLowerCase(Locale.ROOT);
  if(email.length()>255 || !email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Enter a valid Google email address");
  if(users.findByEmailIgnoreCase(email).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Account already authorized");
  User user=new User();user.email=email;user.role="USER";return users.saveAndFlush(user);
 }
 @DeleteMapping("/{id}") @Transactional
 public Map<String,String> revoke(@PathVariable Long id){
  User user=users.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));
  if(!"USER".equals(user.role)) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Cannot revoke an administrator");
  users.delete(user);return Map.of("message","Faculty access revoked");
 }
}
