public abstract class DataExporter {

    public final void export() {
        readData();
        processData();
        exportData();
    }

    private void readData() {
        System.out.println("Membaca data mahasiswa...");
    }

    private void processData() {
        System.out.println("Memproses data...");
    }

    protected abstract void exportData();
}