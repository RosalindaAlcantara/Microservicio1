package mx.areas.microservicio.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import mx.areas.microservicio.core.IGestorAreas;
import mx.areas.microservicio.entidades.AreaPersona;

@RestController
public class ApiController {
	@Autowired
	private IGestorAreas gestorAreas;
	
	@GetMapping(path = "/areas/{numPersona}", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<AreaPersona> getAreas(@PathVariable int numPersona){
		return this.gestorAreas.getAreasInteresXpersona(numPersona);
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorFormato> manejarErrores(
			MethodArgumentTypeMismatchException matmex){
		ErrorFormato err = ErrorFormato.crearErrorFormatoURI("Invocación con argumentos erróneos", 
				                                              matmex.getMessage());
		return new ResponseEntity<ErrorFormato>(err,HttpStatus.NOT_ACCEPTABLE);
		
	}

}
