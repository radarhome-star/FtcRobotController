package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Combined Runner", group = "TeamCode")
public class CombinedRunner extends LinearOpMode {

    @Override
    public void runOpMode() {
        initCodeA();
        initCodeB();

        waitForStart();

        while (opModeIsActive()) {
            stepCodeA();
            stepCodeB();
            telemetry.update();
        }
    }

    private void initCodeA() {
        // Hardware/config setup for code A
    }

    private void initCodeB() {
        // Hardware/config setup for code B
    }

    private void stepCodeA() {
        // Non-blocking logic for code A (e.g., read HuskyLens, add telemetry)
    }

    private void stepCodeB() {
        // Non-blocking logic for code B (e.g., drive/mechanism/telemetry)
    }
}
