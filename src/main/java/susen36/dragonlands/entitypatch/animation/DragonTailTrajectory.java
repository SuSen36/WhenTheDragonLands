package susen36.dragonlands.entitypatch.animation;

/** Hardcoded ground sweep in model space. Never loads the client animation or an external asset. */
public final class DragonTailTrajectory {
    public enum Sweep { LEFT, RIGHT }
    public record Point(double x, double y, double z) {}
    public record Transform(double x, double y, double z, double bodyYaw) {}
    static final int SECTIONS = 12, CUBE_COORDS = 24;

    private DragonTailTrajectory() {}

    /** Write eight world-space XYZ triples per section, including parent rotations before firstSection. */
    static void corners(Sweep side, double ticks, Transform world, int firstSection, int lastSection, boolean spine, double[] out) {
        sample(side, ticks, world, firstSection, lastSection, spine, false, out);
    }

    /** World centres of tail3, tail7 and tail11, one representative per four model sections. */
    public static void partCenters(Sweep side, double ticks, Transform world, double[] xyz) {
        sample(side, ticks, world, 3, 11, false, true, xyz);
    }

    private static void sample(Sweep side, double ticks, Transform world, int firstSection, int lastSection,
                               boolean spine, boolean centersOnly, double[] out) {
        if (firstSection < 1 || lastSection > SECTIONS || lastSection < firstSection) throw new IllegalArgumentException("Expected tail1 through tail12");
        double angle = Math.toRadians(180 - world.bodyYaw());
        double c = Math.cos(angle)/16, s = Math.sin(angle)/16;
        double[] m = {-c,0,s,world.x(), 0,-1D/16,0,world.y()+1.501F, s,0,c,world.z()};
        double[] v = new double[6];
        double t = Math.max(0, Math.min(2, ticks / 20));
        for (int bone=0; bone<=lastSection+1; ++bone) {
            // root, body, tail1, then all remaining tail joints. Values are model pixels, not blocks.
            v[1] = switch (bone) { case 0 -> 27.5; case 1 -> -52; case 2 -> 7; default -> 0; };
            v[2] = switch (bone) { case 0 -> 0; case 1 -> -19; case 2 -> 53; default -> 10; };
            jointRotation(side == Sweep.LEFT, bone, t, v);
            if (bone == 0) v[4] += 3.1416F;
            append(m, v);
            if (centersOnly) {
                if (bone == 4 || bone == 8 || bone == 12) {
                    int dest = (bone / 4 - 1) * 3;
                    out[dest] = m[3]; out[dest + 1] = m[7]; out[dest + 2] = m[11];
                }
            } else if (bone > firstSection) {
                int dest = (bone-firstSection-1)*CUBE_COORDS;
                for (int k=0; k<8; ++k) {
                    double x=((k&1)==0 ? 1 : -1)*(spine ? 1 : 5);
                    double y=(k&2)==0 ? (spine ? -5 : 5) : (spine ? -9 : -5);
                    double z=((k&4)==0 ? -1 : 1)*(spine ? 3 : 5);
                    for (int row=0; row<12; row+=4) out[dest++]=m[row]*x+m[row+1]*y+m[row+2]*z+m[row+3];
                }
            }
        }
    }

    public static Point worldTip(Sweep side, double ticks, Transform world) {
        double[] far = new double[CUBE_COORDS];
        corners(side, ticks, world, SECTIONS, SECTIONS, false, far);
        return new Point((far[12]+far[21])*0.5, (far[13]+far[22])*0.5, (far[14]+far[23])*0.5);
    }

    private static void append(double[] m, double[] v) {
        // Keep double trig here: table-rounding twelve chained joints drifts from the rendered tail tip.
        double cx=Math.cos(v[3]), sx=Math.sin(v[3]), cy=Math.cos(v[4]), sy=Math.sin(v[4]), cz=Math.cos(v[5]), sz=Math.sin(v[5]);
        for (int row=0; row<12; row+=4) {
            double x=m[row], y=m[row+1], z=m[row+2];
            m[row+3] += x*v[0] + y*v[1] + z*v[2];
            double u=x*cz+y*sz, w=y*cz-x*sz, h=u*sy+z*cy;
            m[row]=u*cy-z*sy;
            m[row+1]=w*cx+h*sx;
            m[row+2]=h*cx-w*sx;
        }
    }

