
class square {

    int side;

    public int area() {

        return side * side;

    }

    public int perimeter() {
        return 4 * side;

    }

}

class Tommy {
    public void fire() {

        System.out.println("He is firing ");

    }

    public void running() {

        System.out.println("He is running ");
    }
}

class Circle {

    int r;

    public int area() {
        return 2 * 3 * r;
    }
}

public class PracticeOops2 {

    public static void main(String[] args) {

        square sq = new square();

        sq.side = 5;

        //System.out.println(sq.area());

        //System.out.println(sq.perimeter());

        Circle one= new Circle();

        one.r=5;

        System.out.println(one.area());





        Tommy tommy= new Tommy();

        tommy.fire();
        tommy.running();


    }
}
