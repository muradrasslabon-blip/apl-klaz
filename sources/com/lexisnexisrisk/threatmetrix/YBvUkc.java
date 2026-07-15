package com.lexisnexisrisk.threatmetrix;

import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: loaded from: classes.dex */
public class YBvUkc {
    public static int Hev = 9562;
    static char[] PGePvt = null;
    static char[] QJgiie = null;
    static char[] QTViue = null;
    public static int rBU = 4652;
    static char[] xmmSN;

    static {
        UBTdgn();
        xeqQWX();
        TAXFGG();
        TcjRUi();
    }

    public static String NXZzvb(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        char[] cArr = PGePvt;
        char[] cArr2 = new char[str.length()];
        if ((Hev ^ 9562) == 0) {
            char[] charArray = str.toCharArray();
            int i6 = 0;
            while (i6 < str.length()) {
                if (Hev <= 9561) {
                    do {
                        int i7 = Hev;
                        i3 = i7 + 39;
                        if (i3 == 30) {
                            Hev = (i7 * 5985) % 40;
                        }
                    } while (i3 != 112);
                    while (true) {
                        Hev = (Hev % 51) * 1892;
                    }
                }
                cArr2[i6] = (char) (charArray[i6] ^ cArr[i]);
                i6++;
                i++;
                if (rBU <= 4651) {
                    if ((Hev ^ 9562) != 0) {
                        while (true) {
                            int i8 = Hev;
                            int i9 = i8 + 52;
                            if (i9 == 68) {
                                Hev = (i8 >> 47) ^ 2501;
                                break;
                            }
                            if (i9 == 150) {
                                while (true) {
                                    Hev = (Hev >> 14) + i8 + i8;
                                }
                            } else if (i9 == 199) {
                                break;
                            }
                        }
                        while (true) {
                            Hev *= 1334;
                        }
                    } else {
                        while (true) {
                            i2 = rBU;
                            int i10 = i2 + 39;
                            if (i10 == 70) {
                                rBU = ((i2 ^ 1576) + i2) * 116;
                            } else if (i10 == 224) {
                                break;
                            }
                        }
                        do {
                            rBU = rBU + i2 + i2;
                        } while ((Hev ^ 9562) == 0);
                        while (true) {
                            int i11 = Hev;
                            if (i11 + 78 == 29) {
                                Hev = (i11 >> 17) >> 58;
                            }
                        }
                    }
                }
            }
            return new String(cArr2);
        }
        do {
            i4 = Hev;
            i5 = i4 + 104;
            if (i5 != 22) {
                if (i5 == 142) {
                    while (true) {
                        Hev = (Hev + i4) ^ 3874;
                    }
                } else if (i5 == 150) {
                    Hev = (i4 + i4) ^ 1585;
                }
            }
            while (true) {
                Hev *= 204;
            }
        } while (i5 != 327);
        while (true) {
            Hev = Hev + i4 + i4;
        }
    }

