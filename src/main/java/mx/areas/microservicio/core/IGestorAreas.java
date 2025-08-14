package mx.areas.microservicio.core;

import java.util.List;

import mx.areas.microservicio.entidades.AreaPersona;

public interface IGestorAreas {
	List<AreaPersona> getAreasInteresXpersona(int numPersona);
}