    private static void jointRotation(boolean left, int bone, double t, double[] out) {
        switch (bone) {
            case 0 -> { if (left) leftRoot(t, out); else rightRoot(t, out); }
            case 2 -> { if (left) leftTail1(t, out); else rightTail1(t, out); }
            case 3 -> { if (left) leftTail2(t, out); else rightTail2(t, out); }
            case 4 -> { if (left) leftTail3(t, out); else rightTail3(t, out); }
            case 5 -> { if (left) leftTail4(t, out); else rightTail4(t, out); }
            case 6 -> tail5(t, out);
            case 7 -> tail6(t, out);
            case 8 -> tail7(t, out);
            case 9 -> tail8(t, out);
            case 10 -> rotation(out, 1, 0, 0); // tail9
            case 11 -> rotation(out, 2, 0, 0); // tail10
            default -> rotation(out, 0, 0, 0); // body, tail11 and tail12 only inherit parent motion
        }
    }

    private static void rotation(double[] out, double x, double y, double z) {
        out[3] = Math.toRadians(x);
        out[4] = Math.toRadians(y);
        out[5] = Math.toRadians(z);
    }

    // Invert this phase's strictly increasing time polynomial a*u^3 + b*u^2 + c*u.
    private static double progress(double t, double a, double b, double c) {
        double u = t;
        for (int i = 0; i < 5; ++i) {
            u -= (((a*u + b)*u + c)*u - t) / ((3*a*u + 2*b)*u + c);
        }
        return u;
    }

    // For each axis the four literal coefficients are in ascending order (degrees).
    private static double cubic(double u, double a, double b, double c, double d) {
        return a + u*(b + u*(c + u*d));
    }

    private static void bend(double[] out, double u, double x0, double x1, double x2, double x3,
                             double y0, double y1, double y2, double y3, double z0, double z1, double z2, double z3) {
        rotation(out, cubic(u,x0,x1,x2,x3), cubic(u,y0,y1,y2,y3), cubic(u,z0,z1,z2,z3));
    }

    private static void pitch(double[] out, double u, double a, double b, double c, double d) {
        rotation(out, cubic(u,a,b,c,d), 0, 0);
    }

    private static void leftRoot(double t, double[] out) {
        if (t <= 0.25) bend(out, progress(t / 0.25, -0.00008, 0.00012, 0.99996),
                    0, 0, 5.46457347, 2.05467102,   -0.05219, 0.24999, 10.5104985, 3.953001,
                    0, 0, -4.60172061, -1.73024626);
        else if (t <= 0.5) bend(out, progress((t - 0.25) / 0.25, -0.00008, 0.00012, 0.99996),
                    7.51924449, 3.63708, -8.61094347, 4.45461898,   14.6612995, -13.40109, -17.2156785, 8.955469,
                    -6.33196687, -6.14295, 7.18385061, -3.70893374);
        else if (t <= 0.6675) bend(out, progress((t - 0.5) / 0.1675, -0.000119402, 0.000179103, 0.999940299),
                    7, 11.96658, 0.2774457, -0.2428238,   -7, -22.43646, -0.5237787, 0.4584358,
                    -9, -0.50091, -0.00234576, 0.00205384);
        else if (t <= 1.0825) bend(out, progress((t - 0.6675) / 0.415, -0.000048194, 0.000072291, 0.999975903),
                    19.0012019, 0.99759, 0.0000186, -0.0000124,   -29.5018029, -1.4964, 0.0000174, -0.0000116,
                    -9.50120192, -0.99759, -0.00001854, 0.00001236);
        else bend(out, progress((t - 1.0825) / 0.9175, -0.0000218, 0.0000327, 0.9999891),
                    19.9987981, -11.94765, -36.1010943, 28.0499462,   -30.9981971, 19.23903, 53.4424713, -41.7354942,
                    -10.4987981, 6.26937, 18.9576543, -14.7282262);
    }

