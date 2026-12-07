public class DiceLab {
	
	
    public static void main(String[] args) {
		//B1a
        Die die1 = new Die(6);
        Die die2 = new Die(6);

        int count = 0;
        for (int i = 0; i < 1000; i++) {
            int sum = die1.roll() + die2.roll();
            if (sum == 7) {
                count++;
            }
        }

        double percentage = count * 100.0 / 1000;
        System.out.println("Count: " + count);
        System.out.println("Percentage: " + percentage + "%");
       //B1a
        
        //B1b
        Die die3 = new Die(6);
        Die die4 = new Die(6);
        Die die5 = new Die(6);
        Die die6 = new Die(6);
        Die die7 = new Die(6);
        
        int count2 = 1;
        while(die3.getValue() != die4.getValue() || die3.getValue() != die5.getValue() ||
         die3.getValue() != die6.getValue() || die3.getValue() != die7.getValue()){
			die3.roll();
			die4.roll();
			die5.roll();
			die6.roll();
			die7.roll();
			count2++;
        }
        
        System.out.println("Value: " + die3.getValue());
        System.out.println("Count: " + count2);
        //B1b
        
        //B1c
        Die d20 = new Die(20);
		Die dieA = new Die(6);
		Die dieB = new Die(6);

		int countD20 = 0;
		int count2d6 = 0;

		for (int i = 0; i < 10000; i++) {
			if (d20.roll() >= 15) {
			countD20++;
			}
			if (dieA.roll() + dieB.roll() >= 9) {
				count2d6++;
			}
		}

		System.out.println("d20 15 or more: " + countD20);
		System.out.println("2d6 9 or more: " + count2d6);
		System.out.println("A d20 roll of 15 or more is more likely than a 2d6 roll totalling 9 or more.");
		//B1c
    }
}
