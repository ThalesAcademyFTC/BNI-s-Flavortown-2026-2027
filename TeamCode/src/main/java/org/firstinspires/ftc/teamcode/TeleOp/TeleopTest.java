package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Library.LibraryAuton;
import org.firstinspires.ftc.teamcode.Library.LibraryCamera;
import org.firstinspires.ftc.teamcode.Library.LibraryMain;
import org.firstinspires.ftc.teamcode.Library.LibrarySensor;
import org.firstinspires.ftc.teamcode.Library.LibraryTeleOp;

import java.util.List;


@TeleOp
public class TeleopTest extends OpMode {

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

        telemetry.addData("Turret position", libraryMain.turretMotor.getCurrentPosition());
    }


    public void loop() {

        telemetry.update();

        /*limelight = libraryMain.hwMap.get(Limelight3A.class, "Limelight");
        limelight.setPollRateHz(100); // Sets to check for data 100 times every second
        limelight.start(); // Tells Limelight to start looking


        LLResult result = limelight.getLatestResult();
        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        for (LLResultTypes.FiducialResult fiducial : fiducials) {
            int id = fiducial.getFiducialId(); // The ID number of the fiducial
            double x = fiducial.getTargetXDegrees(); // Where it is (left-right)
            double y = fiducial.getTargetYDegrees(); // Where it is (up-down)
            Pose3D distance = fiducial.getRobotPoseFieldSpace();
            telemetry.addData("Fiducial " + id, "is " + x + " units away from center");
        }


         */

        libraryAuton.turnLeft(50, .2);

    }
}
