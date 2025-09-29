package honeybee.model;
public abstract class HoneyBee {
   protected String name;
   protected HoneyBee(String name){
    this.name = name;
   }
   public String getName(){
    return name;
   }
   public String doYourJob(){
    return "I'm a honeybee!";
   }
   public String fly(){
    return "I'believe,Ican fly";
   }


    
}
