//package org.firstinspires.ftc.teamcode.auto;
//
//import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.commands.Commands.instant;
//import static com.pedropathing.ivy.commands.Commands.waitMs;
//import static com.pedropathing.ivy.commands.Commands.waitUntil;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//
//import com.pedropathing.api.Paths;
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.ivy.Command;
//import com.pedropathing.math.Pose;
//import com.pedropathing.paths.Path;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//
//import org.firstinspires.ftc.teamcode.robotCore.robotOpMode;
//
//
//public class SimpleCurve extends robotOpMode {
//    private AutoPaths paths;
//    private static final PoseFactory poseFactory = PoseFactory.degrees();
//
//    @Override
//    public void init() {
//        super.init();
//        paths = new AutoPaths();
//        robot.drivetrain.setPose(poseFactory.of(80.4682, 8.2308, 90));
//    }
//
//
//    @Override
//    public void start() {
//        schedule(
//                sequential(
//                        robot.drivetrain.followPath(paths.path1()),
//                        robot.drivetrain.followPath(paths.path2())
//                )
//        );
//    }
//
//    private final Pose simpleCurve = poseFactory.of(56, 8, 90);
//    private final Pose path1 = poseFactory.of(51.3834, 118.0608, 124.5456);
//    private final Pose path1Control1 = poseFactory.of(90.2174, 61.6531, 0);
//    private final Pose point2 = poseFactory.of(14.7399, 116.9, 132.9286);
//    private final Pose point2Control1 = poseFactory.of(31.0011, 99.4184, 0);
//
//    public Path path1() {
//        return Paths.curve(simpleCurve, path1Control1, path1).tangent();
//    }
//
//    public Path path2() {
//        return Paths.curve(path1, point2Control1, point2).tangent();
//    }
//    }
//
//
