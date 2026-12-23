import java.util.Arrays;

public class Lecture {

    /* void greet() {
        System.out.println("Hello World!");
    } */


    /* static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    } */


    // Pass by value as a primitive
    /* static int add(int a) {
        a++;
        System.out.println(a);
        return 0;
    } */


    // pass by value as a non primitive 
    /* static void update(int temp[]) {
        temp[0] = 69;
        System.out.println(Arrays.toString(temp));
    } */


    
    // Pass by reference java does not support
    static void updation(int temp[]) {
        temp = new int[] { 100, 200, 300 };
        System.out.println(Arrays.toString(temp));
    }


    public static void main(String[] args) {
        /* Lecture obj = new Lecture();
        obj.greet(); */

        /* int sum = calculateSum(2, 5);
        System.out.println(sum); */

        /* int a = 10;
        Lecture.add(a);
        System.out.println(a);  */



        /* int arr[] = { 10, 20, 30, 40, 50 };
        Lecture.update(arr);
        System.out.println(Arrays.toString(arr)); */



        int arr[] = { 10, 20, 30 };
        Lecture.updation(arr);
        System.out.println(Arrays.toString(arr));
    }
}
