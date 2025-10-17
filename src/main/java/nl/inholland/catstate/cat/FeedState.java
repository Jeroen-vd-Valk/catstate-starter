package nl.inholland.catstate.cat;

import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class FeedState implements CatState{
    public void enter(Cat cat){
        cat.playAnimation("content");
        cat.setStatusText("The cat eats the food.");
        
    }

    public void feed(Cat cat){
        cat.setStatusText("The cat is no longer hungry.");
    }

    public void pet(Cat cat){
        cat.setStatusText("You pet the cat. She is purring.");

    }

    public void play(Cat cat){
        cat.setStatusText("You play with the cat.");

    }
}