    public static void TAXFGG() {
        int i;
        int iZ;
        if ((Hev ^ 9562) == 0) {
            char[] cArr = {20725, 7390, 19089, 20843, 10574, 2897, 32044, 27302};
            char[] cArr2 = new char[760];
            int i2 = 3;
            int i3 = 0;
            while (i3 < 760) {
                i2 = (((i2 + (i2 ^ i3)) + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) + cArr[i3 & 7]) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
                cArr2[i3] = (char) i2;
                i3++;
                if ((rBU ^ 4652) != 0) {
                    do {
                        int i4 = rBU;
                        i = i4 + 26;
                        if (i == 35) {
                            rBU = (i4 + i4) >> FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
                            if ((Hev ^ 9562) != 0) {
                                while (true) {
                                    int i5 = Hev;
                                    int i6 = i5 + 65;
                                    if (i6 == 94) {
                                        while (true) {
                                            Hev = (Hev ^ 1300) % 114;
                                        }
                                    } else if (i6 != 289) {
                                        if (i6 == 391) {
                                            Hev = b0.C(i5, 95, 37, 74);
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                while (true) {
                                    Hev = ((Hev >> FacebookMediationAdapter.ERROR_NULL_CONTEXT) * 18) >> 69;
                                }
                            }
                        }
                    } while (i != 185);
                    while (true) {
                        int i7 = rBU;
                        if ((Hev ^ 9562) != 0) {
                            break;
                        } else {
                            rBU = (i7 * 1705) >> 125;
                        }
                    }
                    while (true) {
                        int i8 = Hev;
                        int i9 = i8 + 78;
                        if (i9 == 39) {
                            while (true) {
                                Hev = (Hev % 58) >> 14;
                            }
                        } else if (i9 == 184) {
                            Hev = i8 >> 82;
                        } else if (i9 == 258) {
                            while (true) {
                                Hev = b0.q(Hev, 95, i8, 61);
                            }
                        }
                    }
                }
            }
            QJgiie = cArr2;
            return;
        }
        while (true) {
            int i10 = Hev;
            int i11 = i10 + 13;
            if (i11 == 73) {
                Hev = i10 >> 28;
            } else if (i11 == 267) {
                iZ = ((i10 ^ 4588) + i10) >> 102;
                Hev = iZ;
            } else if (i11 != 373) {
            }
            iZ = b0.z(Hev, 122, i10, i10);
            Hev = iZ;
        }
    }

    public static String TRcVXj(String str, int i) {
        int i2;
        int i3;
        int iZ;
        char[] cArr = QJgiie;
        char[] cArr2 = new char[str.length()];
        char[] charArray = str.toCharArray();
        int i4 = 0;
        while (Hev > 9561) {
            if (i4 >= str.length()) {
                return new String(cArr2);
            }
            cArr2[i4] = (char) (charArray[i4] ^ cArr[i]);
            i4++;
            i++;
            if (Hev <= 9561) {
                do {
                    int i5 = Hev;
                    i3 = i5 + 52;
                    if (i3 == 75) {
                        iZ = (i5 ^ 3692) >> 44;
                    } else if (i3 == 263) {
                        iZ = b0.z(i5, 51, i5, i5);
                    }
                    Hev = iZ;
                } while (i3 != 275);
                while (true) {
                    Hev = ((Hev ^ 2063) >> 89) * 96;
                }
            }
        }
        while (true) {
            int i6 = Hev;
            int i7 = i6 + 26;
            if (i7 != 5) {
                if (i7 != 167) {
                    if (i7 == 243) {
                        Hev = (i6 * 31) ^ 2146;
                    } else if (i7 != 278) {
                    }
                    Hev = (Hev >> 89) + i6 + i6;
                }
                i2 = (Hev ^ 2446) % 35;
            } else {
                i2 = i6 ^ 5199;
            }
            Hev = i2;
        }
    }

    public static void TcjRUi() {
        char[] cArr = {20703, 7844, 17078, 24467, 28555, 24369, 16925, 27527};
        char[] cArr2 = new char[751];
        int i = 3;
        for (int i2 = 0; i2 < 751; i2++) {
            i = (((i + (i ^ i2)) + 13) + cArr[i2 & 7]) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
            cArr2[i2] = (char) i;
        }
        xmmSN = cArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = (com.lexisnexisrisk.threatmetrix.YBvUkc.Hev >> 53) ^ 1133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = ((com.lexisnexisrisk.threatmetrix.YBvUkc.Hev ^ 4071) + r0) * 84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0037, code lost:
    
        com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = ((com.lexisnexisrisk.threatmetrix.YBvUkc.Hev * 8) ^ 3185) % 37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void UBTdgn() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.YBvUkc.UBTdgn():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cd, code lost:
    
        r11 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev;
        r12 = r11 + 52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d1, code lost:
    
        if (r12 == 65) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d5, code lost:
    
        if (r12 == 218) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d9, code lost:
    
        if (r12 == 399) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
    
        com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = ((r11 % 43) % 75) ^ 3695;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e3, code lost:
    
        r11 = ((com.lexisnexisrisk.threatmetrix.YBvUkc.Hev + r11) ^ 3711) % 75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e9, code lost:
    
        com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        r11 = ((com.lexisnexisrisk.threatmetrix.YBvUkc.Hev >> 83) % 123) ^ 1684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e9, code lost:
    
        r11 = ((com.lexisnexisrisk.threatmetrix.YBvUkc.Hev >> 83) % 123) ^ 1684;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String uwTqVV(java.lang.String r11, int r12) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.YBvUkc.uwTqVV(java.lang.String, int):java.lang.String");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.String xXYjpf(java.lang.String r7, int r8) {
        /*
            char[] r0 = com.lexisnexisrisk.threatmetrix.YBvUkc.xmmSN
            int r1 = r7.length()
            char[] r1 = new char[r1]
            char[] r2 = r7.toCharArray()
            r3 = 0
        Ld:
            int r4 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            r5 = 9561(0x2559, float:1.3398E-41)
            if (r4 > r5) goto L42
        L13:
            int r7 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            int r8 = r7 + 52
            r0 = 4
            if (r8 == r0) goto L3b
            r0 = 96
            if (r8 == r0) goto L2a
            r0 = 150(0x96, float:2.1E-43)
            if (r8 == r0) goto L33
            r0 = 197(0xc5, float:2.76E-43)
            if (r8 == r0) goto L27
            goto L13
        L27:
            int r8 = r7 * 123
            goto L30
        L2a:
            int r8 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            int r8 = r8 % 15
            int r8 = r8 >> 30
        L30:
            int r8 = r8 + r7
            com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = r8
        L33:
            int r8 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            r8 = r8 ^ 3581(0xdfd, float:5.018E-42)
            int r8 = r8 + r7
            com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = r8
            goto L2a
        L3b:
            r7 = r7 ^ 6247(0x1867, float:8.754E-42)
            int r7 = r7 * 114
            com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = r7
            goto L13
        L42:
            int r4 = r7.length()
            if (r3 >= r4) goto L74
            char r4 = r2[r3]
            char r6 = r0[r8]
            r4 = r4 ^ r6
            char r4 = (char) r4
            r1[r3] = r4
            int r3 = r3 + 1
            int r8 = r8 + 1
            int r4 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            if (r4 > r5) goto Ld
        L58:
            int r7 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            int r8 = r7 + 39
            r0 = 71
            if (r8 == r0) goto L6b
            r0 = 156(0x9c, float:2.19E-43)
            if (r8 == r0) goto L65
            goto L58
        L65:
            int r7 = r7 + r7
            int r7 = r7 % 124
            com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = r7
            goto L58
        L6b:
            int r7 = com.lexisnexisrisk.threatmetrix.YBvUkc.Hev
            int r7 = r7 * 5076
            int r7 = r7 >> 91
            com.lexisnexisrisk.threatmetrix.YBvUkc.Hev = r7
            goto L6b
        L74:
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.YBvUkc.xXYjpf(java.lang.String, int):java.lang.String");
    }

    public static void xeqQWX() {
        int i;
        if (Hev > 9561) {
            char[] cArr = {30722, 29830, 20015, 27884, 6593, 17486, 16554, 11193};
            char[] cArr2 = new char[514];
            int i2 = 3;
            for (int i3 = 0; i3 < 514; i3++) {
                i2 = (((i2 + (i2 ^ i3)) + 113) + cArr[i3 & 7]) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
                cArr2[i3] = (char) i2;
            }
            PGePvt = cArr2;
            return;
        }
        do {
            i = Hev;
        } while (i + 13 != 29);
        while (true) {
            Hev = b0.s(Hev, i, 45, i);
        }
    }
}
