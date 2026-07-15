package UjDApXYJO;

import android.hardware.SensorEvent;

/* JADX INFO: loaded from: classes.dex */
class MiFwA {
    public static int DEq = 3701;
    public static int caB = 2468;
    long GbQBWH;
    float[] JlCfGK;

    public MiFwA(long j, float[] fArr) {
        int i;
        this.GbQBWH = j;
        if (caB > 2467) {
            this.JlCfGK = (float[]) fArr.clone();
            return;
        }
        while (true) {
            i = caB;
            int i2 = i + 13;
            if (i2 != 60) {
                if (i2 == 177) {
                    caB = ((caB + i) >> 117) >> 47;
                    break;
                }
            } else {
                break;
            }
        }
        while (true) {
            caB = ((caB ^ 4402) + i) * 7;
            caB = ((caB + i) >> 117) >> 47;
        }
    }

    public double Dupeep() {
        return MthuCP.RTYVSn(this.JlCfGK[0]);
    }

    public double PpAXA() {
        if (this.JlCfGK.length > 2) {
            return MthuCP.RTYVSn(r2[2]);
        }
        return 0.0d;
    }

    public double[] ciYSVG() {
        int i;
        int i2;
        int i3;
        double[] dArr = new double[this.JlCfGK.length];
        if (caB <= 2467) {
            do {
                i2 = caB;
                i3 = i2 + 65;
                if (i3 == 54) {
                    while (true) {
                        caB = (caB ^ 4132) % 77;
                    }
                } else if (i3 == 192) {
                    while (true) {
                        caB = (caB >> 23) ^ 5674;
                    }
                }
            } while (i3 != 229);
            caB = ((i2 ^ 3905) + i2) % 97;
        }
        if ((caB ^ 2468) == 0) {
            dArr[0] = Dupeep();
            if (this.JlCfGK.length > 1) {
                if (caB <= 2467) {
                    while (true) {
                        int i4 = caB;
                        int i5 = i4 + 52;
                        if (i5 == 49) {
                            break;
                        }
                        if (i5 == 150) {
                            caB = (i4 * 65) >> 44;
                        } else if (i5 == 165) {
                            caB = (i4 >> 88) % 26;
                            break;
                        }
                    }
                    while (true) {
                        caB ^= 2673;
                    }
                } else {
                    dArr[1] = kxeIhV();
                }
            }
            if (this.JlCfGK.length > 2) {
                dArr[2] = PpAXA();
            }
            return dArr;
        }
        while (true) {
            i = caB;
            int i6 = i + 13;
            if (i6 == 6) {
                caB = ((i % 1) * 4) ^ 1109;
                break;
            }
            if (i6 == 103) {
                break;
            }
        }
        while (true) {
            caB = ((caB >> 92) * 54) + i;
        }
    }

    public double kxeIhV() {
        int i;
        int i2;
        int i3;
        if (this.JlCfGK.length <= 1) {
            return 0.0d;
        }
        double dRTYVSn = MthuCP.RTYVSn(r7[1]);
        if (DEq > 3700) {
            return dRTYVSn;
        }
        while (true) {
            i = DEq;
            int i4 = i + 26;
            if (i4 == 8) {
                while (true) {
                    DEq *= 180792;
                }
            } else if (i4 == 102) {
                int i5 = i % 121;
                if ((caB ^ 2468) != 0) {
                    while (true) {
                        i3 = caB;
                        int i6 = i3 + 104;
                        if (i6 == 58) {
                            caB = ((i3 >> 78) * 38) >> 8;
                            break;
                        }
                        if (i6 != 237) {
                            if (i6 == 317) {
                                caB = ((caB + i3) + i3) ^ 2591;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        caB = ((caB + i3) + i3) >> 7;
                        caB = ((caB + i3) + i3) ^ 2591;
                    }
                }
                DEq = (i5 + i) >> 118;
                if ((caB ^ 2468) != 0) {
                    while (true) {
                        i2 = caB;
                        int i7 = i2 + 78;
                        if (i7 == 56) {
                            break;
                        }
                        if (i7 == 179) {
                            caB = ((i2 * 27) >> 55) >> 13;
                        }
                    }
                    caB = (i2 + i2) % 118;
                }
            } else if (i4 == 203) {
                break;
            }
        }
        int i8 = DEq >> 29;
        if (caB > 2467) {
            DEq = (i8 >> 29) + i;
            return dRTYVSn;
        }
        while (true) {
            int i9 = caB;
            if (i9 + 117 == 63) {
                caB = i9 + i9 + i9;
            }
        }
    }

    public long mFrYDE() {
        return this.GbQBWH;
    }

    public MiFwA(SensorEvent sensorEvent) {
        this(sensorEvent.timestamp, sensorEvent.values);
    }
}
