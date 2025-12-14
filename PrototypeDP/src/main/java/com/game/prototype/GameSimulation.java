package com.game.prototype;

interface PlayerPrototype {
    PlayerPrototype clone();
}

class Player implements PlayerPrototype {
    private int health;
    private int experience;
    private int level;

    public Player(int health, int experience, int level) {
        this.health = health;
        this.experience = experience;
        this.level = level;
    }

    public void takeDamage(int amount) {
        this.health -= amount;
    }

    public void gainExperience(int amount) {
        this.experience += amount;
        if (this.experience >= 100) {
            levelUp();
        }
    }

    private void levelUp() {
        this.level++;
        this.experience -= 100;
        System.out.println("  Player leveled up to Level " + this.level + "!");
    }

    public void showStats() {
        System.out.println("  Player Stats - Health: " + health + ", Experience: " + experience + ", Level: " + level);
    }

    @Override
    public PlayerPrototype clone() {
        System.out.println("Cloning Player with current stats...");
        return new Player(this.health, this.experience, this.level);
    }
}

public class GameSimulation {
    public static void main(String[] args) {
        Player originalPlayer = new Player(100, 50, 1);
        System.out.println("Original Player created:");
        originalPlayer.showStats();

        System.out.println("\nOriginal Player gains 70 experience points...");
        originalPlayer.gainExperience(70);
        System.out.println("Original Player's new stats:");
        originalPlayer.showStats();

        Player clonedPlayer = (Player) originalPlayer.clone();
        System.out.println("\nCloned Player created for a 'what-if' scenario:");
        clonedPlayer.showStats();

        System.out.println("\nSimulating a tough fight with the CLONED player...");
        clonedPlayer.takeDamage(40);
        clonedPlayer.gainExperience(30);
        System.out.println("Cloned Player's stats after the fight:");
        clonedPlayer.showStats();

        System.out.println("\nOriginal Player's stats remain unchanged, proving the clone is a separate copy:");
        originalPlayer.showStats();
    }
}