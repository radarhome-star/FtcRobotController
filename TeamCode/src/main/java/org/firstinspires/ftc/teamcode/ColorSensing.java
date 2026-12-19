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
                    // Ignore unlearned/unassigned detections (id <= 0)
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

            StringBuilder seenColors = new StringBuilder();
            if (redCount > 0) {
                seenColors.append("Red ");
            }
            if (blueCount > 0) {
                seenColors.append("Blue ");
            }
            if (yellowCount > 0) {
                seenColors.append("Yellow ");
            }
            if (seenColors.length() == 0) {
                seenColors.append("None");
            }

            telemetry.addData("Colors Seen", seenColors.toString().trim());
            telemetry.addData("Total Balls Seen", totalBalls);
            telemetry.addData("Red (ID 2)", redCount);
            telemetry.addData("Blue (ID 3)", blueCount);
            telemetry.addData("Yellow (ID 1)", yellowCount);
            if (otherColorCount > 0) {
                telemetry.addData("Other IDs", otherColorCount);
            }
            telemetry.update();
        }
    }
}
