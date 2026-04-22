import java.util.ArrayList;
import java.util.List;

class fizzbuzztest{
    
    static List<String> buzzfinder(int n){
        List<String> result = new ArrayList<>();
       

        for (int i = 1; i <=n; i++){
            if ( i % 15 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }

        return result;
    }


    public static void main(String[] args){
        System.out.print(buzzfinder(1));
        System.out.print(buzzfinder(15));
    }
}