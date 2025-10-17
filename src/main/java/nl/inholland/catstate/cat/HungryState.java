package nl.inholland.catstate.cat;

public class HungryState implements CatState{
    public void enter(Cat cat){
        cat.setStatusText("The cats seems hungry.");
        cat.playAnimation("hungry");
    }

    public void feed(Cat cat){
        cat.setStatusText("You feed the cat.");
        cat.setState(new FeedState(), 1);
    }

    public void pet(Cat cat){
        cat.setStatusText("The cat does not want to be petted, she is hungry.");
    }

    public void play(Cat cat){
        cat.setStatusText("The cat does not want to play, she is hungry");
    }
}
