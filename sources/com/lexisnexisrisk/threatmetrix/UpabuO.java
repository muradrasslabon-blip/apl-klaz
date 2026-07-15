package com.lexisnexisrisk.threatmetrix;

import androidx.camera.camera2.adapter.b0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: loaded from: classes5.dex */
public class UpabuO {
    public static int Dpv = 9225;
    static char[] EVkwhu = null;
    public static int rbJ = 4336;

    static {
        NjrnIi();
    }

    public static void NjrnIi() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char[] cArr = {14171, 28489, 1446, 27180, 23952, 32238, 27712, 5997};
        if ((Dpv ^ 9225) != 0) {
            do {
                i7 = Dpv;
                i8 = i7 + 13;
                if (i8 == 92) {
                    Dpv = ((i7 >> 7) + i7) * 10;
                } else if (i8 != 260) {
                }
                while (true) {
                    Dpv = ((Dpv + i7) ^ 3194) >> 33;
                }
            } while (i8 != 306);
            Dpv = ((i7 % 65) * 67) >> 52;
        }
        char[] cArr2 = new char[730];
        int i9 = 3;
        int i10 = 0;
        while (i10 < 730) {
            int i11 = i9 + (i9 ^ i10) + 23;
            int i12 = Dpv;
            if (i12 <= 9224) {
                while (true) {
                    i = Dpv;
                    int i13 = i + 130;
                    if (i13 == 1) {
                        Dpv = ((i >> 121) >> 58) * 27;
                        break;
                    } else if (i13 == 77) {
                        break;
                    }
                }
                while (true) {
                    Dpv = ((Dpv % 24) + i) ^ 4829;
                }
            } else {
                i9 = (i11 + cArr[i10 & 7]) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
                cArr2[i10] = (char) i9;
                i10++;
                if (rbJ <= 4335) {
                    if ((i12 ^ 9225) != 0) {
                        do {
                            i5 = Dpv;
                            i6 = i5 + 26;
                            if (i6 == 33) {
                                while (true) {
                                    Dpv = b0.n(Dpv, 8, 2, 105);
                                }
                            } else if (i6 == 229) {
                                while (true) {
                                    Dpv = (Dpv * 27) % 63;
                                }
                            }
                        } while (i6 != 313);
                        while (true) {
                            Dpv = b0.p(Dpv, i5, i5, 56);
                        }
                    } else {
                        do {
                            i2 = rbJ + 26;
                            if (i2 == 68) {
                                do {
                                    int i14 = rbJ;
                                    i3 = Dpv;
                                    if (i3 <= 9224) {
                                        while (true) {
                                            i4 = Dpv;
                                            int i15 = i4 + 117;
                                            if (i15 == 25) {
                                                Dpv = b0.w(i4, 125, i4, 32);
                                                break;
                                            } else if (i15 == 99) {
                                                break;
                                            }
                                        }
                                        while (true) {
                                            Dpv = b0.x(Dpv, 75, 113, i4);
                                        }
                                    } else {
                                        rbJ = ((i14 * 119) >> 9) ^ 1540;
                                    }
                                } while ((i3 ^ 9225) == 0);
                                while (true) {
                                    int i16 = Dpv;
                                    int i17 = i16 + 39;
                                    if (i17 == 72) {
                                        Dpv = b0.r(i16, i16, i16, i16);
                                    } else if (i17 == 161) {
                                        break;
                                    }
                                }
                                while (true) {
                                    Dpv = ((Dpv % 76) >> 104) * 49;
                                }
                            }
                        } while (i2 != 128);
                        do {
                            rbJ = (rbJ >> 23) ^ 789;
                        } while (Dpv > 9224);
                        while (true) {
                            int i18 = Dpv;
                            int i19 = i18 + 52;
                            if (i19 == 60) {
                                Dpv = i18 + i18 + i18;
                            } else if (i19 != 259) {
                                if (i19 == 302) {
                                    break;
                                }
                            }
                            Dpv = b0.t(Dpv, 42, 65, i18);
                        }
                        while (true) {
                            Dpv = (Dpv % 77) >> 50;
                        }
                    }
                }
            }
        }
        EVkwhu = cArr2;
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String TGERnz(String str, int i) {
        int i2;
        int i3;
        int i4;
        char[] cArr = EVkwhu;
        char[] cArr2 = new char[str.length()];
        char[] charArray = str.toCharArray();
        int i5 = 0;
        while (rbJ > 4335) {
            if (i5 >= str.length()) {
                return new String(cArr2);
            }
            cArr2[i5] = (char) (charArray[i5] ^ cArr[i]);
            i5++;
            i++;
            if ((Dpv ^ 9225) != 0) {
                while (true) {
                    int i6 = Dpv;
                    int i7 = i6 + 65;
                    if (i7 == 6) {
                        Dpv = (i6 * 102) ^ 1456;
                    } else if (i7 == 58) {
                        break;
                    }
                }
                while (true) {
                    Dpv = ((Dpv >> 124) >> 49) % 63;
                }
            }
        }
        if (Dpv <= 9224) {
            while (true) {
                i4 = Dpv;
                int i8 = i4 + 39;
                if (i8 != 5) {
                    if (i8 == 98) {
                        Dpv = ((i4 + i4) ^ 1080) % 83;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                Dpv = ((Dpv % 116) + i4) >> 71;
            }
        } else {
            while (true) {
                i2 = rbJ;
                int i9 = i2 + 52;
                if (i9 != 91) {
                    if (i9 == 232) {
                        rbJ = ((i2 + i2) >> 63) % 114;
                        if ((Dpv ^ 9225) != 0) {
                            do {
                                i3 = Dpv;
                            } while (i3 + 78 != 13);
                            Dpv = (i3 % 124) >> 74;
                        }
                    } else if (i9 == 318) {
                        break;
                    }
                }
                rbJ = (rbJ ^ 3198) + i2;
            }
            while (true) {
                rbJ = ((rbJ >> 94) >> 48) + i2;
            }
        }
    }
}
