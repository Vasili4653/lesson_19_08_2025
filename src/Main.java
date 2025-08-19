import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        for(String arg : args){
            System.out.println(arg);
        }
        Map<String, String> allEnvs = System.getenv();
        System.out.println(allEnvs);
        String s = System.getenv("Java_test");//вызов переменной среды
        System.out.println(s);
        System.out.println(System.getenv("USER"));
        System.out.println(System.getenv("PASSWORD"));
    }
}