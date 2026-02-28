public class CostePersonal {
   static float costeDelPersonal(Trabajador[] trabajadores) {
		float costeFinal = 0;
        final int precio_horas_extra=20;
		Trabajador trabajador;
		for (Trabajador trabajador : trabajadores) {
			costeFinal +=trabajador.getNomina();
			if(noEsJefe(trabajador)) {
            costeFinal+=trabajador.getHorasExtra() * precio_horas_extra;
            }
		}
		return costeFinal;
	}

    private static boolean noEsJefe  (Trabajador t) {
        return t.getTipoTrabajador() != Trabajador.DIRECTOR && 
        t.getTipoTrabajador () !=Trabajador.SUBDIRECTOR;
    }
    
}
