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

@Autonomous(name = "Simple",group = "Blue Autos")
public class SimpleLine extends robotOpMode {
    private AutoPaths paths;
    private static final PoseFactory poseFactory = PoseFactory.degrees();

    @Override
    public void init() {
        super.init();
        paths = new AutoPaths();
        robot.drivetrain.setPose(poseFactory.of(61, 9.6158, 90));
    }


    @Override
    public void start() {
        schedule(
                sequential(
                        robot.drivetrain.followPath(paths.path1()),
                        robot.drivetrain.followPath(paths.path2())
                )
        );
    }

    public class AutoPaths {

        private final PoseFactory poseFactory = PoseFactory.degrees();


        private final Pose start = poseFactory.of(61, 9.6158, 90);
        private final Pose path1 = poseFactory.of(61, 125.5628, 90);
        private final Pose point2 = poseFactory.of(10.0984, 119.1822, 0);

        public Path path1() {
            return Paths.line(start, path1).constant(path1);
        }

        public Path path2() {
            return Paths.line(path1, point2).constant(point2);
        }
    }
}


