import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListadoPersonasApp {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in); //Creacción instacia consola de la clase Scanner para leer info
        // Definimos la lista fuera del ciclo While
        List<Persona> personas = new ArrayList<>();
        //Empezamos con el menu
        var salir = false;
        while(!salir){
            mostrarMenu();
            try {
                salir = ejecutarOperacion(consola, personas);
            }catch (Exception e){
                System.out.println("Ocurrió un error: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void mostrarMenu(){
        //Mostramos las opciones del menu
        System.out.print("""
                ****Listado Personas App****
                1. Agregar
                2. Listar
                3. Salir
                """);
        System.out.print("Proporcionar la opción:");
    }

    private static boolean ejecutarOperacion(Scanner consola, List<Persona> personas){
        var opcion = Integer.parseInt(consola.nextLine());
        var salir = false;
        //Revisamos la opción proporcionada
        switch (opcion){
            case 1 ->{ //Agregar persona a la lista
                System.out.print("Proporciona el nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Proporciona el teléfono: ");
                var telefono = consola.nextLine();
                System.out.print("Proporciona el email: ");
                var email = consola.nextLine();
                // Crear el objeto Persona
                var persona = new Persona(nombre, telefono, email);
                // Lo agregamos a la lista
                personas.add(persona);
                System.out.println("La lista tiene: " + personas.size() + " elementos");
            }//Fin case 1
            case 2 -> { // Listar las personas
                System.out.println("Listado de Personas: ");
                //Mejora usando lambda y metodo de referencia
               // personas.forEach((persona) -> System.out.println(persona));
                // Esta es la mejor opción con los dos puntos ::
                personas.forEach(System.out::println);
            }// Fin case 2
            case 3 -> { //Salimos del ciclo
                System.out.println("Hasta pronto...");
                salir = true;
            } //Fin case 3
            default -> System.out.println("Opción errónea: " + opcion);
        }//Fin switch
        return salir;
    }
}