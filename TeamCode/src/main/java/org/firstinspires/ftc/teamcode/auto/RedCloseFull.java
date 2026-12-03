package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.robotCore.robotOpMode;

@Autonomous(name = "Red Close Full",group = "Red Autos")
public class RedCloseFull extends robotOpMode {
    private AutoPaths paths;
    private static final PoseFactory poseFactory = PoseFactory.degrees();


    @Override
    public void init() {
        super.init();
        paths = new AutoPaths();
        robot.drivetrain.setPose(poseFactory.of(61.2308, 8, 90));

        //init paths object
    }


    @Override
    public void start() {
        schedule(
                sequential(
                        //robotOpMode.shoot(),
                        robot.drivetrain.followPath(paths.swingOut()),
                        robot.drivetrain.followPath(paths.toCross()),
                        robot.drivetrain.followPath(paths.crossing()),
                        // robotOpMode.shoot(),
                        robot.drivetrain.followPath(paths.toPark())
                )
        );
    }


    public class AutoPaths {

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(61.2308, 8, 90);
        private final Pose swingOut = poseFactory.of(21.6085, 22.9266, 90);
        private final Pose toCross = poseFactory.of(58.089, 38.3305, 270);
        private final Pose crossing = poseFactory.of(57.0479, 124.3611, 270);
        private final Pose toPark = poseFactory.of(10.795, 117.7623, 270);

        public Path swingOut() {
            return Paths.line(start, swingOut).constant(swingOut);
        }

        public Path toCross() {
            return Paths.line(swingOut, toCross).constant(toCross);
        }

        public Path crossing() {
            return Paths.line(toCross, crossing).constant(crossing);
        }

        public Path toPark() {
            return Paths.line(crossing, toPark).constant(toPark);
        }
    }
}
