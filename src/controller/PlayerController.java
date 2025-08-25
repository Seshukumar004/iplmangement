package controller;

import model.Player;
import view.PlayerView;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players;
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.players = new ArrayList<>();
        this.view = view;
    }

    // Add player
    public void addPlayer(Player player) {
        players.add(player);
    }

    // Update player by ID
    public boolean updatePlayer(int id, Player updatedPlayer) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getId() == id) {
                players.set(i, updatedPlayer);
                return true;
            }
        }
        return false;
    }

    // Retrieve player by ID
    public Player getPlayer(int id) {
        for (Player p : players) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // Display player
    public void displayPlayer(int id) {
        Player player = getPlayer(id);
        if (player != null) {
            view.displayPlayerDetails(player);
        } else {
            System.out.println("Player not found");
        }
    }

    // Identify top scorer
    public Player getTopScorer() {
        return players.stream().max((p1, p2) -> Integer.compare(p1.getRuns(), p2.getRuns())).orElse(null);
    }

    // Identify top wicket-taker
    public Player getTopWicketTaker() {
        return players.stream().max((p1, p2) -> Integer.compare(p1.getWickets(), p2.getWickets())).orElse(null);
    }

    // Display all players
    public void displayAllPlayers() {
        for (Player player : players) {
            view.displayPlayerDetails(player);
        }
    }
}
