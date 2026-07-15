package com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule;

import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* JADX INFO: loaded from: classes5.dex */
public class ZMHFYa {
    static char[] DJeuc = null;
    public static int KGt = 4097;
    public static int zlA;

    static {
        int i;
        int i2;
        if ((4097 ^ 4097) == 0) {
            zlA = 8138;
            hkfQwq();
            return;
        }
        do {
            i = KGt;
            i2 = i + 13;
            if (i2 == 7) {
                KGt = ((i ^ 5019) * 75) % 82;
            } else if (i2 != 59) {
            }
            while (true) {
                KGt = b0.k(KGt, 37, i, i);
            }
        } while (i2 != 203);
        while (true) {
            KGt = ((KGt ^ 2456) * 68) + i;
        }
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String HGtsz(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char[] cArr = DJeuc;
        char[] cArr2 = new char[str.length()];
        if (KGt <= 4096) {
            do {
                i6 = KGt;
                i7 = i6 + 26;
                if (i7 != 49) {
                    if (i7 == 153) {
                        KGt = ((i6 * 90) >> 16) * 29;
                    } else if (i7 != 321) {
                    }
                    while (true) {
                        KGt = (KGt * 98) + i6;
                    }
                } else {
                    while (true) {
                        KGt = (KGt % 11) >> 53;
                    }
                }
            } while (i7 != 502);
            KGt = (i6 >> 9) % 9;
        }
        char[] charArray = str.toCharArray();
        int i8 = 0;
        do {
            if ((zlA ^ 8138) != 0) {
                if ((KGt ^ 4097) != 0) {
                    while (true) {
                        i5 = KGt;
                        int i9 = i5 + 91;
                        if (i9 != 1) {
                            if (i9 == 157) {
                                KGt = ((i5 >> 95) % 71) >> 81;
                                break;
                            }
                            if (i9 == 330) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    KGt = (KGt * 1582) + i5;
                    KGt = (KGt ^ 1480) + i5;
                }
                while (true) {
                    int i10 = zlA;
                    int i11 = i10 + 52;
                    if (i11 == 92) {
                        zlA = b0.y(i10, i10, FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, i10);
                        if (KGt <= 4096) {
                            do {
                                int i12 = KGt;
                                i4 = i12 + 130;
                                if (i4 == 73) {
                                    KGt = (i12 % 34) >> 12;
                                } else if (i4 != 226) {
                                }
                                KGt = (KGt ^ 5045) % 118;
                            } while (i4 != 358);
                            while (true) {
                                KGt = (KGt * 42) >> 19;
                            }
                        }
                    } else if (i11 == 151) {
                        zlA = b0.a(i10, i10, 49, 77);
                        break;
                    }
                }
            }
            if (i8 >= str.length()) {
                return new String(cArr2);
            }
            cArr2[i8] = (char) (charArray[i8] ^ cArr[i]);
            i8++;
            i++;
        } while ((zlA ^ 8138) == 0);
        if (KGt <= 4096) {
            while (true) {
                i3 = KGt;
                int i13 = i3 + 65;
                if (i13 == 46) {
                    KGt = (i3 ^ 5402) * 27;
                    break;
                }
                if (i13 == 93) {
                    break;
                }
            }
            while (true) {
                KGt = (KGt + i3) * 105;
            }
        } else {
            while (zlA + 39 != 72) {
            }
            while (true) {
                zlA = (zlA ^ 7033) % 36;
                if (KGt <= 4096) {
                    while (true) {
                        i2 = KGt;
                        int i14 = i2 + 78;
                        if (i14 == 65) {
                            break;
                        }
                        if (i14 == 222) {
                            KGt = (i2 + i2) ^ 2033;
                        }
                    }
                    KGt = ((i2 + i2) % 75) ^ 1299;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        r6 = com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.zlA;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if ((com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.KGt ^ 4097) == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        r7 = com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.KGt;
        r8 = r7 + 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        if (r8 == 99) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (r8 == 289) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        if (r8 == 295) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.KGt = (r7 % 125) * 120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.KGt = androidx.camera.camera2.adapter.b0.v(r7, 12, 68, 90);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.KGt = (com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.KGt ^ 4655) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b7, code lost:
    
        com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.zlA = ((r6 ^ 1844) + r5) % 48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void hkfQwq() {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.tmxbehaviosecmodule.ZMHFYa.hkfQwq():void");
    }
}
