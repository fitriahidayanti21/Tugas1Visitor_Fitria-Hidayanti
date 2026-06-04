import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM EXPORT DATA ===");
        System.out.println("1. PDF");
        System.out.println("2. Excel");
        System.out.println("3. CSV");

        System.out.print("Pilih format: ");

        int pilih = input.nextInt();

        DataExporter exporter = null;

        switch (pilih) {

            case 1:
                exporter = new PDFExporter();
                break;

            case 2:
                exporter = new ExcelExporter();
                break;

            case 3:
                exporter = new CSVExporter();
                break;

            default:
                System.out.println("Pilihan tidak valid");
                input.close();
                return;
        }

        exporter.export();

        input.close();
    }
}