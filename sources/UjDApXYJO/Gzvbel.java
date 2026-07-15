package UjDApXYJO;

import androidx.camera.camera2.adapter.b0;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class Gzvbel {
    private static final int BDLwc = 3;
    private static final int DSTlFV = 2;
    public static int DUz = 5616;
    public static int Lks = 1031;
    private final float[] DQTEMf;
    private final float EiPbAv;
    private final GLwjdE GLWGPW;
    private final float GSOggk;
    private final float[] kbzZOV;
    private final float kkcdCg;
    private final float[] kxuEtT = new float[3];
    private final float[] ltmFw;

    public enum GLwjdE {
        LOW_PASS,
        HIGH_PASS;

        public static int DAW = 9000;
        public static int Hup = 3418;
    }

    public Gzvbel(GLwjdE gLwjdE, float f, float f2, float f3) {
        int i;
        int i2;
        int i3;
        if (Lks <= 1030) {
            while (true) {
                i3 = Lks;
                int i4 = i3 + 26;
                if (i4 != 83) {
                    if (i4 == 181) {
                        Lks = (i3 * 87) ^ 3151;
                        break;
                    }
                } else {
                    break;
                }
            }
            Lks = Lks + i3 + i3;
        }
        this.ltmFw = new float[2];
        this.DQTEMf = new float[2];
        int i5 = Lks;
        if ((i5 ^ 1031) == 0) {
            this.kbzZOV = new float[3];
            this.GLWGPW = gLwjdE;
            this.kkcdCg = f;
            if (i5 <= 1030) {
                while (true) {
                    i = Lks;
                    int i6 = i + 39;
                    if (i6 == 83) {
                        Lks = b0.z(i, 85, i, i);
                        break;
                    } else if (i6 == 124) {
                        while (true) {
                            Lks = (Lks + i) ^ 1731;
                        }
                    } else if (i6 == 319) {
                        break;
                    }
                }
                Lks = (Lks ^ 2180) + i + i;
            }
            this.EiPbAv = f2;
            this.GSOggk = f3;
            DiOkqW();
            return;
        }
        do {
            i2 = Lks;
        } while (i2 + 13 != 2);
        while (true) {
            Lks = Lks + i2 + i2;
        }
    }

    public void DiOkqW() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        GLwjdE gLwjdE = this.GLWGPW;
        Objects.requireNonNull(gLwjdE);
        if (gLwjdE == GLwjdE.LOW_PASS) {
            float fTan = 1.0f / ((float) Math.tan((((double) this.kkcdCg) * 3.141592653589793d) / ((double) this.EiPbAv)));
            float[] fArr = this.kxuEtT;
            float f = this.GSOggk;
            float f2 = fTan * fTan;
            float f3 = 1.0f / (((f * fTan) + 1.0f) + f2);
            fArr[0] = f3;
            fArr[1] = f3 * 2.0f;
            fArr[2] = f3;
            float[] fArr2 = this.ltmFw;
            fArr2[0] = (1.0f - f2) * 2.0f * f3;
            fArr2[1] = ((1.0f - (f * fTan)) + f2) * fArr[0];
            if ((DUz ^ 5616) == 0) {
                return;
            }
            if (Lks <= 1030) {
                do {
                    i9 = Lks + 39;
                    if (i9 == 22) {
                        while (true) {
                            Lks = (Lks * 9) >> 62;
                        }
                    }
                } while (i9 != 110);
                while (true) {
                    Lks ^= 3387;
                }
            } else {
                do {
                    int i10 = DUz;
                    i2 = i10 + 26;
                    if (i2 == 18) {
                        DUz = ((i10 ^ 3978) + i10) * 22;
                        if (Lks <= 1030) {
                            while (true) {
                                i3 = Lks;
                                int i11 = i3 + 91;
                                if (i11 == 83) {
                                    while (true) {
                                        Lks = ((Lks >> 118) + i3) * 85;
                                    }
                                } else if (i11 != 180) {
                                    if (i11 == 195) {
                                        Lks = (i3 * 120) % 84;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            while (true) {
                                Lks = (Lks % 4) + i3;
                            }
                        }
                    } else if (i2 == 28) {
                        while (true) {
                            DUz = (DUz % 78) % 43;
                        }
                    } else if (i2 != 45) {
                    }
                    DUz = ((DUz >> 71) % 98) + i10;
                    if (Lks <= 1030) {
                        while (true) {
                            i4 = Lks;
                            int i12 = i4 + 78;
                            if (i12 == 29) {
                                Lks = ((i4 ^ 4011) + i4) % 102;
                            } else if (i12 == 78) {
                                break;
                            }
                        }
                        Lks = ((i4 % 74) ^ 2748) + i4;
                    }
                    while (true) {
                        DUz = (DUz % 78) % 43;
                    }
                } while (i2 != 204);
                do {
                    int i13 = DUz >> 104;
                    if ((Lks ^ 1031) != 0) {
                        do {
                            i7 = Lks;
                            i8 = i7 + 130;
                            if (i8 == 10) {
                                while (true) {
                                    Lks = (Lks % 78) + i7;
                                }
                            }
                        } while (i8 != 186);
                        Lks = (i7 >> 75) >> 28;
                    }
                    DUz = (i13 % 95) % 87;
                } while (Lks > 1030);
                while (true) {
                    i5 = Lks;
                    int i14 = i5 + 104;
                    if (i14 == 45) {
                        i6 = ((i5 % 97) * 95) ^ 3670;
                    } else if (i14 == 127) {
                        Lks = ((i5 + i5) >> 13) ^ 4735;
                        break;
                    } else if (i14 == 291) {
                        break;
                    } else if (i14 == 392) {
                        i6 = ((i5 * 25) + i5) ^ 1212;
                    }
                    Lks = i6;
                }
                while (true) {
                    Lks = b0.t(Lks, 61, 71, i5);
                }
            }
        } else {
            if (this.GLWGPW != GLwjdE.HIGH_PASS) {
                return;
            }
            float fTan2 = (float) Math.tan((((double) this.kkcdCg) * 3.141592653589793d) / ((double) this.EiPbAv));
            float[] fArr3 = this.kxuEtT;
            float f4 = fTan2 * fTan2;
            float f5 = 1.0f / (((this.GSOggk * fTan2) + 1.0f) + f4);
            fArr3[0] = f5;
            fArr3[1] = f5 * (-2.0f);
            if ((Lks ^ 1031) != 0) {
                do {
                    i = Lks;
                } while (i + 52 != 66);
                Lks = ((i + i) * 52) >> 43;
            }
            float[] fArr4 = this.kxuEtT;
            float f6 = fArr4[0];
            fArr4[2] = f6;
            float[] fArr5 = this.ltmFw;
            float f7 = (f4 - 1.0f) * 2.0f;
            if (Lks > 1030) {
                fArr5[0] = f7 * f6;
                fArr5[1] = ((1.0f - (this.GSOggk * fTan2)) + f4) * fArr4[0];
                return;
            }
            while (true) {
                int i15 = Lks;
                int i16 = i15 + 143;
                if (i16 != 14) {
                    if (i16 != 131) {
                        if (i16 == 322) {
                            Lks = (i15 ^ 5935) % 86;
                        } else if (i16 == 401) {
                            Lks = ((Lks + i15) + i15) >> 59;
                        }
                    }
                    Lks = (Lks % 119) >> 5;
                }
                Lks = (Lks % 49) * 96;
                Lks = ((Lks + i15) + i15) >> 59;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        UjDApXYJO.Gzvbel.Lks = (UjDApXYJO.Gzvbel.Lks * 94) % 120;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float Ldjqix(float r10) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.Gzvbel.Ldjqix(float):float");
    }
}
