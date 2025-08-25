package main;

import model.Player;
import view.PlayerView;
import controller.PlayerController;

public class Main {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        Player p1 = new Player(1, "Virat Kohli", "RCB", "Batsman", 9000, 4);
        Player p2 = new Player(2, "Jasprit Bumrah", "MI", "Bowler", 150, 150);
        Player p3 = new Player(3, "MS Dhoni", "CSK", "Wicket-Keeper", 4500, 0);

        controller.addPlayer(p1);
        controller.addPlayer(p2);
        controller.addPlayer(p3);

        controller.displayAllPlayers();

        System.out.println("Top Scorer:");
        view.displayPlayerDetails(controller.getTopScorer());

        System.out.println("Top Wicket Taker:");
        view.displayPlayerDetails(controller.getTopWicketTaker());
    }
}
