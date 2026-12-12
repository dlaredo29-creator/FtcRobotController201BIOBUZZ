package org.firstinspires.ftc.teamcode.pedro.paths;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class redside {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose path1 = poseFactory.of(57.2711, 29.7743, 90);
    private final Pose point2Start = poseFactory.of(57.2711, 29.7743, 0);
    private final Pose point2 = poseFactory.of(94.2029, 6.9632, 270);
    private final Pose point3 = poseFactory.of(34.6826, 43.7379, 270);
    private final Pose point4Start = poseFactory.of(34.6826, 43.7379, 270);
    private final Pose point4 = poseFactory.of(60.5146, 111.8331, 270);
    private final Pose point4Control1 = poseFactory.of(28.838, 133.03, 0);
    private final Pose point5 = poseFactory.of(47.0421, 133.9044, 90);
    private final Pose point6Start = poseFactory.of(47.0421, 133.9044, 90);
    private final Pose point6 = poseFactory.of(57.3656, 116.928, 270);
    private final Pose point7 = poseFactory.of(17.7103, 106.859, 270);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.line(point6, point7).constant(point7);
    }
}
