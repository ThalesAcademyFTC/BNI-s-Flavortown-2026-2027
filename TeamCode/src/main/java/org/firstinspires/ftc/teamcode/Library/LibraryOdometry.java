package org.firstinspires.ftc.teamcode.Library;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class LibraryOdometry {

    public LibraryTeleOp libraryTeleOp;

    public LibraryMain libraryMain;

    public LibraryAuton libraryAuton;

    double deltaX;

    double deltaY;

    double phi;

    double x_pos = 0;

    double y_pos = 0;

    double heading = 0;

    double trackwidth = 12; //idk the width of the robot

    double forwardOffset = 0; //idk the offset

    double preLeftEncoderPos = 0;
    double preRightEncoderPos = 0;
    double preCenterEncoderPos = 0;

    public LibraryOdometry(LibraryMain libraryMain, LibraryTeleOp libraryTeleOp, LibraryAuton libraryAuton) {

        this.libraryMain = libraryMain;

        this.libraryTeleOp = libraryTeleOp;

        this.libraryAuton = libraryAuton;

    }

    public void readOdometryWheels() {

        double posLeft  = libraryMain.odometryComputer.readSinglePosition_Caching(libraryMain.LEFT_ODOM);
        double posRight = libraryMain.odometryComputer.readSinglePosition_Caching(libraryMain.RIGHT_ODOM);
        double posCenter  = libraryMain.odometryComputer.readSinglePosition_Caching(libraryMain.CENTER_ODOM);
        double velLeft  = libraryMain.odometryComputer.readSingleVelocity_Caching(libraryMain.LEFT_ODOM);
        double velRight = libraryMain.odometryComputer.readSingleVelocity_Caching(libraryMain.RIGHT_ODOM);
        double velCenter  = libraryMain.odometryComputer.readSingleVelocity_Caching(libraryMain.CENTER_ODOM);

        libraryMain.telemetry.addData("Left Position from start : ", posLeft);
        libraryMain.telemetry.addData("Right Position from start : ", posRight);
        libraryMain.telemetry.addData("Center Position from start : ", posCenter);
        libraryMain.telemetry.addData("Left Velocity: ", velLeft);
        libraryMain.telemetry.addData("Right Velocity: ", velRight);
        libraryMain.telemetry.addData("Center Velocity: ", velCenter);

    }

    public void distanceFromStart() {

        double leftEncoderPos = libraryMain.odometryComputer.readSinglePosition_Caching(libraryMain.LEFT_ODOM) - preLeftEncoderPos;
        double rightEncoderPos = libraryMain.odometryComputer.readSinglePosition_Caching(libraryMain.RIGHT_ODOM) - preRightEncoderPos;
        double centerEncoderPos = libraryMain.odometryComputer.readSinglePosition_Caching(libraryMain.CENTER_ODOM) - preCenterEncoderPos;

        phi = (leftEncoderPos - rightEncoderPos) / trackwidth;
        double delta_middle_pos = (leftEncoderPos + rightEncoderPos) / 2;
        double delta_perp_pos = centerEncoderPos - forwardOffset * phi;

        deltaX = delta_middle_pos * Math.cos(heading) - delta_perp_pos * Math.sin(heading);
        deltaY = delta_middle_pos * Math.sin(heading) + delta_perp_pos * Math.cos(heading);

        x_pos += deltaX;
        y_pos += deltaY;
        heading += phi;

        preCenterEncoderPos = leftEncoderPos;
        preRightEncoderPos = rightEncoderPos;
        preCenterEncoderPos = centerEncoderPos;

        libraryMain.telemetry.addData("Change in x position: ", x_pos);
        libraryMain.telemetry.addData("Change in y position: ", y_pos);
        libraryMain.telemetry.addData("Change in heading: ", heading);

    }
}
