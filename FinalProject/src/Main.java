/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 */


import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        Gira gira = new Gira();
        executeOperations(in, gira);
        in.close();
    }
}