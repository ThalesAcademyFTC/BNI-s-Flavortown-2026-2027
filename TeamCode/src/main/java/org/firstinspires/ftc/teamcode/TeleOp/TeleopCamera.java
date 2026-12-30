package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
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

    double speed = .5;

    double sign = 0;
    double turretPower = .15;

    double initialPosition;

    double lastTx = 0;
    double lastTy = 0;
    double lastTa = 0;

    double lastBearing;


    public void init() {

        libraryMain = new LibraryMain(this, LibraryMain.Drive.TEST);

        libraryTeleOp = new LibraryTeleOp(libraryMain);

        libraryAuton = new LibraryAuton(libraryMain, libraryTeleOp);

        librarySensor = new LibrarySensor(libraryMain, libraryTeleOp, libraryAuton);

        libraryCamera = new LibraryCamera(this, libraryMain, librarySensor, libraryAuton, limelight);

       // initialPosition = libraryMain.turretMotor.getCurrentPosition();

       // telemetry.addData("Turret position", libraryMain.turretMotor.getCurrentPosition());
    }


    public void loop() {

       // telemetry.addData("Turret position", libraryMain.turretMotor.getCurrentPosition());
        telemetry.addData("Last Tx", lastTx);
        if (lastTx > 5 && lastTx < -5) {
            telemetry.addData("Turret", "Aligned");
        }

        double x = (gamepad1.left_stick_x*.75);
        double y = (-gamepad1.left_stick_y*.75);
        double turn = (gamepad1.right_stick_x*.75);

        //libraryTeleOp.robotMovement(x,y,turn);

        telemetry.update();

        limelight = libraryMain.hwMap.get(Limelight3A.class, "Limelight");
        limelight.setPollRateHz(100); // Sets to check for data 100 times every second
        limelight.start(); // Tells Limelight to start looking


        LLResult result = limelight.getLatestResult();
        if (libraryMain.turretMotor.getPower() == 0 && result.isValid()) {
            telemetry.addData("Turret", "Not moving");
        }
        //List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        if (result.isValid()) {
                //Pose3D robotPose = result.getBotpose();
                double tx = result.getTx(); // How far left or right the target is (degrees)
                double ty = result.getTy(); // How far up or down the target is (degrees)
                double ta = result.getTa(); // How big the target looks (0%-100% of the image)
                if (tx > 5) {
                    libraryCamera.turnTurretLeft(Math.abs(tx)*.8, speed);
                    telemetry.addLine("Turret is moving right...");
                } else if (tx < -5) {
                    libraryCamera.turnTurretRight(Math.abs(tx)*.8, speed);
                    telemetry.addLine("Turret is moving left...");
                } else if (((tx < 5 && tx > -5) || ((lastTx < 5 && lastTx > -5) && libraryMain.turretMotor.getPower() == 0))) {
                    //telemetry.addLine("Turret is aligned");
                    telemetry.addData("Target X", tx);
                    telemetry.addData("Target Y", ty);
                    telemetry.addData("Target Area", ta);
                }

                telemetry.addData("Target X", tx);
                telemetry.addData("Target Y", ty);
                telemetry.addData("Target Area", ta);

                lastTx = tx;
                lastTy = ty;
                lastTa = ta;
                //lastBearing = robotPose.getOrientation().getYaw();

        } else {
            telemetry.addData("Limelight", "No Targets; Searching For Targets...");
            if (!result.isValid()) {
                libraryMain.turretMotor.setPower(-gamepad2.left_stick_x * .25);
            }
           /* if (!result.isValid()) {
                libraryMain.turretMotor.setPower((lastTx/-lastTx) * -.15);
            } else {
                libraryMain.turretMotor.setPower(0);
            }

            */
        }
//get bearing of the robot and if past a certain threshold move turret accordingly
        //get lastposition of apriltag and work with the robot pose to determine turn dist


    }
}
