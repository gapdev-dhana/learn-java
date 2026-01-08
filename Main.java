import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        float value = 0;
        Scanner s1 = new Scanner(System.in);
        
        System.out.println("This is the calculater with + , - , / , * ");
        System.out.println("Now Enter the First Value : ");
        int a = s1.nextInt();
        
        System.out.println("Now Enter the operator :");
        char op = s1.next().charAt(0);
        
        System.out.println("Enter the second Value :");
        int b = s1.nextInt();
        
        if(op == '+'){
            value = (float) a + b;
        }else if (op == '-') {
            value = (float) a - b;
        }else if (op == '/'){
            value = (float) a/b;
        }else if (op == '*'){
            value = (float) a * b;
        }else{
            System.out.println("Wrong operator");
        }

        System.out.println("Your Answer is : " + value);

    }
}
