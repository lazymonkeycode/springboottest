

@RestController
@RequestMapping("/api/usuarios")
public class    AuthController {
    
    
    
    @PostMapping("/login")
    public String crearUsuario(@RequestBody UsuarioDTO usuario) {
        // Aquí procesas el objeto recibido en JSON
        return "Usuario " + usuario.getNombre() + " creado";
    }
    @PostMapping("/register")
    public String register(@RequestBody UsuarioDTO usuario) {
        // Aquí procesas el objeto recibido en JSON
        return "Usuario " + usuario.getNombre() + " creado";
    }

    @GetMapping("/usuarios/{id}/json")
public UsuarioDTO getUsuario(@PathVariable String id) {
    UsuarioDTO usuario = new UsuarioDTO();
    usuario.setId(id);
    usuario.setNombre("Juan");
    return usuario;
}
    /* @PostMapping("/usuarios")
    public String crearUsuario(@RequestBody UsuarioDTO usuario) {
        // Aquí procesas el objeto recibido en JSON
        return "Usuario " + usuario.getNombre() + " creado";
    }
    @PostMapping("/usuarios")
    public String crearUsuario(@RequestBody UsuarioDTO usuario) {
        // Aquí procesas el objeto recibido en JSON
        return "Usuario " + usuario.getNombre() + " creado";
    }
    @PostMapping("/usuarios")
    public String crearUsuario(@RequestBody UsuarioDTO usuario) {
        // Aquí procesas el objeto recibido en JSON
        return "Usuario " + usuario.getNombre() + " creado";
    } */
}




