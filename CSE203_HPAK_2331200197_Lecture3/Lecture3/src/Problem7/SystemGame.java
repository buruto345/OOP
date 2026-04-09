package Problem7;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import Problem6.Die;

public class SystemGame {
    private List<Player> players;
    private int amountOfPlayer;
    private StatusGame statusGame;
    private int round;

    public SystemGame(int amountOfPlayer, int round) {
        this.players = new ArrayList<>();
        this.amountOfPlayer = amountOfPlayer;
        this.statusGame = StatusGame.CONTINUE_GAME;
        this.round = round;
    }

    public void addPlayer(Player targetPlayer) {
        for (Player player : players) {
            if (player.getName().equals(targetPlayer.getName())) {
                players.add(targetPlayer);
                return;
            }
        }
    }

    public void removePlayer(Player targetPlayer) {
        for (Player player : players) {
            if (player.getName().equals(targetPlayer.getName())) {
                players.remove(targetPlayer);
                return;
            }
        }
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void gamePlay() {

        for (int i = 1; i <= amountOfPlayer; i++) {
            Player player = new Player("Player" + i, new Die(6));
            players.add(player);
        }

        while (statusGame == StatusGame.CONTINUE_GAME) {
            for (int i = 0; i < round; i++) {
                for (Player player : players) {
                    player.getPointDie();
                    player.updatePoint();
                    if (player.getCurrentPoint() == 1) {
                        statusGame = StatusGame.WIN;
                        System.out.println(player.getName() + " wins the game!");
                        return;
                    } else if (player.getCurrentPoint() <= 0) {
                        player.updatePoint();
                        statusGame = statusGame.CONTINUE_GAME;
                    }
                }

            }
            int minDiff_1 = Integer.MAX_VALUE;
            Player tempPlayer = null;
            for (Player player : players) {
                int tempDiff = player.getCurrentPoint() - 1;
                if (minDiff_1 > tempDiff) {
                    minDiff_1 = tempDiff;
                    tempPlayer = player;
                }
            }
            if (tempPlayer == null) {
                System.out.println(" no player");
                return;
            } else {
                System.out.println(tempPlayer.getName() + " wins the game!");
                return;
            }

        }

    }
}
