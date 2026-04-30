public class OMISE_TEST {

    public String moveCapitalsToFront(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        
        StringBuilder capitals = new StringBuilder();
        StringBuilder others = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (Character.isUpperCase(c)) {
                capitals.append(c);
            } else {
                others.append(c);
            }
        }
        
        return capitals.append(others).toString();
    }

    public static void main(String[] args) {
        OMISE_TEST mover = new OMISE_TEST();

        System.out.println(mover.moveCapitalsToFront("Hello World"));      
        System.out.println(mover.moveCapitalsToFront("Omise"));          
        System.out.println(mover.moveCapitalsToFront(""));              
        System.out.println(mover.moveCapitalsToFront(null));             
        System.out.println(mover.moveCapitalsToFront("12345"));
    }
}