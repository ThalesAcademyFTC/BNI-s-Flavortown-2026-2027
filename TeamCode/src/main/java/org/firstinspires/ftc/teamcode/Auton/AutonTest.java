package org.firstinspires.ftc.teamcode.Auton;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Library.LibraryAuton;
import org.firstinspires.ftc.teamcode.Library.LibraryCamera;
import org.firstinspires.ftc.teamcode.Library.LibraryMain;
import org.firstinspires.ftc.teamcode.Library.LibrarySensor;
import org.firstinspires.ftc.teamcode.Library.LibraryTeleOp;


@Autonomous
public class AutonTest extends LinearOpMode {

    public LibraryMain libraryMain;

    public LibraryAuton libraryAuton;

    public LibraryCamera libraryCamera;

    public LibrarySensor librarySensor;

    public LibraryTeleOp libraryTeleOp;

    double speed = .5;

    public void runOpMode() {

        libraryMain = new LibraryMain(this, LibraryMain.Drive.MAIN);

        libraryTeleOp = new LibraryTeleOp(libraryMain);

        libraryAuton = new LibraryAuton(libraryMain, libraryTeleOp);

        librarySensor = new LibrarySensor(libraryMain, libraryTeleOp, libraryAuton);

        libraryCamera = new LibraryCamera(this ,libraryMain, librarySensor, libraryAuton);


        waitForStart();

        //libraryAuton.turnLeft(50, .2);

        libraryAuton.moveForward(10,.2);

        sleep(500);

       // libraryAuton.turnLeft(50, .2);

    }
}
