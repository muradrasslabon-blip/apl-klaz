package com.lexisnexisrisk.threatmetrix.tmxprofilingconnections;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: loaded from: classes5.dex */
public class SOhtar {
    public static int DUz = 9927;
    public static int nZJ = 9428;
    static char[] rMXFAv;

    static {
        UpfaIc();
    }

    public static String QIcdkv(String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        char[] cArr = rMXFAv;
        char[] cArr2 = new char[str.length()];
        if (nZJ > 9427) {
            char[] charArray = str.toCharArray();
            int i10 = 0;
            while (i10 < str.length()) {
                if (nZJ <= 9427) {
                    while (true) {
                        i7 = nZJ;
                        int i11 = i7 + 39;
                        if (i11 == 42) {
                            break;
                        }
                        if (i11 == 212) {
                            nZJ = (i7 >> 115) * 37;
                        }
                    }
                    nZJ = (i7 >> 38) + i7;
                }
                cArr2[i10] = (char) (charArray[i10] ^ cArr[i]);
                i10++;
                i++;
                if (DUz <= 9926) {
                    do {
                        i2 = DUz;
                        i3 = i2 + 39;
                        if (i3 == 7) {
                            loop9: while (true) {
                                DUz = (DUz + i2) * 126;
                                if (nZJ <= 9427) {
                                    do {
                                        i4 = nZJ;
                                        i5 = i4 + 65;
                                        if (i5 != 29) {
                                            if (i5 == 175) {
                                                nZJ = (i4 >> 44) >> 84;
                                                break loop9;
                                            }
                                            if (i5 == 240) {
                                                while (true) {
                                                    nZJ = (nZJ >> 32) * 47;
                                                }
                                            }
                                        } else {
                                            break loop9;
                                        }
                                    } while (i5 != 350);
                                    nZJ = (i4 + i4) >> 30;
                                }
                            }
                            while (true) {
                                nZJ = (nZJ * 28) % 65;
                            }
                        }
                    } while (i3 != 20);
                    DUz = (i2 + i2) % 65;
                    if (nZJ <= 9427) {
                        do {
                            int i12 = nZJ;
                            i6 = i12 + 91;
                            if (i6 == 91) {
                                while (true) {
                                    nZJ = (nZJ % 51) + i12;
                                }
                            }
                        } while (i6 != 97);
                        while (true) {
                            nZJ = (nZJ % 58) * 13;
                        }
                    }
                }
            }
            return new String(cArr2);
        }
        do {
            i8 = nZJ;
            i9 = i8 + 104;
            if (i9 == 11) {
                while (true) {
                    nZJ = (nZJ % 80) * 2436;
                }
            }
        } while (i9 != 149);
        while (true) {
            nZJ = (nZJ + i8) % 95;
        }
    }

    public static void UpfaIc() {
        int i;
        int i2;
        int i3;
        if ((nZJ ^ 9428) == 0) {
            char[] cArr = {13064, 31654, 20321, 24391, 2072, 5866, 13155, 24181};
            char[] cArr2 = new char[693];
            int i4 = 3;
            for (int i5 = 0; i5 < 693; i5++) {
                i4 = (((i4 + (i4 ^ i5)) + 97) + cArr[i5 & 7]) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
                cArr2[i5] = (char) i4;
            }
            rMXFAv = cArr2;
            return;
        }
        do {
            i = nZJ;
            i2 = i + 39;
            if (i2 != 7) {
                if (i2 != 63) {
                    if (i2 == 199) {
                        nZJ = (i ^ 3029) * 31;
                    }
                }
                i3 = (nZJ >> 83) >> 52;
                break;
            }
            break;
        } while (i2 != 304);
        i3 = ((i >> 121) + i) * 104;
        nZJ = i3;
        while (true) {
            nZJ = (nZJ ^ 3308) + i;
        }
    }
}
