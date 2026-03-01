package src;

class CSuper {
    public int a = 10;

    public void method1() {
        System.out.println("super1");
    }

    public void method2() {
        System.out.println("super2");
    }
}

public class AnonymityClass {
    public static void main(String[] args) {
        CSuper c = new CSuper();

        c.method2();

        CSuper sub = new CSuper() {
            public int b = 20;

            public void method1() {
                System.out.println("sub1");

                method3();
            }

            public void method3() {
                System.out.println("sub3");

                System.out.println("b : " + this.b);
            }
        };

        sub.method1();
        sub.method2();

        System.out.println("sub.a : " + sub.a);

        /**  
        sub.method3();
        System.out.println("sub.b : " + sub.b);

        method3, b의 경우 익명 클래스 내부에 선언된 메서드, 변수이므로
        외부에서 접근이 불가능하다. (컴파일 에러)
        - public으로 선언되었지만 private로 동작
        - 익명 클래스의 경우 이름이 없기때문에 타입을 무조건 부모 클래스 타입으로 선언해야한다. (CSuper sub)
        - 타입이 부모 클래스이기 때문에 컴파일러는 부모 클래스에 존재하지 않는 메서드, 변수에 접근할 수 없다고 판단

        */
    }
}
