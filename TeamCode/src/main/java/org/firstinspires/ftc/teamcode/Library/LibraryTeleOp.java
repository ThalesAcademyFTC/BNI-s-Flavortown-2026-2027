package org.firstinspires.ftc.teamcode.Library;


//we love billy dignam
public class LibraryTeleOp {

    public LibraryMain main;

    public LibraryTeleOp (LibraryMain libMain) {

        this.main = libMain;
    }

    public void robotMovement(double x, double y, double turn){

        double denominator = Math.max(Math.abs(y)+ Math.abs(x) + Math.abs(turn), 1);

        double motorFLPower = (y + x + turn) / denominator;
        double motorBLPower = (y - x + turn) / denominator;
        double motorFRPower = (y - x - turn) / denominator;
        double motorBRPower = (y + x - turn) / denominator;

        main.motorFL.setPower(motorFLPower);
        main.motorBL.setPower(motorBLPower);
        main.motorFR.setPower(motorFRPower);
        main.motorBR.setPower(motorBRPower);
    }

    public void launchFunction(double speed){

        main.launchMotor.setPower(speed);

    }

    public void intakeFunction(double speed){

        main.intakeMotor.setPower(speed);

        main.storageMotor.setPower(speed);

    }

    public void fire(){

        main.servoLaunch.getDirection();

    }

    public void detract(){

        main.servoLaunch.getDirection();

    }

    //public void flowerFunction()
        // flower function?


    //public void autoLineUp()
       //automatic line up (for shooting)




}   //leftDoubleDouble
// robot.explode();


