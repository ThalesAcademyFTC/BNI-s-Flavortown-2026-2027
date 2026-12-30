package org.firstinspires.ftc.teamcode.TeleOp;


import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Library.LibraryAuton;
import org.firstinspires.ftc.teamcode.Library.LibraryCamera;
import org.firstinspires.ftc.teamcode.Library.LibraryMain;
import org.firstinspires.ftc.teamcode.Library.LibrarySensor;
import org.firstinspires.ftc.teamcode.Library.LibraryTeleOp;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;

@TeleOp
public class Teleop extends OpMode {

    public LibraryMain libraryMain;

    public LibraryTeleOp libraryTeleOp;

     public LibrarySensor librarySensor;

     public LibraryCamera libraryCamera;

     public LibraryAuton libraryAuton;

     public Limelight3A limelight;

     public AprilTagPoseFtc pose;

     private ElapsedTime runtime = new ElapsedTime();

     double triggerTime = 0;

     double speed = .4;

     boolean BOOlean = true;

     public void init() {

         libraryMain = new LibraryMain(this, LibraryMain.Drive.MAIN);

         librarySensor = new LibrarySensor(libraryMain, libraryTeleOp, libraryAuton);

         libraryAuton = new LibraryAuton(libraryMain, libraryTeleOp);

         libraryCamera = new LibraryCamera(this, libraryMain,librarySensor,libraryAuton,limelight);

         libraryTeleOp = new LibraryTeleOp(libraryMain);

         //libraryMain.servoLaunch.setPosition(.3);

         //libraryCamera.initializeAprilTag();
     }


     public void start(){

         runtime.reset();

     }


     public void loop() {

         //pose = libraryCamera.tagReferencePositionFromBlue();

         //no comment <3

         double x = (gamepad1.left_stick_x*.75);
         double y = (-gamepad1.left_stick_y*.75);
         double turn = (gamepad1.right_stick_x*.75);

         libraryTeleOp.robotMovement(x,y,turn);

         libraryTeleOp.launchFunction(gamepad2.right_trigger);

         if (gamepad2.left_trigger > .1 && triggerTime == 0){

           triggerTime = runtime.milliseconds();
           libraryTeleOp.launchFunction(0.5);

         } else if ((runtime.milliseconds() - triggerTime) > libraryTeleOp.launchTime){

             libraryTeleOp.fire();
             triggerTime = 0;
         }


         if (gamepad2.right_stick_y < -.1){

            libraryTeleOp.intakeFunction(speed);

         } else if (gamepad2.right_stick_y > .1){

             libraryTeleOp.intakeFunction(-speed);

         }

         if (gamepad2.dpad_up) {

             libraryTeleOp.fire();

         } else if (gamepad2.dpad_down) {

             libraryTeleOp.unFire();

         }

         if(gamepad2.left_stick_x < -.1){

             libraryTeleOp.turretFunction(-speed);

         } else if (gamepad2.left_stick_x > .1){

             libraryTeleOp.turretFunction(speed);

         }

         if(gamepad2.xWasPressed()){

             libraryTeleOp.launchFunction(0);

         } else if (gamepad2.yWasPressed()){

             libraryTeleOp.unFire();

         }
     }

 }
