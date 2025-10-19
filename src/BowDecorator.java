public class BowDecorator extends CatDecorator{
    public BowDecorator(Cat cat) {
        super(cat);
    }

    @Override
    public void describe() {
        decoratedCat.describe();
        System.out.println("wearing a bow");
    }
}
