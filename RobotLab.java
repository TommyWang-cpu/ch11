public class RobotLab {

    public static void main(String[] args) {
        
        //B2a
        Robot r = new Robot("Bolt", 2, 3);
        r.forward(4);    
        r.turnRight();    
        r.forward(3);    
        r.turnRight();    
        r.turnRight();    
        r.turnRight();     
        System.out.println(r);
        r.turnLeft();      
        r.forward(10);     
        Robot s = new Robot("Volt", 0, 0);
        System.out.println(r); 
        System.out.println(r.distanceTo(s));
        System.out.println(r.getDistanceTravelled()); 
		//B2a
		
        //B2b
        Robot square = new Robot("Square", 0, 0);
        for (int i = 0; i < 4; i++) {
            square.forward(5);
            square.turnRight();
        }
        System.out.println(square); 
        System.out.println(square.getDistanceTravelled()); 
		//B2b
		
        //B2c 
        Robot mover = new Robot("Mover", 1, 1);
        moveTo(mover, -4, 7);
        System.out.println(mover); 
        moveTo(mover, 0, 0);
        System.out.println(mover);
        Robot home = new Robot("Home", 0, 0);
        System.out.println(mover.sameSpot(home));
		//B2c
		
        //B2d
        Robot spiral = new Robot("Spiral", 0, 0);
        Robot parked = new Robot("Parked", 0, 0);
        int steps = 1;
        int moves = 0;
        while (true) {
            spiral.forward(steps);
            moves++;
            if (spiral.distanceTo(parked) > 20) {
                break;
            }
            spiral.turnRight();
            steps++;
        }
        System.out.println(spiral); 
        System.out.println("Moves: " + moves); 
        System.out.println("Distance: " + spiral.getDistanceTravelled()); 
		//B2d
    }

   public static void moveTo(Robot r, int targetX, int targetY) {
    int dx = targetX - r.getX();
    if (dx > 0) {
        while (!r.getHeading().equals("E")) {
            r.turnRight();
        }
        r.forward(dx);
    } else if (dx < 0) {
        while (!r.getHeading().equals("W")) {
            r.turnRight();
        }
        r.forward(-dx);
    }

    int dy = targetY - r.getY();
    if (dy > 0) {
        while (!r.getHeading().equals("N")) {
            r.turnRight();
        }
        r.forward(dy);
    } else if (dy < 0) {
        while (!r.getHeading().equals("S")) {
            r.turnRight();
        }
        r.forward(-dy);
    }
}
