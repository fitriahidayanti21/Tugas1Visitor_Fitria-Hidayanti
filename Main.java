import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM VISITOR DOKUMEN ===");
        System.out.print("Masukkan nama file: ");

        String namaFile = input.nextLine();

        Document document = new Document(namaFile);

        document.accept(new AnalyticsVisitor());
        document.accept(new ExportVisitor());
        document.accept(new RenderingVisitor());

        input.close();
    }
}