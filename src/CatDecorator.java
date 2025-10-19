public abstract class CatDecorator implements Cat{
    protected  Cat decoratedCat;

    public CatDecorator(Cat cat) {
        this.decoratedCat = cat;
    }

    @Override
    public void describe() {
        decoratedCat.describe();
    }

}
