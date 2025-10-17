package nl.inholland.catstate.cat;

public class SleepingState implements CatState {

    public void enter(Cat cat){
        cat.setStatusText("The cat is fast asleep.");
        cat.playAnimation("sleeping");
    }

    public void feed(Cat cat){
        cat.setStatusText("The cat smells the food. The cat woke up!");
        cat.setState(new FeedState(), 1.5);
    }

    public void pet(Cat cat){
        cat.setStatusText("You pet the cat. She slowly wakes up.");
        cat.setState(new HungryState(), 2);
    }

    public void play(Cat cat){
        cat.setStatusText("The cat does not respond as she is sleeping.");
    }
}
