package src;

public class ConstuctorClass {
    public static void main(String[] args) {
        ConstuctorClassA AInstance = new ConstuctorClassA(2);

        System.out.println("AInstance.a : " + AInstance.a);

        /**
         * 컴파일러를 통해 기본 생성자 생성(default constructor)
         * 기본 생성자 : 매개변수가 없는 생성자
         */
        ConstuctorClassB BInstance = new ConstuctorClassB();

        BInstance.aInsert(2);

        System.out.println("BInstance.a : " + BInstance.a);
    }
}

class ConstuctorClassA {
    int a = 1;

    ConstuctorClassA(int A) {
        this.a = A;
    }
}

class ConstuctorClassB {
    int a = 1;

    void aInsert(int A) {
        this.a = A;
    }
}