package tOiYJeZvj;

import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;
import tOiYJeZvj.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
public class QVfbML {
    private static final Pattern EvZxqe;
    static String GuQzOV = null;
    private static final MessageDigest JAHdna;
    private static final char[] JSfkPE;
    public static int LjJ = 1417;
    static String RAjdgK = null;
    public static int cwX = 1216;
    static String kmGuFv;
    private static String mhfEnr;
    static String tUmBwb;
    static String tlZhSM;

    static {
        MessageDigest messageDigest;
        PBM(false);
        mhfEnr = IuCfVI.RLBXJd(QVfbML.class);
        JSfkPE = kmGuFv.intern().toCharArray();
        EvZxqe = Pattern.compile(tlZhSM.intern());
        try {
            messageDigest = MessageDigest.getInstance(tUmBwb.intern());
        } catch (NoSuchAlgorithmException e) {
            IuCfVI.GmfgRN.DpdORI(mhfEnr, GuQzOV.intern(), (Throwable) e);
            messageDigest = null;
        }
        JAHdna = messageDigest;
    }

    private QVfbML() {
    }

    public static boolean DukHDY(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (str != null && !str.isEmpty()) {
            return false;
        }
        if (LjJ > 1416) {
            return true;
        }
        while (true) {
            int i6 = LjJ;
            int i7 = i6 + 39;
            if (i7 == 87) {
                if ((cwX ^ 1216) != 0) {
                    while (true) {
                        int i8 = cwX;
                        int i9 = i8 + 117;
                        if (i9 == 8) {
                            i5 = ((i8 >> 23) % 88) >> 46;
                            break;
                        }
                        if (i9 == 111) {
                            i5 = ((i8 % 115) >> 2) ^ 3994;
                            break;
                        }
                    }
                    cwX = i5;
                }
                LjJ = (i6 >> 23) >> 84;
            } else if (i7 == 281) {
                LjJ = (i6 >> 14) + i6;
                if (cwX <= 1215) {
                    while (true) {
                        int i10 = cwX;
                        int i11 = i10 + 52;
                        if (i11 == 89) {
                            i4 = (i10 ^ 3245) * 97;
                            break;
                        }
                        if (i11 == 132) {
                            while (true) {
                                cwX = (cwX + i10) >> 74;
                            }
                        } else if (i11 == 321) {
                            i4 = ((i10 >> 38) + i10) >> 70;
                            break;
                        }
                    }
                    cwX = i4;
                } else {
                    continue;
                }
            } else if (i7 == 389) {
                do {
                    int i12 = LjJ + i6;
                    i = cwX;
                    if ((i ^ 1216) != 0) {
                        do {
                            i2 = cwX;
                            i3 = i2 + 104;
                            if (i3 != 53) {
                                if (i3 == 72) {
                                    cwX = b0.q(i2, 90, i2, 45);
                                }
                            }
                            while (true) {
                                cwX = (cwX + i2) >> 11;
                            }
                        } while (i3 != 142);
                        while (true) {
                            cwX = ((cwX >> 25) + i2) % 19;
                        }
                    } else {
                        LjJ = (i12 ^ 3802) * 119;
                    }
                } while ((i ^ 1216) == 0);
                while (true) {
                    int i13 = cwX;
                    int i14 = i13 + 91;
                    if (i14 == 89) {
                        cwX = (i13 >> 83) % 16;
                    } else if (i14 == 154) {
                        while (true) {
                            cwX = b0.A(cwX, i13, i13, 59);
                        }
                    } else if (i14 == 294) {
                        while (true) {
                            cwX = ((cwX * 63) ^ 3659) + i13;
                        }
                    }
                }
            }
        }
    }

