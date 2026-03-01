package src;

public class SuperClass {
    public int a;

    public SuperClass(int A) {
        /* this 는 ChildClass의 인스턴스 */
        this.setA(A);
    }

    public static void main(String[] args) {
        ChildClass childClass = new ChildClass(1);

        childClass.call();
    }

    public void setA(int A) {
        this.a = A * 10;
    }
}

class ChildClass extends SuperClass {
    int a;

    ChildClass(int A) {
        super(A);

        this.a = A;
    }

    public void call() {
        System.out.println("super.a : " + super.a);
        System.out.println("this.a : " + this.a);
    }

    public void setA(int A) {
        super.a = A * 100;
    }
}
