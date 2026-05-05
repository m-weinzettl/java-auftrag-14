import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Zahl eingeben: ");
        String input = scanner.nextLine();

        System.out.print("Eingabeformat angeben: - (b)inär, (o)ktal, (d)ezimal, (h)exadezimal: ");
        char wahl = scanner.next().toLowerCase().charAt(0);

        int basis = 0;
        switch (wahl) {
            case 'b':
                basis = 2;
                break;
            case 'o':
                basis = 8;
                break;
            case 'd':
                basis = 10;
                break;
            case 'h':
                basis = 16;
                break;
            default:
                System.out.println("Fehler: Ungültige Auswahl! Bitte nur b, o, d oder h nutzen.");
                return;
        }

        try {
            int dezimal = Integer.parseInt(input, basis);

            System.out.println("Dezimal (d):     " + dezimal);
            System.out.println("Binär   (b):     " + Integer.toBinaryString(dezimal));
            System.out.println("Oktal   (o):     " + Integer.toOctalString(dezimal));
            System.out.println("Hex     (h):     " + Integer.toHexString(dezimal).toUpperCase());

        } catch (NumberFormatException e) {
            System.out.println("Fehler: Die Zahl passt nicht zum gewählten System '" + wahl + "'!");
        }
    }
}