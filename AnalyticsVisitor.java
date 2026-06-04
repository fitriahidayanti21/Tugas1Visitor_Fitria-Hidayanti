public class AnalyticsVisitor implements Visitor {

    @Override
    public void visit(Document document) {
        System.out.println("Analytics dokumen: "
                + document.getFileName());
    }
}