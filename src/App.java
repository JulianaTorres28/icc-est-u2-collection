import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import controller.MaquinasController;
import models.Maquina;
import models.Node;
import models.Person;
import structures.maps.EjerciciosMapas;
import structures.maps.Maps;
import structures.sets.Sets;

public class App {
    public static void main(String[] args) throws Exception {

        // Sets setsClase = new Sets();
        // Set<String> hashSet = setsClase.construirHashSet();
        // System.out.println(hashSet);
        // System.out.println(hashSet.size());
        // System.out.println(hashSet.contains("A"));
        // System.out.println("A".hashCode());//Para saber el ascii
        // System.out.println(Integer.hashCode(10));//Saber el hash de un int

        // String a1 = "A";
        // String a2 = "A";
        // System.out.println(a1.hashCode());
        // System.out.println(a2.hashCode());
        // System.out.println(a1.equals(a2));
        // System.out.println(a1 == a2);

        // El valor de a1 y n1 es != ya que al ser String tiene sobreescrito el valor
        // En cambio en el node este valor varia por no estar sobreescrito
        // Node<String> n1 = new Node<>("A");
        // Node<String> n2 = new Node<>("A");
        // System.out.println(n1.hashCode());//Posicion de memoria
        // System.out.println(n2.hashCode());
        // //El valor es 96 ya que en el override es el prime(31) * 1 + value(65), valor
        // de "A"
        // System.out.println(n1.hashCode() == n2.hashCode());

        // Set<String> linkedHashSet = setsClase.construirLinkedHashSet();
        // System.out.println(linkedHashSet);

        // Set<String> treeSet = setsClase.construirTreeSet();
        // System.out.println(treeSet);

        // Set<String> treeSetComparador = setsClase.construirTreeSetConComparador();
        // System.out.println(treeSetComparador);

        // //Cuando se compara y p1>p2 el numero saldra positivo
        // //Cuando son iguales es 0
        // Set<Person> treePersonas = setsClase.personsTreeSet();
        // System.out.println(treePersonas);

        // runMaquina();
        // runMaps();

        runEjercicios();
    }

    private static void runEjercicios() {
        System.out.println("===Ejercicio 1===");
        EjerciciosMapas ejercicios = new EjerciciosMapas();
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
                21, 22, 23, 24, 25, 26, 27, 28, 29, 30,
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                11, 12, 13, 14, 15, 16, 17, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 18, 19, 20,
                11, 12, 13, 14, 15, 16, 17, 18, 19, 20);

        Map<Integer, Integer> resultado = ejercicios.contarDuplicados(list);
        System.out.println(resultado);

        System.out.println("===Ejercicio 2===");
        List<Integer> listEjer2 = Arrays.asList(
                4, 5, 1, 2, 5, 4, 3, 2, 1, 6,
                7, 3, 8, 9, 6, 7, 10);
        Integer resultadoEjer2 = ejercicios.primerElementoNoRepetido(listEjer2);
        System.out.println(resultadoEjer2);

        System.out.println("===Ejercicio 3===");
        Map<String, Integer> jugadores = new HashMap<>();

        jugadores.merge("Ana", 80, Math::max);
        jugadores.merge("Luis", 90, Math::max);
        jugadores.merge("Carlos", 70, Math::max);
        jugadores.merge("Ana", 85, Math::max);
        jugadores.merge("Sofia", 95, Math::max);
        jugadores.merge("Luis", 88, Math::max);
        jugadores.merge("Pedro", 60, Math::max);
        jugadores.merge("Maria", 75, Math::max);

