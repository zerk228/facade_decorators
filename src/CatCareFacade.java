public class CatCareFacade {
    private final Feeder feeder = new Feeder();
    private final Groomer groomer = new Groomer();
    private final Playroom playRoom = new Playroom();

    public void fullCare(Cat cat) {
        System.out.println("\nStarting care routine for the cat:");
        cat.describe();
        feeder.feed();
        groomer.brush();
        playRoom.play();
        System.out.println("Cat care complete. The cat purrs!!!\n");
    }
}
