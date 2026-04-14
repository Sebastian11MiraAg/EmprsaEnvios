package logica;

import modelo.Envio;

public interface GestionEnvios {

    void agregarEnvio(Envio e);
    void eliminarEnvio(String codigo);
    String mostrarEnvios();
}