        jugadores.put("Maria", 75);
        ejercicios.rankingJugadores(jugadores);
    }

    private static void runMaps() {
        Maps maps = new Maps();
        Map<String, Integer> hashMap = maps.construitHashMap();
        System.out.println(hashMap);

        Map<String, Integer> linkedHashMap = maps.contruirLinkedHashMap();
        System.out.println(linkedHashMap);

        Map<String, Integer> treeMap = maps.construirTreeMap();
        System.out.println(treeMap);

        Map<Person, Integer> treeMapPerson = maps.contruirTreeMapPersons();
        System.err.println(treeMapPerson);
        maps.printFilter(treeMapPerson);

        Map<Integer, Person> treeMapPersonReves = maps.contruirTreeMapPersonsReves();
        System.err.println(treeMapPersonReves);

        Map<Integer, Person> treeMapPersonObj = maps.contruirTreeMapPersonsObj();
        System.err.println(treeMapPersonObj);
    }

    private static void runMaquina() {
        List<Maquina> maquinas = crearMaquinas();
        MaquinasController controller = new MaquinasController();
        Set<Maquina> maquina0 = controller.ordenarPorSubRed(maquinas);
        for (Maquina maquina : maquina0) {
            System.out.println(maquina.getSubRed() + " - " + maquina.getNombre());
        }
        System.out.println(maquina0.size());
    }

    static List<Maquina> crearMaquinas() {

        List<Maquina> maquinas = Arrays.asList(
                new Maquina("Controlador20", "155.25.220.238", Arrays.asList(21, 30, 29, 16)),
                new Maquina("DB3", "172.144.210.32", Arrays.asList(4, 29, 16, 6, 2)),
                new Maquina("Nodo20", "107.227.99.52", Arrays.asList(13, 29, 16, 19, 21)),
                new Maquina("Web9", "152.151.220.228", Arrays.asList(6, 14, 20, 28)),
                new Maquina("Nodo1", "79.81.250.200", Arrays.asList(3, 21, 29, 2, 10)),
                new Maquina("Proxy9", "118.100.50.194", Arrays.asList(10, 21, 9)),
                new Maquina("Servidor19", "156.194.75.201", Arrays.asList(2, 12, 6, 21)),
                new Maquina("Cache13", "63.124.90.218", Arrays.asList(2, 7, 18)),
                new Maquina("Nodo18", "45.75.99.209", Arrays.asList(24, 25, 3, 19, 9)),
                new Maquina("Cache19", "170.18.150.40", Arrays.asList(10, 23, 3, 17)),
                new Maquina("Servidor5", "179.88.180.199", Arrays.asList(26, 1, 18, 10, 24)),
                new Maquina("Nodo1", "46.127.150.235", Arrays.asList(9, 8, 27, 30)),
                new Maquina("Cliente16", "61.181.150.223", Arrays.asList(23, 14, 30)),
                new Maquina("Cache5", "55.157.250.217", Arrays.asList(3, 10, 18)),
                new Maquina("Servidor6", "90.81.220.74", Arrays.asList(29, 5, 2)),
                new Maquina("Backup4", "109.136.180.44", Arrays.asList(21, 17, 7, 12, 14)),
                new Maquina("Cache11", "10.57.220.239", Arrays.asList(3, 6, 23)),
                new Maquina("Nodo7", "39.239.100.167", Arrays.asList(21, 16, 4, 15)),
                new Maquina("Controlador15", "189.71.210.192", Arrays.asList(13, 25, 6, 3)),
                new Maquina("Nodo1", "144.171.100.184", Arrays.asList(15, 20, 4, 18)),
                new Maquina("Servidor14", "157.163.120.234", Arrays.asList(20, 16, 17, 5)),
                new Maquina("Backup2", "32.60.200.93", Arrays.asList(5, 8, 26, 4, 13)),
                new Maquina("Web1", "109.145.50.136", Arrays.asList(9, 17, 1, 11, 4)),
                new Maquina("Gateway2", "162.106.99.202", Arrays.asList(3, 13, 19, 8, 14)),
                new Maquina("Controlador13", "107.96.75.65", Arrays.asList(19, 9, 16, 18, 17)),
                new Maquina("DB6", "60.161.240.214", Arrays.asList(14, 6, 26, 13, 10)),
                new Maquina("Cliente1", "125.206.50.228", Arrays.asList(18, 15, 3, 17)),
                new Maquina("Cliente20", "107.1.150.55", Arrays.asList(6, 18, 4)),
                new Maquina("Cache14", "116.240.150.64", Arrays.asList(22, 26, 4, 13)),
                new Maquina("DB20", "98.241.90.82", Arrays.asList(9, 26, 15, 25, 16)),
                new Maquina("Gateway9", "139.10.250.20", Arrays.asList(21, 30, 18)),
                new Maquina("Backup7", "131.161.150.103", Arrays.asList(29, 12, 5)),
                new Maquina("Proxy1", "146.34.200.73", Arrays.asList(10, 8, 20)),
                new Maquina("Servidor14", "16.124.50.184", Arrays.asList(6, 4, 15, 25)),
                new Maquina("Nodo19", "174.178.180.27", Arrays.asList(10, 14, 25, 30, 18)),
                new Maquina("Web17", "22.193.180.36", Arrays.asList(24, 12, 21, 6)),
                new Maquina("Web10", "93.39.210.164", Arrays.asList(15, 23, 27, 26)),
                new Maquina("Cache11", "131.127.250.68", Arrays.asList(24, 11, 1, 26, 28)),
                new Maquina("Cliente2", "138.96.75.97", Arrays.asList(15, 23, 4, 7)),
                new Maquina("Gateway13", "50.88.75.47", Arrays.asList(5, 27, 30, 2)),
                new Maquina("Proxy14", "110.209.90.236", Arrays.asList(30, 18, 7)),
                new Maquina("Servidor18", "11.15.120.159", Arrays.asList(28, 26, 4, 29, 23)),
                new Maquina("Controlador9", "175.187.220.68", Arrays.asList(13, 14, 16, 9)),
                new Maquina("Web12", "166.129.75.84", Arrays.asList(6, 10, 7)),
                new Maquina("Cache15", "133.207.50.55", Arrays.asList(2, 6, 10, 25)),
                new Maquina("Cliente3", "168.227.50.20", Arrays.asList(13, 26, 5, 14, 30)),
                new Maquina("DB4", "87.64.240.164", Arrays.asList(17, 14, 5, 23)),
                new Maquina("Nodo7", "23.248.75.5", Arrays.asList(18, 28, 10, 27, 29)),
                new Maquina("Nodo6", "169.238.150.174", Arrays.asList(6, 14, 3)),
                new Maquina("DB13", "71.248.50.86", Arrays.asList(17, 11, 12)));
        return maquinas;

    }
}
