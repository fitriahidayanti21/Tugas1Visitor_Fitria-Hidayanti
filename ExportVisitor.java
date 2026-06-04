public class ExportVisitor implements Visitor {

    @Override
    public void visit(Document document) {
        System.out.println("Export object: "
                + document.getFileName());
    }
}