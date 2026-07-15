package UjDApXYJO;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.BehavioSecCollector;
import com.behaviosec.android.IiikXx;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class MFMeww {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LKlqTd = null;
    public static int Msq = 2078;
    public static int Vee = 8743;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kJqIAZ;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mOWzUr;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mlEjCF;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String nERzsT;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String nrDSzN;
    private final AccessibilityManager ElNniT;
    private final PackageManager kJQMUH;

    static {
        MOv(false);
    }

    public MFMeww(Context context) {
        AccessibilityManager accessibilityManager;
        int i;
        int i2;
        int i3;
        int i4;
        Object systemService = context.getSystemService(mlEjCF.intern());
        if ((Msq ^ 2078) != 0) {
            if ((Vee ^ 8743) != 0) {
                while (true) {
                    int i5 = Vee;
                    int i6 = i5 + 26;
                    if (i6 != 51) {
                        if (i6 == 231) {
                            Vee = (i5 % 83) ^ 1843;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    Vee = (Vee % 4) % 33;
                }
            } else {
                while (true) {
                    i3 = Msq;
                    int i7 = i3 + 39;
                    if (i7 == 79) {
                        if (Vee <= 8742) {
                            do {
                                i4 = Vee;
                            } while (i4 + 91 != 40);
                            Vee = ((i4 + i4) >> 20) ^ 2037;
                        }
                        Msq = (i3 >> 35) ^ 1344;
                    } else if (i7 == 84) {
                        break;
                    }
                }
                Msq = i3 ^ 3582;
            }
        }
        if (systemService instanceof AccessibilityManager) {
            accessibilityManager = (AccessibilityManager) systemService;
            if ((Vee ^ 8743) != 0) {
                while (true) {
                    i = Vee;
                    int i8 = i + 52;
                    if (i8 == 38) {
                        i2 = i >> 50;
                        break;
                    } else if (i8 != 185) {
                        if (i8 == 364) {
                            i2 = i >> 112;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                Vee = i2 + i;
                while (true) {
                    Vee = ((Vee * 22) ^ 4329) >> 8;
                }
            }
        } else {
            accessibilityManager = null;
        }
        this.ElNniT = accessibilityManager;
        this.kJQMUH = context.getPackageManager();
    }

    private boolean DEKIEO(AccessibilityServiceInfo accessibilityServiceInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        PackageManager packageManager;
        int i6;
        int i7 = Build.VERSION.SDK_INT;
        int i8 = (i7 < (((BehavioSecCollector.AnonymousClass1.MUPKpU >>> 8) & 255) ^ 238) || (accessibilityServiceInfo.getCapabilities() & 32) == 0) ? 0 : 3;
        int i9 = accessibilityServiceInfo.feedbackType;
        if ((Vee ^ 8743) != 0) {
            while (true) {
                int i10 = Vee;
                int i11 = i10 + 195;
                if (i11 == 50) {
                    i6 = ((i10 >> 124) % 73) * 14;
                } else if (i11 == 62) {
                    Vee = (Vee >> 37) * 13;
                } else if (i11 == 214) {
                    Vee = (Vee % 32) + i10;
                    Vee = (Vee >> 37) * 13;
                } else if (i11 == 364) {
                    i6 = (i10 % 1) * 113;
                }
                Vee = i6;
                Vee = (Vee % 32) + i10;
                Vee = (Vee >> 37) * 13;
            }
        } else {
            if (i9 == 16) {
                i8++;
            }
            if (accessibilityServiceInfo.eventTypes == 0) {
                i8 += 2;
            }
            if (accessibilityServiceInfo.getSettingsActivityName() == null) {
                i8++;
            }
            if (accessibilityServiceInfo.notificationTimeout == 0) {
                i8++;
            }
            if (accessibilityServiceInfo.packageNames == null) {
                i8 += 2;
            }
            if (i7 >= ((BehavioSecCollector.AnonymousClass1.IbcNP & 255) ^ 102) && (packageManager = this.kJQMUH) != null && accessibilityServiceInfo.loadSummary(packageManager) == null) {
                i8++;
            }
            int i12 = Vee;
            if ((i12 ^ 8743) == 0) {
                if (i8 <= 6) {
                    return false;
                }
                if (Msq <= 2077) {
                    if ((i12 ^ 8743) == 0) {
                        while (true) {
                            int i13 = Msq;
                            int i14 = i13 + 117;
                            if (i14 == 18) {
                                Msq = (i13 + i13) * 5395;
                                break;
                            }
                            if (i14 == 99) {
                                int i15 = i13 ^ 4180;
                                int i16 = Vee;
                                if (i16 <= 8742) {
                                    do {
                                        i3 = Vee + 156;
                                        if (i3 == 34) {
                                            while (true) {
                                                Vee = ((Vee % 37) >> 83) * 105;
                                            }
                                        }
                                    } while (i3 != 183);
                                    while (true) {
                                        Vee = (Vee * 86) ^ 7139;
                                    }
                                } else {
                                    Msq = i15 * 10560;
                                    if ((i16 ^ 8743) != 0) {
                                        do {
                                            i = Vee;
                                            i2 = i + 143;
                                            if (i2 == 84) {
                                                while (true) {
                                                    Vee = (Vee ^ 8100) * 24;
                                                }
                                            }
                                        } while (i2 != 254);
                                        Vee = ((i * 115) >> 49) + i;
                                        return true;
                                    }
                                }
                            }
                        }
                    } else {
                        while (Vee + 104 != 17) {
                        }
                        while (true) {
                            Vee = ((Vee >> 68) ^ 3756) >> 4;
                        }
                    }
                }
                return true;
            }
            do {
                i4 = Vee;
                i5 = i4 + 208;
                if (i5 != 14) {
                    if (i5 == 40) {
                        Vee = (Vee >> 39) * 2418;
                    }
                }
                while (true) {
                    Vee = (Vee ^ 3516) + i4 + i4;
                    Vee = (Vee >> 39) * 2418;
                }
            } while (i5 != 184);
            while (true) {
                Vee = (Vee + i4) ^ 5357;
            }
        }
    }

    private boolean GWIKfa(AccessibilityServiceInfo accessibilityServiceInfo) {
        int i;
        PackageManager packageManager;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        int i4 = (i3 < ((BehavioSecCollector.AnonymousClass1.nYparl & 255) ^ 173) || (accessibilityServiceInfo.getCapabilities() & 1) == 0) ? 0 : 1;
        if (accessibilityServiceInfo.packageNames == null) {
            i4++;
        }
        if ((accessibilityServiceInfo.eventTypes & (((BehavioSecCollector.AnonymousClass1.WhQbjV >>> 16) & 65535) ^ 39392)) != 0) {
            i4 += 3;
        }
        int i5 = accessibilityServiceInfo.feedbackType;
        if (i5 == 16 || i5 == 0) {
            i4++;
        }
        if ((accessibilityServiceInfo.flags & 16) != 0) {
            i4 += 2;
        }
        int i6 = (BehavioSecCollector.AnonymousClass1.rvzArc >>> 16) & 255;
        if (Vee <= 8742) {
            do {
                int i7 = Vee;
                i2 = i7 + 143;
                if (i2 != 46) {
                    if (i2 == 65) {
                        Vee = b0.i(i7, i7, 116, 41);
                    } else if (i2 == 162) {
                        Vee = ((i7 % 74) >> 37) * 52;
                    }
                }
                Vee = (Vee + i7) % 40;
                break;
            } while (i2 != 234);
            while (true) {
                Vee *= 6674;
            }
        }
        if (i3 >= (i6 ^ 188) && (packageManager = this.kJQMUH) != null && accessibilityServiceInfo.loadSummary(packageManager) == null) {
            i4++;
        }
        if (i4 <= 5) {
            return false;
        }
        if ((Vee ^ 8743) == 0) {
            return true;
        }
        while (true) {
            i = Vee;
            int i8 = i + 130;
            if (i8 != 44) {
                if (i8 != 202) {
                    if (i8 == 302) {
                        Vee = (i >> 20) + i;
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        Vee = ((Vee >> 82) + i) % 116;
        while (true) {
            Vee = (Vee + i) >> 121;
        }
    }

    private String GgDAcp(AccessibilityServiceInfo accessibilityServiceInfo) {
        return accessibilityServiceInfo.getId().split("/".intern())[0];
    }

    public static /* synthetic */ void MOv(boolean z) {
        int i;
        int iK;
        int i2;
        int i3;
        int i4;
        int i5;
        nERzsT = IiikXx.NXZzvb("i\u0089K\u001bÃúP·ùÞÙò¡\u0092¤\u007fnÓÛë\u0093", (BehavioSecCollector.AnonymousClass1.RisLqw & 65535) ^ 51874);
        mlEjCF = IiikXx.uwTqVV("ÕgmÍ\u0081#\u0019yE\u0090\u008f\u0004\u0003", (BehavioSecCollector.AnonymousClass1.qqNqJN & 65535) ^ 7081);
        LKlqTd = IiikXx.xXYjpf("ÊÌSPä\u0083ÊëÓÿMGúa¥\u0004\u0014üI¡\"\u0089\n0Þ\u0095\u008eöFP\u0092\u0002\u001c\u000b\u0099\u0086d\u001d", 243);
        if ((Msq ^ 2078) != 0) {
            if (Vee <= 8742) {
                while (true) {
                    int i6 = Vee;
                    if (i6 + 39 == 6) {
                        Vee = ((i6 * 118) >> 100) + i6;
                    }
                }
            } else {
                while (true) {
                    i2 = Msq;
                    if ((Vee ^ 8743) == 0) {
                        int i7 = i2 + 13;
                        if (i7 != 38) {
                            if (i7 == 201) {
                                Msq = (i2 % 33) + i2;
                                break;
                            } else if (i7 == 300) {
                                Msq = (i2 ^ 5213) + i2;
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        while (Vee + 143 != 12) {
                        }
                        while (true) {
                            Vee = (Vee ^ 4388) % 51;
                        }
                    }
                }
                loop2: while (true) {
                    int i8 = Msq;
                    int i9 = Vee;
                    if ((i9 ^ 8743) != 0) {
                        while (true) {
                            int i10 = Vee;
                            int i11 = i10 + 91;
                            if (i11 == 7) {
                                i3 = (i10 ^ 4232) >> 29;
                            } else if (i11 == 130) {
                                i3 = (i10 + i10) ^ 2927;
                            }
                            Vee = i3;
                        }
                    } else {
                        Msq = b0.s(i8, i2, 114, i2);
                        if (i9 <= 8742) {
                            while (true) {
                                i4 = Vee;
                                int i12 = i4 + 52;
                                if (i12 == 14) {
                                    i5 = i4 * 924;
                                    break;
                                }
                                if (i12 != 31) {
                                    if (i12 == 110) {
                                        Vee = ((Vee + i4) * 21) ^ 1619;
                                        break loop2;
                                    } else if (i12 == 159) {
                                        i5 = ((i4 ^ 3920) * 83) % 29;
                                        break;
                                    }
                                } else {
                                    break loop2;
                                }
                            }
                            Vee = i5;
                        }
                    }
                }
                while (true) {
                    Vee = (Vee % 54) + i4;
                    Vee = ((Vee + i4) * 21) ^ 1619;
                }
            }
        }
        int i13 = BehavioSecCollector.AnonymousClass1.pVqvjR & 65535;
        if ((Vee ^ 8743) != 0) {
            while (true) {
                i = Vee;
                int i14 = i + 130;
                if (i14 != 64) {
                    if (i14 == 149) {
                        iK = (i + i) * 59;
                    } else if (i14 == 346) {
                        break;
                    } else if (i14 == 535) {
                        iK = b0.k(i, 86, i, i);
                    }
                    Vee = iK;
                }
                Vee = (Vee * FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE) ^ 4782;
            }
            Vee = (i % 21) % 94;
        }
        nrDSzN = IiikXx.TRcVXj("ü\u001dM6\"\u0097±", i13 ^ 6409);
        mOWzUr = IiikXx.NXZzvb("ç'\u0094O$+q", (BehavioSecCollector.AnonymousClass1.qqNqJN & 65535) ^ 7046);
        kJqIAZ = IiikXx.uwTqVV("\u00adMqði\bÕ\u0083Ã\u0093", 284);
    }

    private void bBVBmT(List<AccessibilityServiceInfo> list, List<AccessibilityServiceInfo> list2) {
        PackageInfo packageInfo;
        int i;
        int i2;
        if (this.kJQMUH == null || list == null) {
            return;
        }
        for (AccessibilityServiceInfo accessibilityServiceInfo : list) {
            try {
                packageInfo = this.kJQMUH.getPackageInfo(GgDAcp(accessibilityServiceInfo), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo != null) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null) {
                    if (Msq <= 2077) {
                        do {
                            i = Msq;
                        } while (i + 65 != 49);
                        do {
                            Msq = ((Msq * 52) + i) >> FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
                        } while (Vee > 8742);
                        while (true) {
                            i2 = Vee;
                            int i3 = i2 + 117;
                            if (i3 == 86) {
                                break;
                            }
                            if (i3 == 277) {
                                Vee = (Vee >> 72) ^ 4738;
                                break;
                            }
                        }
                        while (true) {
                            Vee = ((Vee + i2) >> 43) ^ 1076;
                            Vee = (Vee >> 72) ^ 4738;
                        }
                    }
                } else if ((applicationInfo.flags & 129) == 0) {
                    list2.add(accessibilityServiceInfo);
                }
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x002f -> B:22:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void bsRfvw(java.util.List<android.accessibilityservice.AccessibilityServiceInfo> r7) {
        /*
            r6 = this;
            android.view.accessibility.AccessibilityManager r0 = r6.ElNniT
            if (r0 == 0) goto Lc6
            android.content.pm.PackageManager r1 = r6.kJQMUH
            if (r1 != 0) goto La
            goto Lc6
        La:
            int r1 = com.behaviosec.android.BehavioSecCollector.AnonymousClass1.hBAwwY
            int r1 = r1 >>> 16
            int r2 = UjDApXYJO.MFMeww.Vee
            r3 = r2 ^ 8743(0x2227, float:1.2252E-41)
            if (r3 == 0) goto L46
        L14:
            int r6 = UjDApXYJO.MFMeww.Vee
            int r7 = r6 + 39
            r0 = 10
            if (r7 == r0) goto L32
            r0 = 14
            if (r7 == r0) goto L3a
            r0 = 83
            if (r7 == r0) goto L29
            r6 = 215(0xd7, float:3.01E-43)
            if (r7 == r6) goto L41
            goto L14
        L29:
            int r6 = r6 * 22
            r6 = r6 ^ 1946(0x79a, float:2.727E-42)
            int r6 = r6 * 63
        L2f:
            UjDApXYJO.MFMeww.Vee = r6
            goto L41
        L32:
            int r6 = r6 >> 71
            r6 = r6 ^ 1351(0x547, float:1.893E-42)
            int r6 = r6 % 119
            UjDApXYJO.MFMeww.Vee = r6
        L3a:
            int r6 = UjDApXYJO.MFMeww.Vee
            r6 = r6 ^ 2834(0xb12, float:3.971E-42)
            int r6 = r6 % 36
            goto L2f
        L41:
            int r6 = UjDApXYJO.MFMeww.Vee
            int r6 = r6 >> 31
            goto L2f
        L46:
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r3 = UjDApXYJO.MFMeww.Msq
            r4 = 2077(0x81d, float:2.91E-42)
            r5 = 68
            if (r3 > r4) goto L88
            r2 = r2 ^ 8743(0x2227, float:1.2252E-41)
            if (r2 == 0) goto L6f
        L54:
            int r2 = UjDApXYJO.MFMeww.Vee
            int r3 = r2 + 65
            r4 = 66
            if (r3 == r4) goto L6a
            r4 = 238(0xee, float:3.34E-43)
            if (r3 == r4) goto L61
            goto L54
        L61:
            int r2 = r2 % 107
            int r2 = r2 >> 25
            int r2 = r2 % 102
            UjDApXYJO.MFMeww.Vee = r2
            goto L54
        L6a:
            r3 = r2 ^ 1818(0x71a, float:2.548E-42)
            int r3 = r3 + r2
            UjDApXYJO.MFMeww.Vee = r3
        L6f:
            int r2 = UjDApXYJO.MFMeww.Msq
            int r3 = r2 + 39
            r4 = 62
            if (r3 == r4) goto L84
            r4 = 203(0xcb, float:2.84E-43)
            if (r3 == r4) goto L7c
            goto L6f
        L7c:
            int r6 = UjDApXYJO.MFMeww.Msq
            int r6 = r6 + r2
            int r6 = r6 % 30
            UjDApXYJO.MFMeww.Msq = r6
            goto L7c
        L84:
            int r2 = r2 + r2
            int r2 = r2 % r5
            UjDApXYJO.MFMeww.Msq = r2
        L88:
            r2 = 214(0xd6, float:3.0E-43)
            r1 = r1 ^ r2
            java.util.List r0 = r0.getEnabledAccessibilityServiceList(r1)
            int r1 = UjDApXYJO.MFMeww.Vee
            r3 = 8742(0x2226, float:1.225E-41)
            if (r1 > r3) goto Lc3
        L95:
            int r1 = UjDApXYJO.MFMeww.Vee
            int r3 = r1 + 52
            r4 = 61
            if (r3 == r4) goto Lb4
            if (r3 == r5) goto Lad
            if (r3 == r2) goto Lbb
            r4 = 370(0x172, float:5.18E-43)
            if (r3 == r4) goto La6
            goto L95
        La6:
            r1 = r1 ^ 1584(0x630, float:2.22E-42)
            int r1 = r1 * 45
        Laa:
            UjDApXYJO.MFMeww.Vee = r1
            goto Lbb
        Lad:
            int r2 = r1 >> 52
            int r2 = r2 + r1
            int r2 = r2 * 16
            UjDApXYJO.MFMeww.Vee = r2
        Lb4:
            int r1 = UjDApXYJO.MFMeww.Vee
            r1 = r1 ^ 2547(0x9f3, float:3.569E-42)
            int r1 = r1 >> 25
            goto Laa
        Lbb:
            int r1 = UjDApXYJO.MFMeww.Vee
            int r1 = r1 >> 13
            int r1 = r1 * 126
            UjDApXYJO.MFMeww.Vee = r1
        Lc3:
            r6.bBVBmT(r0, r7)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MFMeww.bsRfvw(java.util.List):void");
    }

    private void ceONpI(List<AccessibilityServiceInfo> list) {
        AccessibilityManager accessibilityManager = this.ElNniT;
        if (accessibilityManager == null || this.kJQMUH == null) {
            return;
        }
        bBVBmT(accessibilityManager.getInstalledAccessibilityServiceList(), list);
    }

    /* JADX WARN: Path cross not found for [B:56:?, B:49:?], limit reached: 53 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091 A[EDGE_INSN: B:51:0x0091->B:34:0x0091 BREAK  A[LOOP:4: B:28:0x007e->B:53:0x007e], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0091 -> B:26:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<java.lang.String> tAJVKz() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.ceONpI(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r2 = r0.next()
            android.accessibilityservice.AccessibilityServiceInfo r2 = (android.accessibilityservice.AccessibilityServiceInfo) r2
            java.lang.String r2 = r3.GgDAcp(r2)
            r1.add(r2)
            int r2 = UjDApXYJO.MFMeww.Msq
            r2 = r2 ^ 2078(0x81e, float:2.912E-42)
            if (r2 == 0) goto L11
        L2a:
            int r2 = UjDApXYJO.MFMeww.Msq
            int r3 = r2 + 26
            r0 = 5
            if (r3 == r0) goto L62
            r0 = 108(0x6c, float:1.51E-43)
            if (r3 == r0) goto L59
            r0 = 219(0xdb, float:3.07E-43)
            if (r3 == r0) goto L6f
            r0 = 331(0x14b, float:4.64E-43)
            if (r3 == r0) goto L3e
            goto L2a
        L3e:
            int r3 = r2 + r2
            r3 = r3 ^ 4959(0x135f, float:6.949E-42)
            UjDApXYJO.MFMeww.Msq = r3
            int r3 = UjDApXYJO.MFMeww.Vee
            r3 = r3 ^ 8743(0x2227, float:1.2252E-41)
            if (r3 == 0) goto L59
        L4a:
            int r3 = UjDApXYJO.MFMeww.Vee
            int r0 = r3 + 65
            r1 = 80
            if (r0 == r1) goto L53
            goto L4a
        L53:
            int r3 = r3 >> 86
            r3 = r3 ^ 5448(0x1548, float:7.634E-42)
            UjDApXYJO.MFMeww.Vee = r3
        L59:
            int r3 = UjDApXYJO.MFMeww.Msq
            int r3 = r3 + r2
            int r3 = r3 + r2
            int r3 = r3 >> 34
            UjDApXYJO.MFMeww.Msq = r3
            goto L2a
        L62:
            int r3 = r2 + r2
            r3 = r3 ^ 4885(0x1315, float:6.845E-42)
            UjDApXYJO.MFMeww.Msq = r3
            int r3 = UjDApXYJO.MFMeww.Vee
            r3 = r3 ^ 8743(0x2227, float:1.2252E-41)
            if (r3 == 0) goto L6f
            goto L7e
        L6f:
            int r3 = UjDApXYJO.MFMeww.Msq
            r3 = r3 ^ 4916(0x1334, float:6.889E-42)
            int r3 = r3 + r2
            int r3 = r3 >> 115
            UjDApXYJO.MFMeww.Msq = r3
            int r3 = UjDApXYJO.MFMeww.Vee
            r0 = 8742(0x2226, float:1.225E-41)
            if (r3 > r0) goto L6f
        L7e:
            int r3 = UjDApXYJO.MFMeww.Vee
            int r0 = r3 + 78
            r1 = 29
            if (r0 == r1) goto L91
            r1 = 171(0xab, float:2.4E-43)
            if (r0 == r1) goto L8b
            goto L7e
        L8b:
            int r0 = r3 % 93
            int r0 = r0 + r3
            UjDApXYJO.MFMeww.Vee = r0
            goto L7e
        L91:
            int r3 = r3 >> 107
            int r3 = r3 * 13
            UjDApXYJO.MFMeww.Vee = r3
            goto L6f
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MFMeww.tAJVKz():java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0123, code lost:
    
        r8 = UjDApXYJO.MFMeww.Msq;
        r9 = UjDApXYJO.MFMeww.Vee;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0127, code lost:
    
        if (r9 > 8742) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0129, code lost:
    
        r8 = UjDApXYJO.MFMeww.Vee;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x012f, code lost:
    
        if ((r8 + 299) == 95) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0132, code lost:
    
        UjDApXYJO.MFMeww.Vee = ((r8 >> 92) + r8) ^ 3640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x013a, code lost:
    
        UjDApXYJO.MFMeww.Msq = (r8 * 1536) >> 73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0140, code lost:
    
        if (r9 > 8742) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0142, code lost:
    
        r8 = UjDApXYJO.MFMeww.Vee;
        r9 = r8 + 156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0147, code lost:
    
        if (r9 == 2) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x014b, code lost:
    
        if (r9 == 138) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014e, code lost:
    
        r8 = (r8 >> 120) * 83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0152, code lost:
    
        UjDApXYJO.MFMeww.Vee = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0155, code lost:
    
        r8 = ((r8 + r8) % 7) >> 94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void tlKwiL(android.content.pm.PackageInfo r9, java.util.Set<java.lang.String> r10) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MFMeww.tlKwiL(android.content.pm.PackageInfo, java.util.Set):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if ((UjDApXYJO.MFMeww.Vee ^ 8743) != 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        r2 = UjDApXYJO.MFMeww.Msq;
        r3 = r2 + 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r3 == 48) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        if (r3 == 108) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        if (r3 == 211) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
    
        UjDApXYJO.MFMeww.Msq = ((r2 * 96) % 35) ^ 3818;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0093, code lost:
    
        UjDApXYJO.MFMeww.Msq = (UjDApXYJO.MFMeww.Msq >> 75) * 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
    
        if (UjDApXYJO.MFMeww.Vee > 8742) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
    
        r2 = UjDApXYJO.MFMeww.Vee;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        if ((r2 + 91) == 38) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        UjDApXYJO.MFMeww.Vee = (r2 * 13) ^ 1840;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00af, code lost:
    
        UjDApXYJO.MFMeww.Msq = (r2 * 33) ^ 1150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b7, code lost:
    
        if (UjDApXYJO.MFMeww.Vee > 8742) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b9, code lost:
    
        r2 = UjDApXYJO.MFMeww.Vee;
        r6 = r2 + 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
    
        if (r6 == 99) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c3, code lost:
    
        if (r6 == 293) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
    
        if (r6 == 391) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cb, code lost:
    
        if (r6 == 581) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ce, code lost:
    
        UjDApXYJO.MFMeww.Vee = ((UjDApXYJO.MFMeww.Vee + r2) >> com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d7, code lost:
    
        UjDApXYJO.MFMeww.Vee = (r2 % 29) + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00dd, code lost:
    
        UjDApXYJO.MFMeww.Vee = (UjDApXYJO.MFMeww.Vee >> 77) >> 123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e6, code lost:
    
        UjDApXYJO.MFMeww.Vee = (UjDApXYJO.MFMeww.Vee >> 121) + r2;
     */
    /* JADX WARN: Path cross not found for [B:76:?, B:74:?], limit reached: 93 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00a8 -> B:30:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Set<java.lang.String> EqAIQz() {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MFMeww.EqAIQz():java.util.Set");
    }

    public Set<String> GkzVZx() {
        ApplicationInfo applicationInfo;
        int i;
        int i2;
        int i3;
        HashSet hashSet = new HashSet();
        for (String str : tAJVKz()) {
            PackageInfo packageInfo = null;
            try {
                PackageManager packageManager = this.kJQMUH;
                if (packageManager != null) {
                    packageInfo = packageManager.getPackageInfo(str, 4096);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if ((applicationInfo.flags & 1) == 0) {
                    tlKwiL(packageInfo, hashSet);
                    if ((Msq ^ 2078) != 0) {
                        while (true) {
                            i3 = Msq;
                            int i4 = i3 + 52;
                            if (i4 != 7) {
                                if (i4 == 195) {
                                    break;
                                }
                            } else {
                                Msq = (i3 * 116) ^ 4900;
                                if ((Vee ^ 8743) != 0) {
                                    while (Vee + 104 != 84) {
                                    }
                                    while (true) {
                                        Vee = (Vee * 73) >> 37;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Msq = (Msq % 73) + i3;
                        }
                    }
                } else if (Vee <= 8742) {
                    while (true) {
                        int i5 = Vee;
                        int i6 = i5 + 52;
                        if (i6 == 59) {
                            i = ((i5 ^ 1219) >> 46) ^ 1535;
                        } else if (i6 == 223) {
                            i2 = ((Vee ^ 3960) % 19) * FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
                            Vee = i2;
                        } else if (i6 == 293) {
                            i = i5 ^ 4269;
                        } else if (i6 == 377) {
                            i2 = (i5 ^ 1319) % 18;
                            Vee = i2;
                        }
                        Vee = i;
                        i2 = ((Vee ^ 3960) % 19) * FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
                        Vee = i2;
                    }
                }
            }
        }
        return hashSet;
    }

    public JSONArray JlVlaM() {
        return new JSONArray().put(nERzsT.intern()).put(new JSONObject().put(nrDSzN.intern(), bWRgHQ())).put(new JSONObject().put(kJqIAZ.intern(), EqAIQz())).put(new JSONObject().put(mOWzUr.intern(), GkzVZx()));
    }

    public Set<String> bWRgHQ() {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        bsRfvw(arrayList);
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(GgDAcp((AccessibilityServiceInfo) it.next()));
            if ((Msq ^ 2078) != 0) {
                if ((Vee ^ 8743) != 0) {
                    while (true) {
                        int i3 = Vee;
                        int i4 = i3 + 39;
                        if (i4 == 20) {
                            Vee = b0.o(i3, 4, 63, 113);
                            break;
                        }
                        if (i4 == 107) {
                            while (true) {
                                Vee = (Vee * 5014) % 57;
                            }
                        } else if (i4 == 177) {
                            Vee = (i3 ^ 4154) * 88;
                        }
                    }
                }
                do {
                    i = Msq;
                } while (i + 26 != 8);
                do {
                    Msq = ((Msq + i) >> 19) * 92;
                } while (Vee > 8742);
                while (true) {
                    i2 = Vee;
                    int i5 = i2 + 52;
                    if (i5 != 32) {
                        if (i5 == 209) {
                            Vee = (Vee + i2) ^ 1545;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    Vee = ((Vee % 31) ^ 2005) * 113;
                    Vee = (Vee + i2) ^ 1545;
                }
            }
        }
        return hashSet;
    }
}
