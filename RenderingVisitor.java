public class RenderingVisitor implements Visitor {

    @Override
    public void visit(Document document) {
        System.out.println("Rendering component: "
                + document.getFileName());
    }
}