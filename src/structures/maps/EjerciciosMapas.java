package structures.maps;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EjerciciosMapas {

    public Map<Integer, Integer> contarDuplicados(List<Integer> list) {
        Map<Integer, Integer> conteo = new HashMap<>();
        for (Integer num : list) {
            // num es el key, y el default es comienza contador
            conteo.put(num, conteo.getOrDefault(num, 0) + 1);
        }
        return conteo;
    }

    public int primerElementoNoRepetido(List<Integer> list) {
        Map<Integer, Integer> conteo = new LinkedHashMap<>();
        for (Integer num : list) {
            conteo.put(num, conteo.getOrDefault(num, 0) + 1);
        }

        for (Integer num : list) {
            if (conteo.get(num) == 1) {
                return num;
            }
        }

        return -1;

    }

    public void rankingJugadores(Map<String, Integer> jugadores) {

        Map<String, Integer> maximos = new HashMap<>();

        // Mantener solo el mayor puntaje por jugador
        for (Map.Entry<String, Integer> entry : jugadores.entrySet()) {
            String nombre = entry.getKey();
            Integer puntaje = entry.getValue();
            maximos.put(nombre, Math.max(puntaje, maximos.getOrDefault(nombre, 0)));
        }

        // Imprimir ranking descendente SIN listas: seleccionar el máximo y eliminar
        while (!maximos.isEmpty()) {
            String mejorJugador = null;
            int mejorPuntaje = -1;

            for (Map.Entry<String, Integer> entry : maximos.entrySet()) {
                if (entry.getValue() > mejorPuntaje) {
                    mejorPuntaje = entry.getValue();
                    mejorJugador = entry.getKey();
                }
            }

            System.out.println(mejorJugador + " -> " + mejorPuntaje);
            maximos.remove(mejorJugador);
        }
    }

}