    private static void rightRoot(double t, double[] out) {
        if (t <= 0.25) bend(out, progress(t / 0.25, -0.00008, 0.00012, 0.99996),
                    0, 0, 5.46457347, 2.05467102,   -0.05219, 0.24999, -11.1853137, -3.6698442,
                    0, 0, 4.60172061, 1.73024626);
        else if (t <= 0.5) bend(out, progress((t - 0.25) / 0.25, -0.00008, 0.00012, 0.99996),
                    7.51924449, 3.63708, -8.61094347, 4.45461898,   -14.6573579, 13.37724, 17.2568037, -8.9766858,
                    6.33196687, 6.14295, -7.18385061, 3.70893374);
        else if (t <= 0.6675) bend(out, progress((t - 0.5) / 0.1675, -0.000119402, 0.000179103, 0.999940299),
                    7, 11.96658, 0.2774457, -0.2428238,   7, 22.43646, 0.5237787, -0.4584358,
                    9, 0.50091, 0.00234576, -0.00205384);
        else if (t <= 1.0825) bend(out, progress((t - 0.6675) / 0.415, -0.000048194, 0.000072291, 0.999975903),
                    19.0012019, 0.99759, 0.0000186, -0.0000124,   29.5018029, 1.4964, -0.0000174, 0.0000116,
                    9.50120192, 0.99759, 0.00001854, -0.00001236);
        else if (t <= 1.475) bend(out, progress((t - 1.0825) / 0.3925, -0.000050954, 0.000076431, 0.999974523),
                    19.9987981, -8.84544, 1.3438263, -1.2496342,   30.9981971, -13.71498, 2.1004614, -1.9522276,
                    10.4987981, -4.63986, 0.69808722, -0.65206148);
        else bend(out, progress((t - 1.475) / 0.525, -0.000000002, 0.000000003, 0.999999999),
                    11.2475502, -22.55901, 11.3753694, -0.0639096,   17.4314509, -34.84761, 16.7192973, 0.6446718,
                    5.90496384, -11.84349, 5.97208848, -0.03356232);
    }

    private static void leftTail1(double t, double[] out) {
        if (t <= 0.275) bend(out, progress(t / 0.275, 0.00007273, -0.000109095, 1.000036365),
                    -6.38372621, 1.77237, -22.15872147, -0.32226902,   0.0130351905, -0.52971, 20.7948507285, 1.866996181,
                    -0.162957006, -0.57, -8.740015182, -2.075843212);
        else if (t <= 0.7075) bend(out, progress((t - 0.275) / 0.4325, 0.00004624, -0.00006936, 1.00002312),
                    -27.0923467, -31.92846, 9.821427, -5.262358,   22.1451721, -48.28107, -10.3595073, 5.5537082,
                    -11.5488154, 5.3154, 5.21808303, -2.79669202);
        else if (t <= 1.5075) bend(out, progress((t - 0.7075) / 0.8, 0.000025, -0.0000375, 1.0000125),
                    -54.4617377, 4.68915, 5.9200179, 7.2471314,   -30.941697, 38.00712, -15.95627127, 3.88564418,
                    -3.81202439, 10.66899, -8.409290694, 1.513343796);
        else bend(out, progress((t - 1.5075) / 0.4925, 0.000040612, -0.000060918, 1.000020306),
                    -36.6054384, 41.24019, 5.01060657, -16.02908438,   -5.00520409, 19.87689, -23.7504021585, 8.891751439,
                    -0.038981288, -0.23043, 1.109772846, -1.003318564);
    }

