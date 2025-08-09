import java.util.LinkedList ;
class Main {
    public static void main (String... args) {
        LinkedList<Integer> roll_Number = new LinkedList<>() ;
        roll_Number.add(5) ;
        roll_Number.add(15) ;
        roll_Number.add(25) ;
        roll_Number.add(35) ;
        roll_Number.add(45) ;

        System.out.println(roll_Number.get(2)) ; // o(n)

        roll_Number.addFirst(63) ;
        roll_Number.addLast(250) ;
        roll_Number.add(3,1000) ;
        System.out.println(roll_Number.contains(250));

        roll_Number.set(1,2555) ;

        System.out.println(roll_Number) ;
        System.out.println(roll_Number.size()) ;




    }
}