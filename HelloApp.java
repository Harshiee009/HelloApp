public class HelloApp {
    public static void main(String[] args) {
        String welcome;
        if(args.length == 0){
            welcome = "Hello, World!";
        }else{
            String names = String.join(", ", args);
            welcome = "Hello, " + names + "!";
        }
        System.out.println(welcome);
    }
}