    private static void rightTail1(double t, double[] out) {
        if (t <= 0.275) bend(out, progress(t / 0.275, 0.00007273, -0.000109095, 1.000036365),
                    -6.38372621, 1.77237, -22.15872147, -0.32226902,   0.0130351905, -0.52971, -18.8321450715, -2.805386619,
                    -0.162957006, -0.57, 11.687649618, 0.571883588);
        else if (t <= 0.7075) bend(out, progress((t - 0.275) / 0.4325, 0.00004624, -0.00006936, 1.00002312),
                    -27.0923467, -31.92846, 9.821427, -5.262358,   -22.1542065, 48.3432, 10.2451305, -5.492427,
                    11.5265762, -5.16249, -5.49966543, 2.94760362);
        else if (t <= 1.51) bend(out, progress((t - 0.7075) / 0.8025, -0.000000002, 0.000000003, 0.999999999),
                    -54.4617377, 4.81578, 5.5179933, 7.6917378,   30.941697, -38.15472, 16.15400199, -3.99244466,
                    3.81202439, -10.72446, 8.5439738229, -1.5936825486);
        else bend(out, progress((t - 1.51) / 0.49, -0.000040814, 0.000061221, 0.999979593),
                    -36.4362266, 41.33748, 4.32450117, -15.60948078,   4.94853433, -20.07897, 26.2953025815, -11.151831721,
                    0.0378556643, -0.39297, 1.1991519891, -1.0069946594);
    }

    private static void leftTail2(double t, double[] out) {
        if (t <= 0.235) bend(out, progress(t / 0.235, -0.000085106, 0.000127659, 0.999957447),
                    0, 0, 0.353817237, 0.234171842,   0, 0, 4.14373953, 1.70491698,
                    0, 0, 2.24265909, 0.91941394);
        else if (t <= 1.0825) bend(out, progress((t - 0.235) / 0.8475, -0.000000002, 0.000000003, 0.999999999),
                    0.587989079, 7.2561, -1.263740277, 0.675083518,   5.84865651, -45.30816, -12.82329873, 6.87527582,
                    3.16207303, -24.93585, -6.93382209, 3.71768806);
        else bend(out, progress((t - 1.0825) / 0.9175, -0.0000218, 0.0000327, 0.9999891),
                    7.25543232, -3.672, -14.42229696, 10.83886464,   -45.4075264, 27.18567, 81.8512392, -63.6293828,
                    -24.989911, 14.93865, 45.092433, -35.041172);
    }

    private static void rightTail2(double t, double[] out) {
        if (t <= 0.235) bend(out, progress(t / 0.235, -0.000085106, 0.000127659, 0.999957447),
                    0, 0, 0.353817237, 0.234171842,   0, 0, -4.14373953, -1.70491698,
                    0, 0, -2.24265909, -0.91941394);
        else if (t <= 1.0825) bend(out, progress((t - 0.235) / 0.8475, -0.000000002, 0.000000003, 0.999999999),
                    0.587989079, 7.2561, -1.263740277, 0.675083518,   -5.84865651, 45.30816, 12.82329873, -6.87527582,
                    -3.16207303, 24.93585, 6.93382209, -3.71768806);
        else if (t <= 1.77) bend(out, progress((t - 1.0825) / 0.6875, 0.000029092, -0.000043638, 1.000014546),
                    7.25543232, -4.17096, -3.034117773, 0.663085182,   45.4075264, -26.98629, -20.54923713, 6.17809142,
                    24.989911, -14.84703, -11.30067651, 3.38901434);
        else bend(out, progress((t - 1.77) / 0.23, 0.000086956, -0.000130434, 1.000043478),
                    0.713439729, -1.88004, 1.619760813, -0.453160542,   4.05009069, -11.24796, 10.34564793, -3.14777862,
                    2.23121883, -6.19311, 5.69256351, -1.73067234);
    }

