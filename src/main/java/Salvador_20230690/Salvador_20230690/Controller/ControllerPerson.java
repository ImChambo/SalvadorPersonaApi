package Salvador_20230690.Salvador_20230690.Controller;

import Salvador_20230690.Salvador_20230690.DTO.DTOPerson;
import Salvador_20230690.Salvador_20230690.Services.ServicePerson;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/ApiPerson")
public class ControllerPerson {

    @Autowired
    ServicePerson service;

    @GetMapping("/GetPerson")
    public List<DTOPerson>ObtenerDatos(){
        return service.ObtenerPersons();
    }

    @PostMapping("/IngresarPersons")
    public ResponseEntity<?>nuevaPerson(@Valid @RequestBody DTOPerson json, HttpServletRequest request){

        try {
            DTOPerson respuesta = service.InsertarPersons(json);
            if (respuesta == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "Status","Inserccion Fallida",
                        "ErrorType","Validacion Error",
                        "Message","La persona no fue registrada"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "Status","Succes"
                    ,"data",respuesta
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "Status","Error","Message","Error al registrar",
                    "Detail", e.getMessage()
            ));
        }
    }

    @PutMapping("/EditarPerson/{id}")
    public ResponseEntity<?>ModificarPerasons(@PathVariable Long id, @Valid @RequestBody DTOPerson json, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String , String> Errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    Errores.put(error.getField(),error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(Errores);
        }
        try {
            DTOPerson dto = service.ActualizarPerson(id,json);
            return ResponseEntity.ok(dto);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "Error","Datos Duplicados",
                    "Campo", e.getMessage()
            ));
        }
    }

    @DeleteMapping("/EliminarPerson/{id}")
    public ResponseEntity<?>EliminarPerson(@PathVariable Long id){
        try {
            if (!service.EliminarPerson(id)){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).header("Mensaje de error",
                        "Persona no encontrada").body(Map.of(
                                "Error","Not Found","Mensaje",
                        "El provedor no fue encontrado" , "Timestamp", Instant.now().toString()));
            }
            return ResponseEntity.ok().body(Map.of(
                    "Status","Proceso Completo",
                    "Message","Persona eliminada"
            ));
        }catch (Exception e){
            return ResponseEntity.internalServerError().body(Map.of(
                    "Status", "Error",
                    "Message","Error al eliminar",
                    "Detail", e.getMessage()
            ));

        }
    }

    @GetMapping("/BuscarPersona")
    public ResponseEntity<?> buscarPersona(@RequestParam String nombre) {
        try {
            List<DTOPerson> personasEncontradas = service.buscarPersonasPorNombre(nombre);

            if (personasEncontradas.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", "Not Found",
                        "message", "No se encontraron personas con el nombre: " + nombre
                ));
            }

            return ResponseEntity.ok(Map.of(
                    "status", "Success",
                    "data", personasEncontradas
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "Error",
                    "message", "Ocurrió un error al buscar personas.",
                    "detail", e.getMessage()
            ));
        }
    }

}
