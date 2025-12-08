import java.io.File;
import java.util.*;

public class Main {

    public static void showMenu() {
        Scanner sc = new Scanner(System.in);
        String sir = ""; // Initializare

        System.out.println(" Sa se citeasca o gramatica independenta de context sub forma de sir de caractere.");
        System.out.println(" Citirea se face de la tastatura si din fisier.\n");

        System.out.println("---[ REGULI DE UTILIZARE ]------------------------------------------------------------");
        System.out.println("    1. Primul simbol din prima productie reprezinta axioma (simbolul de start).");
        System.out.println("    2. Simbolul de separare dintre productii este $.");
        System.out.println("    3. Simbolurile neterminale sunt scrise cu litere mari.");
        System.out.println("    4. Simbolurile terminale sunt scrise cu litere mici.");
        System.out.println("    5. Secventa vida va fi @.");
        System.out.println("    6. Simbolul care marcheaza sfarsitul gramaticii este &.");
        System.out.println("--------------------------------------------------------------------------------------\n");

        while (true) {
            System.out.println("\n---[ MENIU ]--------------------------------------------------------------------------");
            System.out.println(" Selectati o optiune din meniu:");
            System.out.println("    1. Citirea gramaticii din fisier.");
            System.out.println("    2. Citirea gramaticii din tastatura.");
            System.out.println("    3. Iesire din program.");
            System.out.println("======================================================================================");

            System.out.print(" Optiunea dvs: ");
            String option = sc.nextLine();
            boolean needsValidation = false;

            switch (option) {
                case "1": {
                    sir = readFromFile();
                    if (!sir.isEmpty())
                        needsValidation = true;
                    break;
                }
                case "2": {
                    System.out.print("Introduceti sirul (ex: SAB$AaA$A@$Ba&): ");
                    sir = sc.nextLine();
                    needsValidation = true;
                    break;
                }
                case "3":
                    System.out.println("La revedere!");
                    System.exit(0);
                default:
                    System.out.println("Optiune invalida!");
                    continue;
            }

            if (needsValidation) {
                if (checkIfValid(sir)) {
                    System.out.println("\n[SUCCES] Gramatica este valida.");
                    writeFinal(sir);
                }
            }
        }
    }

    static boolean checkIfValid(String sir) {
        if (sir == null || sir.isEmpty()) {
            System.out.println("[Eroare] Sirul este gol.");
            return false;
        }


        // dar daca cerinta ta e strict 'S', poti lasa sir.charAt(0) != 'S'
        if (!Character.isUpperCase(sir.charAt(0))) {
            System.out.println("[Eroare] Primul simbol (axioma) trebuie sa fie o litera mare.");
            return false;
        }

        if (sir.charAt(sir.length() - 1) != '&') {
            System.out.println("[Eroare] Gramatica trebuie sa se termine cu '&'.");
            return false;
        }

        // Eliminam & pentru validarea interna
        String sirDeVerificat = sir.substring(0, sir.length() - 1);
        String[] splittedSir = sirDeVerificat.split("\\$");

        for (String s : splittedSir) {
            if (s.length() < 2) {
                System.out.println("[Eroare] O regula este prea scurta sau goala: " + s);
                return false;
            }

            for (int i = 0; i < s.length(); i++) {
                char character = s.charAt(i);

                // Partea stanga (LHS)
                if (i == 0) {
                    if (!Character.isUpperCase(character)) {
                        System.out.println("[Eroare] Partea stanga a productiei '" + s + "' trebuie sa fie litera mare.");
                        return false;
                    }
                }
                // Partea dreapta (RHS)
                else {
                    if (character == '@' && s.length() != 2) {
                        System.out.println("[Eroare] Simbolul vid '@' trebuie sa fie singur in partea dreapta (ex: A@).");
                        return false;
                    }
                    if (!(Character.isUpperCase(character) || Character.isLowerCase(character) || character == '@')) {
                        System.out.println("[Eroare] Caracter invalid gasit: '" + character + "'.");
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static String readFromFile() {
        try {
            return new Scanner(new File("src/grammar.txt")).useDelimiter("\\Z").next();
        } catch (Exception e) {
            System.out.println("[Eroare] Nu s-a putut citi din fisier: " + e.getMessage());
            return "";
        }
    }

    static void writeFinal(String sir) {
        // 1. Pregatim structurile de date (Set pentru a evita duplicatele si a sorta automat)
        Set<Character> vn = new TreeSet<>();
        Set<Character> vt = new TreeSet<>();
        List<String> productiiFormate = new ArrayList<>();

        // Eliminam '&' de la final
        String continut = sir.substring(0, sir.length() - 1);
        String[] reguli = continut.split("\\$");


        char simbolStart = reguli[0].charAt(0);


        for (String regula : reguli) {
            char lhs = regula.charAt(0);
            String rhs = regula.substring(1);


            vn.add(lhs);


            for (char c : rhs.toCharArray()) {
                if (Character.isUpperCase(c)) {
                    vn.add(c);
                } else if (Character.isLowerCase(c)) {
                    vt.add(c);
                }

            }


            String rhsAfisat = rhs.replace("@", "λ");
            productiiFormate.add(lhs + " -> " + rhsAfisat);
        }


        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Rezultate Analiza:");


        System.out.println("S simbolul de start (" + simbolStart + ")");


        System.out.print("Vn = { ");
        for (Character c : vn) System.out.print(c + " ");
        System.out.println("}");


        System.out.print("Vt = { ");
        for (Character c : vt) System.out.print(c + " ");

        if (sir.contains("@")) {
            System.out.print("λ ");
        }
        System.out.println("}");


        System.out.println("Productii (P):");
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