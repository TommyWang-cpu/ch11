/*
  * Hero(String name, int maxHp, int power)
  * getName(), getHp(), getPower()
  * static int getHeroCount()
  * boolean isDefeated()
  * void takeDamage(int amount)
  * void heal(int amount)
  * boolean attack(Hero target)
  * String toString()
*/

public class Hero {

    private String name;
    private int maxHp;
    private int currentHp;
    private int power;
    private static int heroCount;

    public Hero(String name, int maxHp, int power) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.power = power;
        heroCount++;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return currentHp;
    }

    public int getPower() {
        return power;
    }

    public static int getHeroCount() {
        return heroCount;
    }

    public boolean isDefeated() {
        return currentHp <= 0;
    }

    public void takeDamage(int amount) {
		
        currentHp -= amount;
        
        if (currentHp < 0) {
            currentHp = 0;
        }
        
    }

    public void heal(int amount) {
		
        if (isDefeated()) {
            return;
        }
        
        currentHp += amount;
        
        if (currentHp > maxHp) {
            currentHp = maxHp;
        }
        
    }

    public boolean attack(Hero target) {
        if (isDefeated() || target.isDefeated() || this == target) {
            return false;
        }
        target.takeDamage(power);
        return true;
    }

    public String toString() {
		
        if (isDefeated()) {
            return name + " [DEFEATED]";
        }
        return name + " [HP " + currentHp + "/" + maxHp + "]";
        
    }
}
