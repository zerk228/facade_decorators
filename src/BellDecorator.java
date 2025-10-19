public class BellDecorator extends CatDecorator {
    public BellDecorator(Cat cat) {
        super(cat);
    }

    @Override
    public void describe() {
        decoratedCat.describe();
        System.out.println("wearing a bell");
    }
}
