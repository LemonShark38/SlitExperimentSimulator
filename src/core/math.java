package core;

public class math
{
    private double wavelength;
    private double sDistance;
    private double time = 0.0;
    private double waveSpeed = 0.05;

    public math(double wavelength, double sDistance)
    {
        this.wavelength = wavelength;
        this.sDistance = sDistance;
    }

    public void udTime(double deltaTime)
    {
        this.time += waveSpeed * deltaTime;
    }

    public double calcDisplacement(double x, double y, double slit1Y, double slit2Y, double slitX)
    {
        double r1 = Math.hypot(x - slitX, y - slit1Y);
        double r2 = Math.hypot(x - slitX, y - slit2Y);

        double k = (2 * Math.PI) / wavelength;
        double omega = 1.0;

        double wave1 = Math.sin(k * r1 - omega * time);
        double wave2 = Math.sin(k * r2 - omega * time);

        return wave1 + wave2;
    }
}
