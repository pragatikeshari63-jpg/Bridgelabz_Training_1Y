public class DataExport {

    public static void main(String[] args) {

        DataExporter report = new Report();

        report.exportToCSV();
        report.exportToPDF();
        report.exportToJSON();
    }
}

interface DataExporter {

    void exportToCSV();
    void exportToPDF();

    default void exportToJSON() {
        System.out.println("Exporting to JSON (default)");
    }
}

class Report implements DataExporter {

    public void exportToCSV() {
        System.out.println("Exporting CSV...");
    }

    public void exportToPDF() {
        System.out.println("Exporting PDF...");
    }
}