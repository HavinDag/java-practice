package practice01;

public class C04Concatenation {
    public static void main(String[] args) {

        String str1 = "London";
        String str2 = "Paris";
        int num1 = 5;
        int num2 = 3;

        System.out.println(str1+num1+str2);
        System.out.println(num1+num2+str1);
        System.out.println(str1+(num1+num2)+str2);
        System.out.println(num1-num2+str2+num1*num2);
        System.out.println(str1+(num1-num2)+(num1-num2));
        System.out.println(str1+(num1*num1-num2));
        System.out.println(num1+(num2+str2));
        System.out.println(""+num1+num2+str2);
    }
}
