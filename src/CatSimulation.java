public class CatSimulation {
    public static void main(String[] args) {

        Cat plainCat = new BasicCat();

        Cat stylishCat = new BowDecorator(plainCat);
        Cat fancyCat = new BellDecorator(stylishCat);

        CatCareFacade catCareFacade = new CatCareFacade();

        System.out.println("Basic Cat");
        catCareFacade.fullCare(plainCat);

        System.out.println("Stylish Cat");
        catCareFacade.fullCare(stylishCat);

        System.out.println("Fancy Cat");
        catCareFacade.fullCare(fancyCat);
    }
}
