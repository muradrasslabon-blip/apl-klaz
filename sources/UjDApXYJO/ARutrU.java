package UjDApXYJO;

import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.IBehavioSecChunkConnector;
import com.behaviosec.android.IBehavioSecConnector;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ARutrU {
    private static boolean DJJaJe = false;
    static boolean DXDtZv = false;
    static boolean DhHBnS = false;
    private static final long DqepKN = 250;
    private static final long EPuSCX = 4000;
    static boolean EQZhDG = false;
    static final long EacjHz = 2199023255552L;
    public static int Fzu = 1573;
    static boolean HUARb = false;
    public static int Lve = 9793;
    static boolean RCaITw = false;
    private static long RKNgYO = 0;
    private static String RUHHFO = null;
    static boolean YJZjuV = false;
    static boolean Ygzpmw = false;
    static final long YlsjiF = 1099511627776L;
    private static String YnzwDp = null;
    private static IBehavioSecChunkConnector kItsmX = null;
    static boolean kmPeKF = false;
    private static String mwnMPL = null;
    private static IBehavioSecConnector nRkIda = null;
    static final long nVYntY = 68719476736L;
    static TTUUcN nmBZnX = null;
    static final int tIVPIA = 5;

    static {
        int i;
        if ((1573 ^ 1573) == 0) {
            RCaITw = true;
            HUARb = true;
            YJZjuV = false;
            Ygzpmw = false;
            EQZhDG = false;
            DhHBnS = false;
            DJJaJe = false;
            YnzwDp = "".intern();
            mwnMPL = "".intern();
            RUHHFO = "".intern();
            RKNgYO = DqepKN;
            return;
        }
        while (true) {
            i = Fzu;
            int i2 = i + 26;
            if (i2 != 93) {
                if (i2 != 99) {
                    if (i2 == 167) {
                        Fzu = (i >> 5) % 67;
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        Fzu = (Fzu % 32) + i;
        while (true) {
            Fzu = ((Fzu + i) % 43) >> 123;
        }
    }

    private ARutrU() {
    }

    public static long DQmtpW() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN != null ? tTUUcN.YPipst() : EPuSCX;
    }

    public static TTUUcN EJRrJv() {
        return nmBZnX;
    }

    public static void GNQDem(long j) {
        RKNgYO = j;
    }

    public static Set<String> GUnfMB() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN != null ? tTUUcN.GUnfMB() : Collections.EMPTY_SET;
    }

    public static boolean GZPdPN() {
        TTUUcN tTUUcN = nmBZnX;
        if (tTUUcN != null) {
            return tTUUcN.JEUBsV();
        }
        return false;
    }

    public static void JHBWIT(String str) {
        RUHHFO = str;
    }

    public static Set<String> JQTIhJ() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN != null ? tTUUcN.JQTIhJ() : Collections.EMPTY_SET;
    }

    public static String LZZxtf() {
        return YnzwDp;
    }

    public static long LqlNFu() {
        return RKNgYO;
    }

    public static long RRQCQa() {
        TTUUcN tTUUcN = nmBZnX;
        if (tTUUcN != null) {
            return tTUUcN.RRQCQa();
        }
        return -1L;
    }

    public static String RRfsPg() {
        return RUHHFO;
    }

    public static void YwkdFl(IBehavioSecChunkConnector iBehavioSecChunkConnector) {
        kItsmX = iBehavioSecChunkConnector;
    }

    public static boolean cEIABW() {
        int i;
        int iU;
        int iU2;
        int i2;
        int i3;
        TTUUcN tTUUcN = nmBZnX;
        if (tTUUcN == null) {
            return true;
        }
        long jRRQCQa = tTUUcN.RRQCQa();
        int i4 = Lve;
        if ((i4 ^ 9793) != 0) {
            while (true) {
                int i5 = Lve;
                int i6 = i5 + 52;
                if (i6 == 88) {
                    break;
                }
                if (i6 == 179) {
                    Lve = ((i5 + i5) >> 117) + i5;
                    if ((Fzu ^ 1573) != 0) {
                        while (true) {
                            int i7 = Fzu;
                            int i8 = i7 + 117;
                            if (i8 != 96) {
                                if (i8 == 102) {
                                    i3 = ((i7 >> 68) * 64) ^ 1977;
                                } else if (i8 == 259) {
                                    Fzu = b0.A(Fzu, i7, i7, 74);
                                } else if (i8 == 351) {
                                    i3 = (i7 ^ 4351) * 53;
                                }
                                Fzu = i3;
                            }
                            Fzu = (Fzu >> 18) + i7;
                            Fzu = b0.A(Fzu, i7, i7, 74);
                        }
                    }
                } else if (i6 == 353) {
                    Lve = (i5 + i5) >> 39;
                    break;
                }
            }
            while (true) {
                Lve = ((Lve % 30) * 27) ^ 1414;
            }
        } else {
            if ((jRRQCQa & YlsjiF) <= 0) {
                return false;
            }
            if ((i4 ^ 9793) == 0) {
                return true;
            }
            if (Fzu <= 1572) {
                do {
                    i2 = Fzu;
                } while (i2 + 65 != 36);
                Fzu = b0.n(i2, 82, 67, 37);
            }
            while (true) {
                int i9 = Lve;
                int i10 = i9 + 39;
                if (i10 == 6) {
                    break;
                }
                if (i10 == 15) {
                    Lve = ((i9 ^ 2722) + i9) >> 39;
                    if (Fzu <= 1572) {
                        while (true) {
                            int i11 = Fzu;
                            int i12 = i11 + 78;
                            if (i12 == 6) {
                                iU2 = (i11 + i11) * 17;
                                break;
                            }
                            if (i12 == 115) {
                                while (true) {
                                    Fzu = (Fzu * 291) + i11;
                                }
                            } else if (i12 == 276) {
                                iU2 = b0.u(i11, 13, i11, 85);
                                break;
                            }
                        }
                        Fzu = iU2;
                    }
                }
            }
            while (true) {
                int i13 = Lve;
                if (Fzu <= 1572) {
                    while (true) {
                        i = Fzu;
                        int i14 = i + 195;
                        if (i14 != 5) {
                            if (i14 == 39) {
                                iU = b0.u(i, 66, i, 63);
                                break;
                            }
                            if (i14 == 114) {
                                break;
                            }
                            if (i14 == 215) {
                                iU = (i + i) >> 51;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    Fzu = iU;
                    Fzu = (Fzu + i) % 83;
                }
                Lve = (i13 >> 15) % 50;
            }
            while (true) {
                Fzu = b0.q(Fzu, 4, i, 113);
            }
        }
    }

    public static IBehavioSecChunkConnector cVNcMC() {
        return kItsmX;
    }

    public static void cbBbjm(TTUUcN tTUUcN) {
        nmBZnX = tTUUcN;
    }

    public static boolean eBBUr() {
        return DJJaJe;
    }

    public static IBehavioSecConnector kKQFTA() {
        return nRkIda;
    }

    public static void kYOrTM(IBehavioSecConnector iBehavioSecConnector) {
        nRkIda = iBehavioSecConnector;
    }

    public static boolean klMDVr() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN == null || (tTUUcN.RRQCQa() & nVYntY) > 0;
    }

    public static void mFejkE(boolean z) {
        DJJaJe = z;
    }

    public static void mGCbl(String str) {
        YnzwDp = str;
    }

    public static Set<String> maAfmr() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN != null ? tTUUcN.maAfmr() : Collections.EMPTY_SET;
    }

    public static void mqNOB(String str) {
        mwnMPL = str;
    }

    public static String mvmAcF() {
        return mwnMPL;
    }

    public static Set<String> nsiKnV() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN != null ? tTUUcN.nsiKnV() : Collections.EMPTY_SET;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean qnPrL() {
        /*
            UjDApXYJO.TTUUcN r0 = UjDApXYJO.ARutrU.nmBZnX
            r1 = 1
            if (r0 == 0) goto La3
            long r2 = r0.RRQCQa()
            r4 = 2199023255552(0x20000000000, double:1.086461844974E-311)
            long r2 = r2 & r4
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto La1
            int r0 = UjDApXYJO.ARutrU.Lve
            r0 = r0 ^ 9793(0x2641, float:1.3723E-41)
            if (r0 == 0) goto La0
            int r0 = UjDApXYJO.ARutrU.Fzu
            r1 = 1572(0x624, float:2.203E-42)
            if (r0 > r1) goto L48
        L21:
            int r0 = UjDApXYJO.ARutrU.Fzu
            int r1 = r0 + 65
            r2 = 33
            if (r1 == r2) goto L40
            r2 = 121(0x79, float:1.7E-43)
            if (r1 == r2) goto L3d
            r2 = 148(0x94, float:2.07E-43)
            if (r1 == r2) goto L32
            goto L21
        L32:
            r1 = 24
            r2 = 119(0x77, float:1.67E-43)
            int r1 = androidx.camera.camera2.adapter.b0.q(r0, r1, r0, r2)
        L3a:
            UjDApXYJO.ARutrU.Fzu = r1
            goto L40
        L3d:
            int r1 = r0 * 82
            goto L3a
        L40:
            int r1 = UjDApXYJO.ARutrU.Fzu
            int r1 = r1 % 53
            r1 = r1 ^ 1171(0x493, float:1.641E-42)
            int r1 = r1 + r0
            goto L3a
        L48:
            int r0 = UjDApXYJO.ARutrU.Lve
            int r1 = r0 + 39
            r2 = 55
            if (r1 == r2) goto L5f
            r2 = 108(0x6c, float:1.51E-43)
            if (r1 == r2) goto L59
            r0 = 245(0xf5, float:3.43E-43)
            if (r1 == r0) goto L6c
            goto L48
        L59:
            int r1 = r0 >> 98
            int r1 = r1 * 3034
            UjDApXYJO.ARutrU.Lve = r1
        L5f:
            int r1 = UjDApXYJO.ARutrU.Lve
            int r1 = r1 + r0
            int r1 = r1 + r0
            UjDApXYJO.ARutrU.Lve = r1
            int r0 = UjDApXYJO.ARutrU.Fzu
            r0 = r0 ^ 1573(0x625, float:2.204E-42)
            if (r0 == 0) goto L6c
            goto L7a
        L6c:
            int r0 = UjDApXYJO.ARutrU.Lve
            int r0 = r0 >> 3
            r0 = r0 ^ 2003(0x7d3, float:2.807E-42)
            UjDApXYJO.ARutrU.Lve = r0
            int r0 = UjDApXYJO.ARutrU.Fzu
            r0 = r0 ^ 1573(0x625, float:2.204E-42)
            if (r0 == 0) goto L6c
        L7a:
            int r0 = UjDApXYJO.ARutrU.Fzu
            int r1 = r0 + 104
            r2 = 45
            if (r1 == r2) goto L8f
            r2 = 118(0x76, float:1.65E-43)
            if (r1 == r2) goto L97
            r2 = 234(0xea, float:3.28E-43)
            if (r1 == r2) goto L8b
            goto L7a
        L8b:
            r0 = r0 ^ 371(0x173, float:5.2E-43)
            UjDApXYJO.ARutrU.Fzu = r0
        L8f:
            int r0 = UjDApXYJO.ARutrU.Fzu
            int r0 = r0 * 28
            r0 = r0 ^ 1582(0x62e, float:2.217E-42)
            UjDApXYJO.ARutrU.Fzu = r0
        L97:
            int r0 = UjDApXYJO.ARutrU.Fzu
            r0 = r0 ^ 3066(0xbfa, float:4.296E-42)
            int r0 = r0 * 8
            UjDApXYJO.ARutrU.Fzu = r0
            goto L7a
        La0:
            return r1
        La1:
            r0 = 0
            return r0
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.ARutrU.qnPrL():boolean");
    }

    public static boolean tZhLiG() {
        TTUUcN tTUUcN = nmBZnX;
        if (tTUUcN == null) {
            return false;
        }
        tTUUcN.nmeTpq();
        return false;
    }

    public static Set<String> tivNft() {
        TTUUcN tTUUcN = nmBZnX;
        return tTUUcN != null ? tTUUcN.tivNft() : Collections.EMPTY_SET;
    }
}
