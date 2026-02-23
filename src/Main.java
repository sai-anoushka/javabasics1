//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        World world = new World(); //New State
        Thread t1 = new Thread(world);
        t1.start(); //Runnable
        for (int i = 0; i < 10000; i++) {
            System.out.println("Hello");
        }
    }
}