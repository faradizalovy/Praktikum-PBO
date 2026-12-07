public class MotorDemo {
    public static void main(String[] args) {
        MotorAbstract motor1 = new MotorAbstract();
        motor1.displayStatus();

        motor1.setPlatNomor("B 0838 XZ");
        motor1.setKecepatan(50);
        motor1.displayStatus();

        MotorAbstract motor2 = new MotorAbstract();
        motor2.setPlatNomor("N 9840 AB");
        motor2.setIsMesinOn(true);
        motor2.setKecepatan(-20);
        motor2.displayStatus();

        MotorAbstract motor3 = new MotorAbstract();
        motor3.setPlatNomor("D 8343 CV");
        motor3.setKecepatan(60);
        motor3.displayStatus();
    }
}