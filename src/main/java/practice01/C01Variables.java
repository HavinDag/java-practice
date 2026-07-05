package practice01;

public class C01Variables {
    public static void main(String[] args) {
        int age = 20;
        System.out.println(age);

        int n = 8;
        System.out.println(n);
        System.out.println("n = " + n);
        System.out.println("n = " + n);//soutv

        int myAge = age;
        System.out.println(myAge);

        String name = "Lili";
        System.out.println(name);
        System.out.println("name = " + name);

        String herName = name;
        System.out.println(herName);
        System.out.println("herName = " + herName);

        name = "Lila";
        System.out.println("name = " + name);

        System.out.println("herName = " + herName);//Lili

        herName = "Lila";
        System.out.println("herName = " + herName);//Lila

    }
}