    private static void leftTail3(double t, double[] out) {
        if (t <= 0.2875) bend(out, progress(t / 0.2875, -0.000069566, 0.000104349, 0.999965217),
                    0, 0, 3.05127819, -0.03713546,   0, 0, 1.16280153, -0.01415102,
                    0, 0, 6.59619051, -0.08029034);
        else if (t <= 0.6625) bend(out, progress((t - 0.2875) / 0.375, -0.000000002, 0.000000003, 0.999999999),
                    3.01414273, 16.17252, -0.58858119, 0.31599746,   1.14865051, -49.32027, -0.22801653, 0.12278102,
                    6.51590017, -30.05265, -1.27671051, 0.68585034);
        else if (t <= 1.125) bend(out, progress((t - 0.6625) / 0.4625, -1.000043243, 1.573037838, 0.427005405),
                    18.914079, -4.99608, -18.403308, 11.699702,   -48.276855, -1.39827, -5.150673, 3.274482,
                    -24.12761, 0.22593, 0.832188, -0.529062);
        else if (t <= 1.47) bend(out, progress((t - 1.125) / 0.345, -0.000000002, 0.000000003, 0.999999999),
                    7.214393, -2.5017, 0.50381337, -0.44788558,   -51.551316, 21.15324, -3.2478603, 2.8876302,
                    -23.598554, 9.6825, -1.4868897, 1.3219598);
        else bend(out, progress((t - 1.47) / 0.53, 0.000037738, -0.000056607, 1.000018869),
                    4.76862079, -7.5642, 0.82253763, 1.97304158,   -30.7583061, 61.0368, -29.7986817, -0.4798122,
                    -14.0809839, 27.939, -13.6350483, -0.2229678);
    }

    private static void rightTail3(double t, double[] out) {
        if (t <= 0.2875) bend(out, progress(t / 0.2875, -0.000069566, 0.000104349, 0.999965217),
                    0, 0, 3.05127819, -0.03713546,   0, 0, -1.16280153, 0.01415102,
                    0, 0, -6.59619051, 0.08029034);
        else if (t <= 0.6625) bend(out, progress((t - 0.2875) / 0.375, -0.000000002, 0.000000003, 0.999999999),
                    3.01414273, 16.17252, -0.58858119, 0.31599746,   -1.14865051, 49.32027, 0.22801653, -0.12278102,
                    -6.51590017, 30.05265, 1.27671051, -0.68585034);
        else if (t <= 1.125) bend(out, progress((t - 0.6625) / 0.4625, -1.000043243, 1.573037838, 0.427005405),
                    18.914079, -4.99608, -18.403308, 11.699702,   48.276855, 1.39827, 5.150673, -3.274482,
                    24.12761, -0.22593, -0.832188, 0.529062);
        else if (t <= 1.47) bend(out, progress((t - 1.125) / 0.345, -0.000000002, 0.000000003, 0.999999999),
                    7.214393, -2.5017, 0.50381337, -0.44788558,   51.551316, -21.15324, 3.2478603, -2.8876302,
                    23.598554, -9.6825, 1.4868897, -1.3219598);
        else bend(out, progress((t - 1.47) / 0.53, 0.000037738, -0.000056607, 1.000018869),
                    4.76862079, -7.5642, 0.82253763, 1.97304158,   30.7583061, -61.0368, 29.7986817, 0.4798122,
                    14.0809839, -27.939, 13.6350483, 0.2229678);
    }

    private static void leftTail4(double t, double[] out) {
        if (t <= 0.285) bend(out, progress(t / 0.285, -0.000000002, 0.000000003, 0.999999999),
                    0, 0, 5.63277528, 0.05930648,   0, 0, -20.6044977, -0.2168782,
                    0, 0, -8.05147785, -0.0847581);
        else if (t <= 0.575) bend(out, progress((t - 0.285) / 0.29, 0.000068968, -0.000103452, 1.000034484),
                    5.69208176, 6.63507, -1.35009528, 0.72297352,   -20.8213759, -24.27072, 4.9384767, -2.6445578,
                    -8.13623595, -9.48411, 1.92976785, -1.0333919);
        else if (t <= 1.425) bend(out, progress((t - 0.575) / 0.85, -0.000023528, 0.000035292, 0.999988236),
                    11.70003, -9.18345, -0.000027, 0.000018,   -42.798177, 7.46595, -0.000036, 0.000024,
                    -16.72397, 4.01697, 0.000021, -0.000014);
        else bend(out, progress((t - 1.425) / 0.575, 0.00003478, -0.00005217, 1.00001739),
                    2.516571, -2.33991, -2.869893, 2.693232,   -35.332239, 60.79023, -15.583743, -9.874248,
                    -12.706993, 21.86772, -5.614461, -3.546266);
    }

