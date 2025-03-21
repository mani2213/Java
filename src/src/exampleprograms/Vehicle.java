package src.exampleprograms;

public class Vehicle{
    
    public void fulldown(){
        System.out.println("The car is going fast");
    }
    public void attr(String color){
        System.out.println("The color of the car : "+color);
    }
    public void speed(int topspeed){
        System.out.println("The car is going on top speed of "+topspeed+" kmph");
    }
    public void hero (String Hero){
        System.out.println("new car is a "+Hero);
    }

        public static void main(String[]args) {
            Vehicle newcar = new Vehicle();    
            newcar.hero("BMW");             
            newcar.attr("Black");              
            newcar.speed(180);  
            newcar.fulldown();                 

    }
}
