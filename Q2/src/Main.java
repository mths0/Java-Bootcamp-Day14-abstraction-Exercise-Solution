public class Main {
    public static void main(String[] args) {

        // MovablePoint
        MovablePoint movablePoint1 = new MovablePoint(0, 0, 10, 10);
        MovablePoint movablePoint2 = new MovablePoint(0, 0, 1, 1);
        MovablePoint movablePoint3 = new MovablePoint(0, 0, 50, 50);

        System.out.println("MovablePoint:");
        System.out.println("Starting point for all points");
        System.out.println("movablePoint1 x=" + movablePoint1.getX() + " xSpeed=" + movablePoint1.getxSpeed() + " y=" + movablePoint1.getY() + " ySpeed=" + movablePoint1.getySpeed());
        System.out.println("movablePoint2 x=" + movablePoint2.getX() + " xSpeed=" + movablePoint2.getxSpeed() + " y=" + movablePoint2.getY() + " ySpeed=" + movablePoint2.getySpeed());
        System.out.println("movablePoint3 x=" + movablePoint3.getX() + " xSpeed=" + movablePoint3.getxSpeed() + " y=" + movablePoint3.getY() + " ySpeed=" + movablePoint3.getySpeed());

        System.out.println();

        System.out.println("Moving points up:");
        movablePoint1.moveUp();
        movablePoint2.moveUp();
        movablePoint3.moveUp();
        System.out.println("movablePoint1 x=" + movablePoint1.getX() + " y=" + movablePoint1.getY());
        System.out.println("movablePoint2 x=" + movablePoint2.getX() + " y=" + movablePoint2.getY());
        System.out.println("movablePoint3 x=" + movablePoint3.getX() + " y=" + movablePoint3.getY());

        System.out.println();

        System.out.println("Moving points right:");
        movablePoint1.moveRight();
        movablePoint2.moveRight();
        movablePoint3.moveRight();
        System.out.println("movablePoint1 x=" + movablePoint1.getX() + " y=" + movablePoint1.getY());
        System.out.println("movablePoint2 x=" + movablePoint2.getX() + " y=" + movablePoint2.getY());
        System.out.println("movablePoint3 x=" + movablePoint3.getX() + " y=" + movablePoint3.getY());System.out.println();

        System.out.println();

        System.out.println("Moving points down:");
        movablePoint1.moveDown();
        movablePoint2.moveDown();
        movablePoint3.moveDown();
        System.out.println("movablePoint1 x=" + movablePoint1.getX() + " y=" + movablePoint1.getY());
        System.out.println("movablePoint2 x=" + movablePoint2.getX() + " y=" + movablePoint2.getY());
        System.out.println("movablePoint3 x=" + movablePoint3.getX() + " y=" + movablePoint3.getY());System.out.println();

        System.out.println();

        System.out.println("Moving points left:");
        movablePoint1.moveLeft();
        movablePoint2.moveLeft();
        movablePoint3.moveLeft();
        System.out.println("movablePoint1 x=" + movablePoint1.getX() + " y=" + movablePoint1.getY());
        System.out.println("movablePoint2 x=" + movablePoint2.getX() + " y=" + movablePoint2.getY());
        System.out.println("movablePoint3 x=" + movablePoint3.getX() + " y=" + movablePoint3.getY());

    }
}
