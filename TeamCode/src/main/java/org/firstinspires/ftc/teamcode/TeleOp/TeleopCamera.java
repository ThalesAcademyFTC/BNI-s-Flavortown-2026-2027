package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Library.LibraryAuton;
import org.firstinspires.ftc.teamcode.Library.LibraryCamera;
import org.firstinspires.ftc.teamcode.Library.LibraryMain;
import org.firstinspires.ftc.teamcode.Library.LibrarySensor;
import org.firstinspires.ftc.teamcode.Library.LibraryTeleOp;

import java.util.List;


@TeleOp
public class TeleopCamera extends OpMode {

    public LibraryMain libraryMain;
    public LibraryTeleOp libraryTeleOp;
    public LibraryCamera libraryCamera;
    public LibrarySensor librarySensor;

    public Limelight3A limelight;

    public LibraryAuton libraryAuton;

    double speed = 1;

    double initialPosition;


    public void init() {

        libraryMain = new LibraryMain(this, LibraryMain.Drive.MAIN);

        libraryTeleOp = new LibraryTeleOp(libraryMain);

        libraryAuton = new LibraryAuton(libraryMain, libraryTeleOp);

        librarySensor = new LibrarySensor(libraryMain, libraryTeleOp, libraryAuton);

        libraryCamera = new LibraryCamera(this, libraryMain, librarySensor, libraryAuton, limelight);

       // initialPosition = libraryMain.turretMotor.getCurrentPosition();

        telemetry.addData("Turret position", libraryMain.turretMotor.getCurrentPosition());
    }


    public void loop() {

        telemetry.update();

        limelight = libraryMain.hwMap.get(Limelight3A.class, "Limelight");
        limelight.setPollRateHz(100); // Sets to check for data 100 times every second
        limelight.start(); // Tells Limelight to start looking


        LLResult result = limelight.getLatestResult();
        //List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        if (result.isValid()) {
                double tx = result.getTx(); // How far left or right the target is (degrees)
                double ty = result.getTy(); // How far up or down the target is (degrees)
                double ta = result.getTa(); // How big the target looks (0%-100% of the image)
                if (tx > 3) {
                    libraryCamera.turnTurretLeft(Math.abs(tx), .2);
                } else if (tx < -3) {
                    libraryCamera.turnTurretRight(Math.abs(tx), .2);
                } else {
                    libraryMain.turretMotor.setPower(0);
                }


                telemetry.addData("Target X", tx);
                telemetry.addData("Target Y", ty);
                telemetry.addData("Target Area", ta);
        } else {
            telemetry.addData("Limelight", "No Targets");
            if (libraryMain.turretMotor.getCurrentPosition() >= 3) {
                libraryMain.turretMotor.setPower(0);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

                libraryMain.turretMotor.setTargetPosition(-15);
                libraryMain.turretMotor.setPower(-.1);

                libraryMain.turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

                while (libraryMain.turretMotor.isBusy()) {

                    libraryMain.telemetry.addData("Turret moving", "%7d / % 7d", libraryMain.turretMotor.getCurrentPosition(), libraryMain.turretMotor.getTargetPosition());

                }

                libraryMain.turretMotor.setPower(0);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            } else if (libraryMain.turretMotor.getCurrentPosition() <= -3) {
                libraryMain.turretMotor.setPower(0);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

                libraryMain.turretMotor.setTargetPosition(15);
                libraryMain.turretMotor.setPower(.1);

                libraryMain.turretMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

                while (libraryMain.turretMotor.isBusy()) {

                    libraryMain.telemetry.addData("Turret moving", "%7d / % 7d", libraryMain.turretMotor.getCurrentPosition(), libraryMain.turretMotor.getTargetPosition());

                }

                libraryMain.turretMotor.setPower(0);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                libraryMain.turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            }
        }
//get bearing of the robot and if past a certain threshold move turret accordingly
    }
}
