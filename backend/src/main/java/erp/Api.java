package erp;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import org.springframework.security.core.Authentication; import org.springframework.security.web.csrf.CsrfToken; import org.springframework.web.multipart.MultipartFile; import org.springframework.core.io.FileSystemResource; import jakarta.validation.Valid;
@RestController @RequestMapping("/api") public class Api {
 private final FacultyService service; public Api(FacultyService service){this.service=service;}
 @GetMapping("/auth/me") public Object auth(Authentication a,CsrfToken t){return Map.of("email",a.getName(),"role",a.getAuthorities().iterator().next().getAuthority(),"csrf",t.getToken());}
 @GetMapping("/departments") public Object departments(){return service.departments();}
 @GetMapping("/courses") public Object courses(){return service.courses();}
 @PostMapping("/departments") public Object department(@RequestBody Department d){return service.addDepartment(d);}
 @PostMapping("/courses") public Object course(@RequestBody Course c){return service.addCourse(c);}
 @GetMapping("/faculty/me") public Object me(Authentication a){return service.me(a.getName());}
 @PostMapping(value="/faculty/register",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) public Object register(Authentication a,@Valid @RequestPart("data") FacultyService.Registration r,@RequestPart("photo") MultipartFile photo){return service.register(a.getName(),r,photo);}
 @PutMapping(value="/faculty/me",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) public Object update(Authentication a,@Valid @RequestPart("data") FacultyService.Profile r,@RequestPart(value="photo",required=false) MultipartFile photo){return service.update(a.getName(),r,photo);}
 @PostMapping("/faculty/me/courses") public Object add(Authentication a,@Valid @RequestBody FacultyService.Slot r){return service.declare(a.getName(),r,null);}
 @PutMapping("/faculty/me/courses/{id}") public Object edit(Authentication a,@PathVariable Long id,@Valid @RequestBody FacultyService.Slot r){return service.declare(a.getName(),r,id);}
 @DeleteMapping("/faculty/me/courses/{id}") public Object delete(Authentication a,@PathVariable Long id){service.delete(a.getName(),id);return Map.of("message","Removed");}
 @GetMapping("/admin/faculty") public Object all(){return service.all();}
 @GetMapping("/admin/faculty/{id}") public Object detail(@PathVariable Long id){return service.detail(id);}
 @GetMapping("/faculty/me/photo") public ResponseEntity<?> myPhoto(Authentication a){return image(service.photo(a.getName(),null));}
 @GetMapping("/admin/faculty/{id}/photo") public ResponseEntity<?> photo(Authentication a,@PathVariable Long id){return image(service.photo(a.getName(),id));}
 private ResponseEntity<?> image(java.nio.file.Path p){var f=new FileSystemResource(p);if(!f.exists())throw FacultyService.error(HttpStatus.NOT_FOUND,"Photo not found");return ResponseEntity.ok().contentType(p.toString().endsWith(".png")?MediaType.IMAGE_PNG:MediaType.IMAGE_JPEG).body(f);}
}