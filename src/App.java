
import controllers.BusquedaBinaria;
import controllers.PersonaController;
import models.Persona;
import views.ShowConsole;

public class App {
    public static void main(String[] args) throws Exception {
        ShowConsole sC = new ShowConsole();
        BusquedaBinaria bB = new BusquedaBinaria();
        PersonaController pC = new PersonaController();
        int[] arr = new int[] {10, 2, 4, 6, 7, 8, 13, 20};
        Persona[] personas = new Persona[] {
                new Persona("Juan", 25),
                new Persona("Ana", 30),
                new Persona("Pedro", 28),
                new Persona("Maria", 35),
                new Persona("Luis", 22),
                new Persona("Carmen", 27),
                new Persona("Sofia", 24),
        };
        System.out.println("Arreglo Original: ");
        sC.printArray(arr);

        pC.sortInt(arr);

        System.out.println("Arreglo Ordenado: ");
        sC.printArray(arr);

        Integer result = bB.busquedaBinaria(arr, 10);
        sC.showResult(result, 10);

        System.out.println("Arreglo Original: ");
        sC.printArrayPersonas(personas);

        pC.sortPersonByName(personas);

        System.out.println("Arreglo Ordenado: ");
        sC.printArrayPersonas(personas);

        Integer resultPerson = bB.busquedaBinariaByName(personas, "Pedro");
        sC.showPersonResult(resultPerson, personas);

    }
}