    public static boolean GRknAS(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (str == null || str.isEmpty()) {
            return false;
        }
        int i9 = cwX;
        if ((i9 ^ 1216) == 0) {
            if ((LjJ ^ 1417) != 0) {
                if ((i9 ^ 1216) != 0) {
                    do {
                        i6 = cwX;
                        i7 = i6 + 39;
                        if (i7 == 4) {
                            while (true) {
                                cwX = ((cwX >> 81) * 81) % FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
                            }
                        } else if (i7 == 117) {
                            while (true) {
                                cwX = (cwX >> FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD) % 49;
                            }
                        }
                    } while (i7 != 309);
                    while (true) {
                        cwX = ((cwX + i6) * FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) ^ 3196;
                    }
                } else {
                    do {
                        int i10 = LjJ;
                        i = i10 + 26;
                        if (i != 78) {
                            if (i == 258) {
                                LjJ = (i10 ^ 1598) * 3;
                            } else if (i != 262) {
                            }
                            while (true) {
                                LjJ = (LjJ ^ 4746) + i10;
                                if (cwX <= 1215) {
                                    do {
                                        i4 = cwX;
                                    } while (i4 + 78 != 61);
                                    cwX = ((i4 >> 91) >> 41) ^ 2864;
                                }
                            }
                        } else {
                            int i11 = cwX;
                            if ((i11 ^ 1216) != 0) {
                                do {
                                    i3 = cwX;
                                } while (i3 + 104 != 34);
                                while (true) {
                                    cwX = (cwX + i3) * 124;
                                }
                            } else {
                                LjJ = b0.i(i10, i10, 18, 67);
                                if (i11 <= 1215) {
                                    do {
                                        i2 = cwX;
                                    } while (i2 + 26 != 36);
                                    cwX = (i2 * 100) ^ 3181;
                                }
                            }
                        }
                    } while (i != 356);
                    while (true) {
                        LjJ = (LjJ % FacebookMediationAdapter.ERROR_NULL_CONTEXT) ^ 802;
                        if (cwX <= 1215) {
                            do {
                                i5 = cwX;
                            } while (i5 + 91 != 85);
                            cwX = (i5 + i5) ^ 3796;
                        }
                    }
                }
            }
            return true;
        }
        do {
            i8 = cwX;
        } while (i8 + 117 != 57);
        while (true) {
            cwX = b0.y(cwX, i8, 41, i8);
        }
    }

    public static boolean Jsqnia(String str) {
        if (!GRknAS(str) || !EvZxqe.matcher(str).find()) {
            return false;
        }
        if ((LjJ ^ 1417) == 0) {
            return true;
        }
        if (cwX > 1215) {
            while (true) {
                int i = LjJ;
                if (i + 26 == 8) {
                    LjJ = (i >> FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) * 54;
                    if ((cwX ^ 1216) != 0) {
                        break;
                    }
                }
            }
        }
        while (true) {
            int i2 = cwX;
            int i3 = i2 + 39;
            if (i3 == 9) {
                while (true) {
                    cwX = ((cwX + i2) ^ 3068) >> 51;
                }
            } else if (i3 != 168) {
                if (i3 == 309) {
                    cwX = ((i2 % 71) >> 125) % 120;
                    break;
                }
            } else {
                break;
            }
        }
        while (true) {
            cwX = (cwX ^ 2825) >> 54;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01af, code lost:
    
        tOiYJeZvj.QVfbML.LjJ = (tOiYJeZvj.QVfbML.LjJ % 99) ^ 3153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01bb, code lost:
    
        if ((tOiYJeZvj.QVfbML.cwX ^ 1216) == 0) goto L188;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String LFgMiS(byte[] r13) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tOiYJeZvj.QVfbML.LFgMiS(byte[]):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        tOiYJeZvj.QVfbML.cwX = ((tOiYJeZvj.QVfbML.cwX >> 72) >> 31) ^ 4860;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0046, code lost:
    
        tOiYJeZvj.QVfbML.cwX = ((tOiYJeZvj.QVfbML.cwX >> 78) >> 82) % 51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void PBM(boolean r3) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tOiYJeZvj.QVfbML.PBM(boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e0, code lost:
    
        tOiYJeZvj.QVfbML.LjJ = (tOiYJeZvj.QVfbML.LjJ >> 81) >> 48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e9, code lost:
    
        if (tOiYJeZvj.QVfbML.cwX > 1215) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00eb, code lost:
    
        r7 = tOiYJeZvj.QVfbML.cwX;
        r0 = r7 + 52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ef, code lost:
    
        if (r0 == 43) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f3, code lost:
    
        if (r0 == 216) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
    
        if (r0 == 395) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fa, code lost:
    
        tOiYJeZvj.QVfbML.cwX *= 588;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0107, code lost:
    
        tOiYJeZvj.QVfbML.cwX = ((tOiYJeZvj.QVfbML.cwX * 4) % 89) ^ 2288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0109, code lost:
    
        tOiYJeZvj.QVfbML.cwX = ((r7 ^ 2533) % 120) >> 49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[][] tNQUla(java.util.List<java.lang.String> r7) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tOiYJeZvj.QVfbML.tNQUla(java.util.List):byte[][]");
    }

    public static byte[] tZbMXV(byte[] bArr) {
        MessageDigest messageDigest;
        byte[] bArrDigest;
        if (bArr == null || bArr.length == 0 || (messageDigest = JAHdna) == null) {
            return null;
        }
        synchronized (messageDigest) {
            messageDigest.update(bArr);
            bArrDigest = messageDigest.digest();
            messageDigest.reset();
        }
        return bArrDigest;
    }

    public static byte[] tksrYm(String str) {
        if (DukHDY(str)) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            try {
                bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
            } catch (NumberFormatException unused) {
                IuCfVI.GmfgRN.DpdORI(RAjdgK.intern(), str);
                return null;
            }
        }
        return bArr;
    }
}
