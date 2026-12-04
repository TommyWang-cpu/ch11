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

public class Hero{
	
	private String name;
	private int maxHp;
	private int currentHp;
	private int power;
	private int heroCount;
	
	Hero(String name, int maxHp, int power){
		
		this.name = name;
		currentHp = maxHp;
		this.power = power;
		heroCount = 1;
		
	}
	
	public String getName(){
		return name;
	}
	
	public int getHp(){
		return currentHp;
	}
	
	public int getPower(){
		return power;
	}
	
	public static int getHeroCount(){
		
	}
	
	public boolean isDefeated(){
		
		if(currentHp == 0){
			return true;
		}
		
		return false;
	}
	
	public void takeDamage(int amount){
	
		currentHp -= amount;
		
	}
	
	public void heal(int amount){
		
		currentHp += amount;
		
	}
	
	public boolean attack(Hero target){
		
		if(currentHp == 0 || target.equals(name)){
			currentHp -= power;
			return false;
		}
			
		currentHp -= power;
		return true;
		
		
	}


}




