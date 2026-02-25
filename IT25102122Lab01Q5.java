public class IT25102122Lab01Q5 {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {

        IT25102122Lab01Q5 calc = new IT25102122Lab01Q5();

        int term1 = calc.multiply(3, 4);      
        int term2 = calc.multiply(5, 7);      
        int sum1 = calc.add(term1, term2);    
        int result1 = calc.square(sum1);     

        System.out.println("Result of Expression 1: " + result1);


        int sumA = calc.add(4, 7);            
        int squareA = calc.square(sumA);      
        
        int sumB = calc.add(8, 3);            
        int squareB = calc.square(sumB);      
        
        int result2 = calc.add(squareA, squareB); 

        System.out.println("Result of Expression 2: " + result2);
    }
}