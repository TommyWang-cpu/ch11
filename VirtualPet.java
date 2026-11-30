 /*VirtualPet(String name, int hunger, int happiness) 
  * getName(), getHunger(), getHappiness()
 
  * void feed()
  * void play()
  * boolean isHappy()
 
  * String toString()
 */

public class VirtualPet{
	
	private int hunger;
	private int happiness;
	
	public VirtualPet(String name){
		
		this.name = name;
		hunger = 5;
		happiness = 5;
		
	}
	
	public VirtualPet(String name, int hunger, int happiness){
		
		if (name.length > 0){
			this.name = name;
		} else 
			 System.out.println("Error: Please give a name to your pet");
		
		if (hunger >= 0 && hunger <= 10){
			this.hunger = hunger;
		} else if (hunger < 0){
			System.out.println("Error: Hunger can't be negative");
		} else if (happiness > 10){
			System.out.println("Error: hunger can't be more than 10");
		}
		
		if (happiness >= 0 && happiness <= 10){
			this.happiness = happiness;
		} else if (happiness < 0){
			System.out.println("Error: Happiness can't be negative");
		} else if (happiness > 10){
			System.out.println("Error: Happiness can't be more than 10");
		}
	}
	
	public String getName(){
		return name;
	}
	
	public int getHunger(){
		return hunger;
	}
	
	public int getHappiness(){
		return happiness;
	}
	
	public void feed(){
		hunger -= 3;
		
		if (hunger < 0){
			hunger = 0;
		}
		
		//return hunger;
	}
	
	public void play(){
		hunger ++;
		
		if (hunger > 10){
			hunger = 10;
		}
		
		if (happiness > 10){
			happiness = 10;
		}
		
		//return hunger;
		//return happiness;
	}
	
	 public String toString() {
        return name + "(hunger " + hunger + ", happiness " + happiness + ")";
    }
}
