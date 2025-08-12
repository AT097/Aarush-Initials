import kareltherobot.*;


public class Main implements Directions {
    public static void main(String[] args) {
        World.setVisible(true);


        Robot r = new Robot(2, 1, North, infinity);




      for  (int i = 0; i < 5; i++ ){
        r.putBeeper();
        r.move();
       
      }
         r.putBeeper();
         turnRight(r);
      for  (int i = 0; i < 3; i++ ){
        r.putBeeper();
        r.move();
       
      }  
      turnRight(r);  
      r.putBeeper();
     
      for  (int i = 0; i < 5; i++ ){
        r.putBeeper();
        r.move();
       
      }
      r.putBeeper();
      turnAround(r);
    for  (int i = 0; i < 3; i++ ){
   
        r.move();
       
      }
      r.turnLeft();
    for  (int i = 0; i < 2; i++ ){
   
        r.move();
        r.putBeeper();
       
      }  
      turnAround(r);
    for  (int i = 0; i < 4; i++ ){
   
        r.move();
       
       
      }  
      r.turnLeft();
      r.move();
      r.move();
      turnRight(r);
      r.putBeeper();


    for  (int i = 0; i < 4; i++ ){
   
        r.move();
        r.putBeeper();
      }
      turnAround(r);
      r.move();
      r.move();
      r.turnLeft();
    for  (int i = 0; i < 5; i++ ){
   
        r.move();
        r.putBeeper();
      }
      r.putBeeper();
    }


    // helper methods
    public static void turnRight(Robot r) {
        r.turnLeft();
        r.turnLeft();
        r.turnLeft();
    }


    public static void turnAround(Robot r) {
        r.turnLeft();
        r.turnLeft();
    }
}
