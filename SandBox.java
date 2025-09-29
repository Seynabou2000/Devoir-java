import honeybee.model.HoneyBee;
import honeybee.model.Queen;
import honeybee.model.Worker;

public class SandBox {
    public static void SandBox(){
        HoneyBee bee1 = new Queen("Mellifera");
        HoneyBee bee2 = new Worker("Maya");
        System.out.println("class of bee1:" + bee1.getClass().getName());
        System.out.println("Class of bee2:" +bee2.getClass().getName());

        if(bee1 instanceof Queen){
            System.out.println(bee1.getName() + "is a Queen");
        }
        if(!(been2 instanceof Drone)){
            System.out.println(bee2.getName() + "is not a Drone");
        }
    }
}
