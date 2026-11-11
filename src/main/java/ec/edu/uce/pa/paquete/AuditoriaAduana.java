package ec.edu.uce.pa.paquete;

import jakarta.inject.Singleton;

@Singleton
public class AuditoriaAduana {
    public void registrarPaquete(String codRastreo, double peso) {
        System.out.println("Registrando paquete en la base de datos de la aduana");
        System.out.println("Codigo Rastreo:" + codRastreo);
        System.out.println("Peso:" + peso);
        System.out.println("Paquete registrado exitosamente");
    }
}
