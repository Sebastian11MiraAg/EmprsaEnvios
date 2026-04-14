package logica;

import java.util.ArrayList;
import modelo.*;

public class EmpresaEnvios implements GestionEnvios {

    private ArrayList<Envio> envios = new ArrayList<>();

    @Override
    public void agregarEnvio(Envio e) {
        envios.add(e);
    }

    @Override
    public void eliminarEnvio(String codigo) {
        for (int i = 0; i < envios.size(); i++) {
            if (envios.get(i).getCodigo().equals(codigo)) {
                envios.remove(i);
                break;
            }
        }
    }

    @Override
    public String mostrarEnvios() {

        String resultado = "";

        for (Envio e : envios) {
            resultado += e.mostrar() + "\n";
        }

        return resultado;
    }
}