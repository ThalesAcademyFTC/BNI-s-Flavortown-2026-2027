package org.firstinspires.ftc.teamcode.Library;


//we love billy dignam
public class LibraryTeleOp {

    public LibraryMain libraryMain;

    public double launchSpeed = 0.5;

    public int launchTime = 2000;

    public LibraryTeleOp (LibraryMain libMain) {

        this.libraryMain = libMain;
    }

    public void robotMovement(double x, double y, double turn){

        double denominator = Math.max(Math.abs(y)+ Math.abs(x) + Math.abs(turn), 1);

        double motorFLPower = (y + x + turn) / denominator;
        double motorBLPower = (y - x + turn) / denominator;
        double motorFRPower = (y - x - turn) / denominator;
        double motorBRPower = (y + x - turn) / denominator;

        libraryMain.motorFL.setPower(motorFLPower);
        libraryMain.motorBL.setPower(motorBLPower);
        libraryMain.motorFR.setPower(motorFRPower);
        libraryMain.motorBR.setPower(motorBRPower);
    }


    public void turretFunction(double speed){

        libraryMain.turretMotor.setPower(speed);

    }

    public void launchFunction(double speed){

        libraryMain.launchMotor.setPower(speed);

    }

    public void launch (int timing){

        // turn on launch motor
        libraryMain.launchMotor.setPower(launchSpeed);
        // after a couple of seconds, turn on other motor?
        fire();
    }

    public void intakeFunction(double speed){

        libraryMain.intakeMotor.setPower(speed);

        //libraryMain.storageMotor.setPower(speed);

    }

    public void fire(){

        libraryMain.storageMotor.setPower(launchSpeed);

    }

    public void unFire(){

        libraryMain.storageMotor.setPower(0);

    }



    //public void flowerFunction()
        // flower function?


    //public void autoLineUp()
       //automatic line up (for shooting)




}   //leftDoubleDouble
// robot.explode();


