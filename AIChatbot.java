import java.util.Scanner;
public class AIChatbot{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String message;
        System.out.println("AI Chatbot Started!");
        System.out.println("Type'bye'to exit.");
        while(true){
System.out.println("You:");
message = sc.nextLine().toLowerCase();
if(message.equals("hi")){
    System.out.println("Bot:Hello!");
}
else if(message.equals("how are you")){
    System.out.println("Bot:I am fine.");
}
else if (message.equals("bye")){
    System.out.println("Bot:Goodbye!");
    break;
}
else{
    System.out.println("Bot:I don't understand.");
}
        }
        sc.close();
    }
    }