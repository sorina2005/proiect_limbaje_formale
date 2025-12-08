import java.io.File;
import java.util.*;

public class Main {

    public static void showMenu() {
        Scanner sc = new Scanner(System.in);
        String sir = "";

        System.out.println("---[ REGULI ]-------------------------------------------------------");
        System.out.println("    1. Primul simbol din prima productie reprezinta axioma (simbolul de start); ");
        System.out.println("    2. Simbolul de separare dintre productii este $; ");
        System.out.println("    3. Simbolurile neterminale sunt scrise cu litere mari; ");
        System.out.println("    4. Simbolurile terminale sunt scrise cu litere mici; ");
        System.out.println("    5. Secventa vida va fi @;");
        System.out.println("    6. Simbolul care marcheaza sfarsitul gramaticii este &.");
        System.out.println("-----------------------------------------------------------------------------------\n");

        while (true) {
            System.out.println("\n---[ MENIU ]--------------------------------------------------------------------");
            System.out.println(" Alegere optiune: ");
            System.out.println("    1. Citim gramatica din fisier");
            System.out.println("    2. Citim gramatica de la tastatura");
            System.out.println("    3. Exit program");
            System.out.println("====================-==============================================\n");

            System.out.print(" Optiunea dvs: ");
            String option = sc.nextLine();
            boolean needsValid = false;

            switch (option) {
                case "1": {
                    sir = readFromFile();
                    if (!sir.isEmpty())
                        needsValid = true;
                    break;
                }
                case "2": {
                    System.out.print("Dati sirul (ex: SAB$AaA$A@$Ba&): ");
                    sir = sc.nextLine();
                    needsValid = true;
                    break;
                }
                case "3":
                    System.out.println("Ati iesit din program");
                    System.exit(0);
                default:
                    System.out.println("Optiune invalida");
                    continue;
            }

            if (needsValid) {
                if (checkIfValid(sir)) {
                    System.out.println("\nGramatica e valida");
                    writeFinal(sir);
                }
            }
        }
    }

    static boolean checkIfValid(String sir) {
        if (sir == null || sir.isEmpty()) {
            System.out.println("Sirul e gol");
            return false;
        }

        if (sir.charAt(0) != 'S') {
            System.out.println("Primul simbol trebuie sa fie S");
            return false;
        }

        if (!Character.isUpperCase(sir.charAt(0))) {
            System.out.println("Primul simbol trebuie sa fie o litera mare.");
            return false;
        }

        if (sir.charAt(sir.length() - 1) != '&') {
            System.out.println("Gramatica trebuie sa se termine cu &");
            return false;
        }

        String chekingSir = sir.substring(0, sir.length() - 1);
        String[] splittedSir = chekingSir.split("\\$");

        for (String s : splittedSir) {
            if (s.length() < 2) {
                System.out.println("O regula este prea scurta sau goala: " + s);
                return false;
            }

            for (int i = 0; i < s.length(); i++) {
                char character = s.charAt(i);

                if (i == 0) {
                    if (!Character.isUpperCase(character)) {
                        System.out.println("Partea stanga a productiei '" + s + "' trebuie sa fie litera mare.");
                        return false;
                    }
                }

                else {
                    if (character == '@' && s.length() != 2) {
                        System.out.println("Simbolul vid trebuie sa fie in partea drapta singur");
                        return false;
                    }
                    if (!(Character.isUpperCase(character) || Character.isLowerCase(character) || character == '@')) {
                        System.out.println("Caracter invalid: '" + character + "'.");
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static String readFromFile() {
        try {
            return new Scanner(new File("src/grammar.txt")).next();
        } catch (Exception e) {
            System.out.println("Nu se poate deschide fisierul" + e.getMessage());
            return "";
        }
    }

    static void writeFinal(String sir) {

        Set<Character> neterminal = new TreeSet<>();
        Set<Character> terminal = new TreeSet<>();
        List<String> productiiFormate = new ArrayList<>();


        String continut = sir.substring(0, sir.length() - 1);
        String[] reguli = continut.split("\\$");


        char simbolStart = reguli[0].charAt(0);


        for (String regula : reguli) {
            char stanga = regula.charAt(0);
            String dreapta = regula.substring(1);


            neterminal.add(stanga);


            for (char c : dreapta.toCharArray()) {
                if (Character.isUpperCase(c)) {
                    neterminal.add(c);
                } else if (Character.isLowerCase(c)) {
                    terminal.add(c);
                }

            }


            String rhsAfisat = dreapta.replace("@", "λ");
            productiiFormate.add(stanga + " -> " + rhsAfisat);
        }


        System.out.println("---------------------------------------------------------------------------------");


        System.out.println(simbolStart + " simbolul de start");


        System.out.print("Vn = { ");
        for (Character c : neterminal)
            System.out.print(c + " ");
        System.out.println("}");


        System.out.print("Vt = { ");
        for (Character c : terminal)
            System.out.print(c + " ");

        if (sir.contains("@")) {
            System.out.print("λ ");
        }
        System.out.println("}");



        for (int i = 0; i < productiiFormate.size(); i++) {
            System.out.print(productiiFormate.get(i));

            if (i < productiiFormate.size() - 1) {
                System.out.print(" ; ");
            }
        }
        System.out.println("\n--------------------------------------------------------------------------------------");
    }

    public static void main(String[] args) {
        showMenu();
    }
}