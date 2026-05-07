package videogames.ui;

import videogames.dao.BaseXVideojocDAOImpl;
import videogames.dao.VideojocDAO;
import videogames.db.BaseXConnection;
import videogames.model.Videojoc;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("Gestor de Catàleg de Videojocs amb BaseX\n");
        try (BaseXConnection dbConnection = new BaseXConnection()) {
            VideojocDAO dao = new BaseXVideojocDAOImpl(dbConnection.getContext());
            runConsoleMenu(dao);
        } catch (IOException e) {
            System.err.println("No s'ha pogut inicialitzar la base de dades: " + e.getMessage());
        }
    }

    private static void runConsoleMenu(VideojocDAO dao) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> listAll(dao);
                case "2" -> searchById(dao, scanner);
                case "3" -> addNewGame(dao, scanner);
                case "4" -> addPlatform(dao, scanner);
                case "5" -> updatePrice(dao, scanner);
                case "6" -> updateState(dao, scanner);
                case "7" -> deleteGame(dao, scanner);
                case "0" -> {
                    System.out.println("Sortint...");
                    return;
                }
                default -> System.out.println("Opció no vàlida. Torna a provar.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("Tria una opció:");
        System.out.println("1. Llistar tot el catàleg");
        System.out.println("2. Cercar un joc per ID");
        System.out.println("3. Alta d'un videojoc");
        System.out.println("4. Afegir una plataforma");
        System.out.println("5. Modificar el preu");
        System.out.println("6. Modificar l'estat");
        System.out.println("7. Baixa d'un videojoc");
        System.out.println("0. Sortir");
        System.out.print("Opció: ");
    }

    private static void listAll(VideojocDAO dao) {
        List<Videojoc> videojocs = dao.listAll();
        if (videojocs.isEmpty()) {
            System.out.println("El catàleg està buit.");
            return;
        }
        videojocs.forEach(videojoc -> System.out.println(videojoc + "\n"));
    }

    private static void searchById(VideojocDAO dao, Scanner scanner) {
        System.out.print("ID del joc: ");
        String id = scanner.nextLine().trim();
        Videojoc videojoc = dao.findById(id);
        if (videojoc == null) {
            System.out.println("No s'ha trobat cap joc amb aquest ID.");
        } else {
            System.out.println(videojoc);
        }
    }

    private static void addNewGame(VideojocDAO dao, Scanner scanner) {
        System.out.print("ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Estat: ");
        String estat = scanner.nextLine().trim();
        System.out.print("Títol: ");
        String titol = scanner.nextLine().trim();
        System.out.print("Desenvolupador: ");
        String desenvolupador = scanner.nextLine().trim();
        System.out.print("Preu: ");
        double preu = parseDouble(scanner.nextLine());
        System.out.print("Any de llançament: ");
        int any = parseInt(scanner.nextLine());
        System.out.println("Introdueix les plataformes separades per comes:");
        List<String> plataformes = readPlatforms(scanner);

        dao.addVideojoc(new Videojoc(id, estat, titol, desenvolupador, preu, plataformes, any));
        System.out.println("Videojoc afegit correctament.");
    }

    private static List<String> readPlatforms(Scanner scanner) {
        String line = scanner.nextLine().trim();
        if (line.isBlank()) {
            return new ArrayList<>();
        }
        String[] parts = line.split(",");
        List<String> values = new ArrayList<>();
        for (String item : parts) {
            if (!item.isBlank()) {
                values.add(item.trim());
            }
        }
        return values;
    }

    private static void addPlatform(VideojocDAO dao, Scanner scanner) {
        System.out.print("ID del joc: ");
        String id = scanner.nextLine().trim();
        System.out.print("Plataforma nova: ");
        String plataforma = scanner.nextLine().trim();
        dao.addPlataforma(id, plataforma);
        System.out.println("Plataforma afegida correctament.");
    }

    private static void updatePrice(VideojocDAO dao, Scanner scanner) {
        System.out.print("ID del joc: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nou preu: ");
        double preu = parseDouble(scanner.nextLine());
        dao.updatePreu(id, preu);
        System.out.println("Preu actualitzat correctament.");
    }

    private static void updateState(VideojocDAO dao, Scanner scanner) {
        System.out.print("ID del joc: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nou estat: ");
        String estat = scanner.nextLine().trim();
        dao.updateEstat(id, estat);
        System.out.println("Estat actualitzat correctament.");
    }

    private static void deleteGame(VideojocDAO dao, Scanner scanner) {
        System.out.print("ID del joc: ");
        String id = scanner.nextLine().trim();
        dao.deleteVideojoc(id);
        System.out.println("Videojoc eliminat correctament.");
    }

    private static double parseDouble(String input) {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static int parseInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
