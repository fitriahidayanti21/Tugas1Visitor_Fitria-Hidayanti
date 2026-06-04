import java.io.FileWriter;

public class CSVExporter extends DataExporter {

    @Override
    protected void exportData() {
        try {
            FileWriter writer = new FileWriter("mahasiswa.csv");

            writer.append("NIM,Nama,Jurusan\n");
            writer.append("23001,Andi,Informatika\n");
            writer.append("23002,Budi,Sistem Informasi\n");

            writer.flush();
            writer.close();

            System.out.println("File mahasiswa.csv berhasil dibuat");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}