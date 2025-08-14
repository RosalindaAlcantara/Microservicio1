package mx.areas.microservicio.servicios;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import mx.areas.microservicio.core.IGestorAreas;
import mx.areas.microservicio.entidades.AreaPersona;

@Service
public class GestorAreas implements IGestorAreas {
	private static Map<Integer,AreaPersona> mapAreasInteres = crearAreasInteres();
	
	public List<AreaPersona> getAreasInteresXpersona(int numPersona){
		return mapAreasInteres.values()
				           .stream()
				           .filter(v -> v.getNumPersona() == numPersona)
				           .collect(Collectors.toList());
	}

	private static Map<Integer, AreaPersona> crearAreasInteres() {
		Map<Integer,AreaPersona> mAreasInteres = new HashMap<>();
		mAreasInteres.put(1,new AreaPersona("Software","Desarrollo de Software",1,1));
		mAreasInteres.put(2,new AreaPersona("Hardware","Mantenimiento de Hardware",1,2));
		mAreasInteres.put(3,new AreaPersona("Diseño","Desarrollo páginas web",1,3));
		mAreasInteres.put(4,new AreaPersona("Cocina","Preparar alimentos",1,4));
		mAreasInteres.put(5,new AreaPersona("Inglés","Aprender inglés",2,5));
		mAreasInteres.put(6,new AreaPersona("Alemán","Aprender alemán",2,6));
		mAreasInteres.put(7,new AreaPersona("Francés","Aprender francés",2,7));
		mAreasInteres.put(8,new AreaPersona("Ortografía","Mejorar ortografía",2,8));
		return mAreasInteres;
	}
}
