package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Color Sensing Ball Counter", group = "TeamCode")
public class ColorSensing extends LinearOpMode {

    private static final int YELLOW_ID = 1;
    private static final int RED_ID = 2;
    private static final int BLUE_ID = 3;

    private HuskyLens huskyLens;

    @Override
    public void runOpMode() {
        huskyLens = hardwareMap.get(HuskyLens.class, "huskylens");
        huskyLens.selectAlgorithm(HuskyLens.Algorithm.COLOR_RECOGNITION);

        telemetry.addData("Status", "Initialized - Waiting for Start");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            HuskyLens.Block[] blocks = huskyLens.blocks();

            int totalBalls = 0;
            int yellowCount = 0;
            int redCount = 0;
            int blueCount = 0;
            int otherColorCount = 0;

            if (blocks != null) {
                for (HuskyLens.Block block : blocks) {
                    if (block.id <= 0) {
                        continue;
                    }

                    totalBalls++;

                    if (block.id == YELLOW_ID) {
                        yellowCount++;
                    } else if (block.id == RED_ID) {
                        redCount++;
                    } else if (block.id == BLUE_ID) {
                        blueCount++;
                    } else {
                        otherColorCount++;
                    }
                }
            }

            telemetry.addData("Total Balls Seen", totalBalls);
            telemetry.addData("Yellow (ID 1)", yellowCount);
            telemetry.addData("Red (ID 2)", redCount);
            telemetry.addData("Blue (ID 3)", blueCount);
            if (otherColorCount > 0) {
                telemetry.addData("Other Learned IDs", otherColorCount);
            }
            telemetry.update();
        }
    }
}
