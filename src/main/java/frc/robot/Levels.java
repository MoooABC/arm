package frc.robot;

public enum Levels {
    L1(-1), L2(-1), L3(-1);

    private final double angle;

    Levels(double angle) {
        this.angle = angle;
    }

    public double getAngle() {
        return angle;
    }
}
