public class Main{
    public static void main(String[] arggs){
        Coffee coffee = new BlackCoffee();
        System.out.println(coffee.getDescription() + " = PHP " + String.format("%,2f", coffee.getCost()));

        Coffee withMilk = new Milk(new BlackCoffee());
        System.out.println(withMilk.getDescription() + " = PHP " + 
        String.format("%,2f", withMilk.getCost()));

        Coffee custom = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println(custom.getDescription() + " = PHP " + 
        String.format("%,2f", custom.getCost()));
    }
}