    private static void rightTail4(double t, double[] out) {
        if (t <= 0.285) bend(out, progress(t / 0.285, -0.000000002, 0.000000003, 0.999999999),
                    0, 0, 5.63277528, 0.05930648,   0, 0, 20.6044977, 0.2168782,
                    0, 0, 8.05147785, 0.0847581);
        else if (t <= 0.575) bend(out, progress((t - 0.285) / 0.29, 0.000068968, -0.000103452, 1.000034484),
                    5.69208176, 6.63507, -1.35009528, 0.72297352,   20.8213759, 24.27072, -4.9384767, 2.6445578,
                    8.13623595, 9.48411, -1.92976785, 1.0333919);
        else if (t <= 1.425) bend(out, progress((t - 0.575) / 0.85, -0.000023528, 0.000035292, 0.999988236),
                    11.70003, -9.18345, -0.000027, 0.000018,   42.798177, -7.46595, 0.000036, -0.000024,
                    16.72397, -4.01697, -0.000021, 0.000014);
        else if (t <= 1.51) bend(out, progress((t - 1.425) / 0.085, -0.000235292, 0.000352938, 0.999882354),
                    2.516571, -0.19083, -0.16329897, 0.02393598,   35.332239, -5.01567, -2.2925313, 0.4635942,
                    12.706993, -1.80426, -0.824505, 0.16676);
        else bend(out, progress((t - 1.51) / 0.49, -0.000040814, 0.000061221, 0.999979593),
                    2.18637801, -3.13104, -0.29705403, 1.24171602,   28.4876319, -61.64967, 37.8364443, -4.6744062,
                    10.244988, -22.17501, 13.615056, -1.685034);
    }

    private static void tail5(double t, double[] out) {
        if (t <= 1.47) pitch(out, progress(t / 1.47, -0.000000002, 0.000000003, 0.999999999),
                    -2, 0, 10.31033835, -6.6520189);
        else pitch(out, progress((t - 1.47) / 0.53, 0.000037738, -0.000056607, 1.000018869),
                    1.65831945, 0.77484, -12.52463835, 8.0914789);
    }

    private static void tail6(double t, double[] out) {
        if (t <= 1.4725) pitch(out, progress(t / 1.4725, -0.00001358, 0.00002037, 0.99999321),
                    -2, 0, 8.72782272, -5.21467848);
        else pitch(out, progress((t - 1.4725) / 0.5275, -0.000037916, 0.000056874, 0.999981042),
                    1.51314424, 0.84891, -12.23725272, 7.87519848);
    }

    private static void tail7(double t, double[] out) {
        if (t <= 1.4725) pitch(out, progress(t / 1.4725, -0.00001358, 0.00002037, 0.99999321),
                    -1.5, 0, 9.6029784, -5.7803656);
        else pitch(out, progress((t - 1.4725) / 0.5275, -0.000037916, 0.000056874, 0.999981042),
                    2.3226128, 0.90624, -13.2803184, 8.5514656);
    }

    private static void tail8(double t, double[] out) {
        if (t <= 1.4725) pitch(out, progress(t / 1.4725, -0.00001358, 0.00002037, 0.99999321),
                    -0.5, 0, 7.41704922, -4.36741948);
        else pitch(out, progress((t - 1.4725) / 0.5275, -0.000037916, 0.000056874, 0.999981042),
                    2.54962974, 0.76302, -10.67492922, 6.86227948);
    }
}
