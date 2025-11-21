import java.util.*;

public class TraductorEspIng {
    public static void main(String[] args) {
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("casa", "house");
        diccionario.put("coche", "car");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("fuego", "fire");
        diccionario.put("árbol", "tree");
        diccionario.put("flor", "flower");
        diccionario.put("cielo", "sky");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("estrella", "star");
        diccionario.put("niño", "boy");
        diccionario.put("niña", "girl");
        diccionario.put("comida", "food");
        diccionario.put("escuela", "school");
        diccionario.put("maestro", "teacher");

        List<String> claves = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(claves);
        List<String> seleccion = claves.subList(0, 5);

        Scanner resp = new Scanner(System.in);
        int correctas = 0;

        for (String palabra : seleccion) {
            System.out.print(palabra + ": ");
            String respuesta = resp.nextLine().trim();
            if (respuesta.equalsIgnoreCase(diccionario.get(palabra))) {
                correctas++;
            }
        }

        System.out.println(correctas);
        System.out.println(5 - correctas);

        resp.close();
    }
}