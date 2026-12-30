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

        libraryMain = new LibraryMain(this, LibraryMain.Drive.TEST);

        libraryTeleOp = new LibraryTeleOp(libraryMain);

        libraryAuton = new LibraryAuton(libraryMain, libraryTeleOp);

        librarySensor = new LibrarySensor(libraryMain, libraryTeleOp, libraryAuton);

        libraryCamera = new LibraryCamera(this, libraryMain, librarySensor, libraryAuton, limelight);

        //telemetry.addData("Turret position", libraryMain.turretMotor.getCurrentPosition());
    }


    public void loop() {
        telemetry.addData("Turret position", libraryMain.turretMotor.getCurrentPosition());

        telemetry.update();

        /*limelight = libraryMain.hwMap.get(Limelight3A.class, "Limelight");
        limelight.setPollRateHz(100); // Sets to check for data 100 times every second
        limelight.start(); // Tells Limelight to start looking


        LLResult result = limelight.getLatestResult();
        //List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
        if (result.isValid() && result != null) {
            double tx = result.getTx(); // How far left or right the target is (degrees)
            double ty = result.getTy(); // How far up or down the target is (degrees)
            telemetry.addData("Target X", tx);
            telemetry.addData("Target Y", ty);
        }

         */

    }
}
