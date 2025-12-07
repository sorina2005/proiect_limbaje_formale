public class Menu {

    public static void showMenu() {

        System.out.println(" Sa se citeasca o gramatica independenta de context sub forma de sir de caractere.");
        System.out.println(" Citirea se face de la tastatura si din fisier.\n");


        System.out.println("---[ REGULI DE UTILIZARE ]------------------------------------------------------------");
        System.out.println(" Pentru realizarea acestui lucru este nevoie de respectarea urmatorului set de reguli:");
        System.out.println(); // rând liber pentru aerisire
        System.out.println("    1. Primul simbol din prima productie reprezinta axioma (simbolul de start).");
        System.out.println("    2. simbolul de separare dintre productii este $.");
        System.out.println("    3. Simbolurile neterminale sunt scrise cu litere mari.");
        System.out.println("    4. Simbolurile terminale sunt scrise cu litere mici.");
        System.out.println("    5. Secventa vida va fi @.");
        System.out.println("    6. Simbolul care marcheaza sfarsitul gramaticii este &.");
        System.out.println("--------------------------------------------------------------------------------------\n");


        System.out.println("---[ MENIU ]--------------------------------------------------------------------------");
        System.out.println(" Selectati o optiune din meniu:");
        System.out.println("    1. Citirea gramaticii din fisier.");
        System.out.println("    2. Citirea gramaticii din tastatura.");
        System.out.println("    3. Iesire din program.");
        System.out.println("======================================================================================");


        System.out.print(" Optiunea dvs: ");
    }
}