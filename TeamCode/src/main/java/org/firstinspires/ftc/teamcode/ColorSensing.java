package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Color Sensing Ball Counter", group = "TeamCode")
public class ColorSensing extends LinearOpMode {

    // Match these IDs to the order you trained the 3 colors on the HuskyLens
    private static final int COLOR_ID_1 = 1;
    private static final int COLOR_ID_2 = 2;
    private static final int COLOR_ID_3 = 3;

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
            int color1Count = 0;
            int color2Count = 0;
            int color3Count = 0;
            int otherColorCount = 0;

            if (blocks != null) {
                for (HuskyLens.Block block : blocks) {
                    if (block.id <= 0) {
                        continue;
                    }

                    totalBalls++;

                    if (block.id == COLOR_ID_1) {
                        color1Count++;
                    } else if (block.id == COLOR_ID_2) {
                        color2Count++;
                    } else if (block.id == COLOR_ID_3) {
                        color3Count++;
                    } else {
                        otherColorCount++;
                    }
                }
            }

            telemetry.addData("Total Balls Seen", totalBalls);
            telemetry.addData("Color ID " + COLOR_ID_1 + " Count", color1Count);
            telemetry.addData("Color ID " + COLOR_ID_2 + " Count", color2Count);
            telemetry.addData("Color ID " + COLOR_ID_3 + " Count", color3Count);
            if (otherColorCount > 0) {
                telemetry.addData("Other Learned IDs Count", otherColorCount);
            }
            telemetry.update();
        }
    }
}
