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
//@Autonomous(name = "Red Close",group = "Red Autos")
//public class RedFarFull extends robotOpMode {
//    private AutoPaths paths;
//    private static final PoseFactory poseFactory = PoseFactory.degrees();
//
//
//    @Override
//    public void init(){
//        super.init();
//        paths = new AutoPaths();
//        robot.drivetrain.setPose(poseFactory.of(56, 8, 90));
//
//        //init paths object
//    }
//
//
//    @Override
//    public void start(){
//        schedule (
//                sequential(
//                        //robotOpMode.shoot(),
//                        robot.drivetrain.followPath(paths.()),
//                        robot.drivetrain.followPath(paths.pickup()),
//                        robot.drivetrain.followPath(paths.toCross()),
//                        robot.drivetrain.followPath(paths.crossing()),
//                        // robotOpMode.shoot(),
//                        robot.drivetrain.followPath(paths.toPark())
//                )
//        );
//    }
//
//
//
//    public class AutoPaths {
//
//        private final PoseFactory poseFactory = PoseFactory.degrees();
//
//        private final Pose start = poseFactory.of(59.1162, 133.2263, 270);
//        private final Pose crossing = poseFactory.of(59.1162, 10.75, 90);
//        private final Pose toParkPrep = poseFactory.of(41.3668, 111.419, 76.0072);
//        private final Pose toParkPrepControl1 = poseFactory.of(13.6017, 0, 0);
//        private final Pose toPark = poseFactory.of(11.2222, 121.5115, 180);
//
//        public Path crossing() {
//            return Paths.line(start, crossing).linear(start, crossing);
//        }
//
//        public Path toParkPrep() {
//            return Paths.curve(crossing, toParkPrepControl1, toParkPrep).tangent();
//        }
//
//        public Path toPark() {
//            return Paths.line(toParkPrep, toPark).constant(toPark);
//        }
//    }
//
//
//
//}
