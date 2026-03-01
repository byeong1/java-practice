package src;

class StaticClassA extends StaticClass {
}

class StaticClassB extends StaticClass {

    
}

public class StaticClass {
    static int a = 1;

    Number b = 1;

    public static void main(String[] args) {
        StaticClassA staticClassA = new StaticClassA();
        StaticClassB staticClassB = new StaticClassB();

        // static 변수: A에서 변경하면 B에서도 변경됨 (공유)
        StaticClass.a = 100;

        System.out.println("StaticClass.a : " + StaticClass.a); // 100
        System.out.println("staticClassA.a : " + staticClassA.a); // 100
        System.out.println("staticClassB.a : " + staticClassB.a); // 100
        System.out.println("static 비교: " + (staticClassA.a == staticClassB.a)); // true

        // non-static 변수: A에서 변경해도 B는 그대로 (독립)
        staticClassA.b = 5.5;
        System.out.println("staticClassA.b : " + staticClassA.b); // 100
        System.out.println("staticClassB.b : " + staticClassB.b); // 1
        System.out.println("non-static 비교: " + (staticClassA.b == staticClassB.b)); // false

        staticClassB.b = 5.5f;
        System.out.println("staticClassB.b : " + staticClassB.b);
        System.out.println("non-static 비교: " + (staticClassA.b == staticClassB.b)); // true

        System.out.println("staticClassA.b : " + staticClassA.b.getClass());
        System.out.println("staticClassB.b : " + staticClassB.b.getClass());
    }
}
