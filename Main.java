import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

<<<<<<< HEAD
        System.out.println("=== SISTEM VISITOR DOKUMEN ===");
        System.out.print("Masukkan nama file: ");

        String namaFile = input.nextLine();

        Document document = new Document(namaFile);

        document.accept(new AnalyticsVisitor());
        document.accept(new ExportVisitor());
        document.accept(new RenderingVisitor());
=======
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
>>>>>>> e918fa27f993b0b5e608cb6f56d72061aa9bf914

        input.close();
    }
}