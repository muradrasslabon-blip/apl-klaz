package com.behaviosec.android;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.BehavioSecCollector;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class LogBridge {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DFHqKG = null;
    private static boolean GDGUtd = false;
    public static int IKW = 5596;
    public static int KLn = 2320;
    private static final boolean RJupTW = false;
    private static boolean RYhhTm = false;
    private static boolean YZObct = false;
    private static final boolean Yxuzpi = false;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cfwAap;
    private static boolean kHBNLl;
    private static boolean kPjCFG;
    private static LogBridge mGeGVl;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mnCNOU;
    private final WeakReference<Context> DkScMW;
    private OutputStream NDCOA = null;

    static {
        xlG(false);
        kPjCFG = false;
        kHBNLl = false;
        YZObct = false;
        GDGUtd = false;
        RYhhTm = false;
        mGeGVl = new LogBridge(null);
    }

    private LogBridge(Context context) {
        this.DkScMW = new WeakReference<>(context);
    }

    public static void d(String str, String str2) {
        if (kHBNLl) {
            mGeGVl.kaQKZH(3, str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (GDGUtd) {
            mGeGVl.kaQKZH(6, str, str2);
        }
    }

    public static boolean getInfoLog() {
        return kPjCFG;
    }

    public static void i(String str, String str2) {
        if (kPjCFG) {
            mGeGVl.kaQKZH(4, str, str2);
        }
    }

    public static void init(Context context, int i) {
        mGeGVl = new LogBridge(context);
        GDGUtd = true;
        RYhhTm = true;
        kPjCFG = false;
        kHBNLl = false;
        YZObct = false;
    }

    /* JADX WARN: Path cross not found for [B:23:0x0072, B:188:0x02bc], limit reached: 527 */
    /* JADX WARN: Path cross not found for [B:25:0x0089, B:108:0x019e], limit reached: 527 */
    /* JADX WARN: Path cross not found for [B:410:?, B:405:?], limit reached: 527 */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0120 A[LOOP:8: B:71:0x0120->B:415:0x0120, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0153  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:272:0x040b -> B:283:0x0434). Please report as a decompilation issue!!! */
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
    private void kaQKZH(int r23, java.lang.String r24, java.lang.String r25, java.lang.Throwable r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 1419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.behaviosec.android.LogBridge.kaQKZH(int, java.lang.String, java.lang.String, java.lang.Throwable, boolean):void");
    }

    private static File mEggFl(String str, String str2) {
        String strIntern;
        int i;
        StringBuilder sb = new StringBuilder();
        b0.h(cfwAap, str, sb);
        sb.append(DFHqKG.intern());
        if (str2 != null) {
            strIntern = "/".intern() + str2;
            if ((IKW ^ 5596) != 0) {
                while (true) {
                    int i2 = IKW;
                    int i3 = i2 + 26;
                    if (i3 != 34) {
                        if (i3 == 102) {
                            IKW = (i2 % 7) % 70;
                            break;
                        }
                        if (i3 == 233) {
                            i = ((i2 ^ 5430) * 16) % 49;
                            break;
                        }
                        if (i3 == 414) {
                            i = (i2 >> 116) * 3625;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                IKW = i;
                while (true) {
                    IKW = (IKW % 39) * 31;
                }
            }
        } else {
            strIntern = "".intern();
        }
        sb.append(strIntern);
        File file = new File(Environment.getExternalStorageDirectory(), sb.toString());
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        Log.w(file.getAbsolutePath(), mnCNOU.intern());
        return null;
    }

    public static void v(String str, String str2) {
        if (YZObct) {
            mGeGVl.kaQKZH(2, str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        r5 = com.behaviosec.android.LogBridge.KLn;
        r6 = com.behaviosec.android.LogBridge.IKW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r6 > 5595) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        r7 = com.behaviosec.android.LogBridge.IKW;
        r5 = r7 + 104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (r5 == 64) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        if (r5 == 208) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if (r5 == 272) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        if (r5 == 389) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        com.behaviosec.android.LogBridge.IKW = (com.behaviosec.android.LogBridge.IKW * 85) >> 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007a, code lost:
    
        com.behaviosec.android.LogBridge.IKW = (com.behaviosec.android.LogBridge.IKW * 120) ^ 2328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        com.behaviosec.android.LogBridge.IKW = (r7 * 77) ^ 1687;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
    
        r5 = (r5 ^ 4652) % 77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008e, code lost:
    
        if (r6 > 5595) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0090, code lost:
    
        r6 = com.behaviosec.android.LogBridge.IKW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        if ((r6 + 156) == 58) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        com.behaviosec.android.LogBridge.IKW = (r6 * 66) ^ 2855;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0087, code lost:
    
        com.behaviosec.android.LogBridge.IKW = (com.behaviosec.android.LogBridge.IKW + r7) >> 30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x003c, code lost:
    
        com.behaviosec.android.LogBridge.KLn = r5 * 94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void w(java.lang.String r5, java.lang.String r6, java.lang.Throwable r7) {
        /*
            boolean r0 = com.behaviosec.android.LogBridge.RYhhTm
            if (r0 == 0) goto La6
            com.behaviosec.android.LogBridge r0 = com.behaviosec.android.LogBridge.mGeGVl
            int r1 = com.behaviosec.android.LogBridge.KLn
            r1 = r1 ^ 2320(0x910, float:3.251E-42)
            if (r1 == 0) goto La2
        Lc:
            int r1 = com.behaviosec.android.LogBridge.KLn
            int r2 = com.behaviosec.android.LogBridge.IKW
            r3 = 5595(0x15db, float:7.84E-42)
            if (r2 > r3) goto L25
        L14:
            int r2 = com.behaviosec.android.LogBridge.IKW
            int r5 = r2 + 143
            r6 = 97
            if (r5 == r6) goto L1d
            goto L14
        L1d:
            int r5 = com.behaviosec.android.LogBridge.IKW
            int r5 = r5 + r2
            int r5 = r5 >> 52
            com.behaviosec.android.LogBridge.IKW = r5
            goto L1d
        L25:
            int r2 = r1 + 26
            r4 = 79
            if (r2 == r4) goto L51
            r4 = 222(0xde, float:3.11E-43)
            if (r2 == r4) goto L4a
            r4 = 353(0x161, float:4.95E-43)
            if (r2 == r4) goto L3f
            r4 = 515(0x203, float:7.22E-43)
            if (r2 == r4) goto L38
            goto Lc
        L38:
            int r1 = r1 % 56
            r5 = r1 ^ 3103(0xc1f, float:4.348E-42)
        L3c:
            com.behaviosec.android.LogBridge.KLn = r5
            goto L51
        L3f:
            int r5 = com.behaviosec.android.LogBridge.KLn
            int r5 = r5 % 78
            r5 = r5 ^ 3451(0xd7b, float:4.836E-42)
            int r5 = r5 >> 120
            com.behaviosec.android.LogBridge.KLn = r5
            goto L3f
        L4a:
            int r1 = r1 * 8
            int r1 = r1 % 102
            com.behaviosec.android.LogBridge.KLn = r1
            goto La2
        L51:
            int r5 = com.behaviosec.android.LogBridge.KLn
            int r6 = com.behaviosec.android.LogBridge.IKW
            if (r6 > r3) goto L8a
        L57:
            int r7 = com.behaviosec.android.LogBridge.IKW
            int r5 = r7 + 104
            r6 = 64
            if (r5 == r6) goto L7a
            r6 = 208(0xd0, float:2.91E-43)
            if (r5 == r6) goto L82
            r6 = 272(0x110, float:3.81E-43)
            if (r5 == r6) goto L75
            r6 = 389(0x185, float:5.45E-43)
            if (r5 == r6) goto L6c
            goto L57
        L6c:
            int r5 = com.behaviosec.android.LogBridge.IKW
            int r5 = r5 * 85
            int r5 = r5 >> 13
            com.behaviosec.android.LogBridge.IKW = r5
            goto L6c
        L75:
            int r5 = r7 * 77
            r5 = r5 ^ 1687(0x697, float:2.364E-42)
            goto L87
        L7a:
            int r5 = com.behaviosec.android.LogBridge.IKW
            int r5 = r5 * 120
            r5 = r5 ^ 2328(0x918, float:3.262E-42)
            com.behaviosec.android.LogBridge.IKW = r5
        L82:
            int r5 = com.behaviosec.android.LogBridge.IKW
            int r5 = r5 + r7
            int r5 = r5 >> 30
        L87:
            com.behaviosec.android.LogBridge.IKW = r5
            goto L7a
        L8a:
            r5 = r5 ^ 4652(0x122c, float:6.519E-42)
            int r5 = r5 % 77
            if (r6 > r3) goto L9f
        L90:
            int r6 = com.behaviosec.android.LogBridge.IKW
            int r7 = r6 + 156
            r0 = 58
            if (r7 == r0) goto L99
            goto L90
        L99:
            int r6 = r6 * 66
            r6 = r6 ^ 2855(0xb27, float:4.001E-42)
            com.behaviosec.android.LogBridge.IKW = r6
        L9f:
            int r5 = r5 * 94
            goto L3c
        La2:
            r1 = 5
            r0.kaQKZH(r1, r5, r6, r7)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.behaviosec.android.LogBridge.w(java.lang.String, java.lang.String, java.lang.Throwable):void");
    }

    public static /* synthetic */ void xlG(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        DFHqKG = IiikXx.TRcVXj("\u0089<\u0004ÿ¼@", (BehavioSecCollector.AnonymousClass1.nYparl & 65535) ^ 11686);
        if ((IKW ^ 5596) == 0) {
            int i6 = BehavioSecCollector.AnonymousClass1.pEzAPf >>> 16;
            if (KLn <= 2319) {
                while (true) {
                    int i7 = KLn;
                    int i8 = i7 + 13;
                    if (i8 == 41) {
                        KLn = i7 + i7 + i7;
                        break;
                    }
                    if (i8 == 139) {
                        break;
                    }
                    if (i8 == 257) {
                        int i9 = i7 ^ 2840;
                        if (IKW <= 5595) {
                            while (true) {
                                i2 = IKW;
                                int i10 = i2 + 104;
                                if (i10 != 80) {
                                    if (i10 == 275) {
                                        IKW = (IKW % FacebookMediationAdapter.ERROR_NULL_CONTEXT) >> 97;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            while (true) {
                                IKW = (IKW + i2) * 55;
                                IKW = (IKW % FacebookMediationAdapter.ERROR_NULL_CONTEXT) >> 97;
                            }
                        } else {
                            i = (i9 + i7) % 13;
                        }
                    } else if (i8 == 311) {
                        KLn = ((i7 + i7) + i7) ^ 4358;
                        if ((IKW ^ 5596) != 0) {
                            while (true) {
                                i3 = IKW;
                                int i11 = i3 + 65;
                                if (i11 == 83) {
                                    break;
                                }
                                if (i11 == 236) {
                                    IKW = ((i3 + i3) ^ 1780) * 121;
                                } else if (i11 != 333) {
                                }
                                IKW = ((IKW >> 85) + i3) % 46;
                            }
                            while (true) {
                                IKW = ((IKW ^ 2698) + i3) >> 114;
                            }
                        }
                    }
                }
                i = (KLn % 90) % 125;
                KLn = i;
            }
            cfwAap = IiikXx.NXZzvb("yÏÅ\u009f\u0017s¼\u0081$øÝ$/", (i6 & 65535) ^ 10324);
            mnCNOU = IiikXx.uwTqVV("\u0016\u001b!\u0014F\u0000TªW\"ãr\u000eÝ\u0098ÓÀ.qZ\u0016·\u0010Áº+", (BehavioSecCollector.AnonymousClass1.pEzAPf & 65535) ^ 13015);
            return;
        }
        do {
            i4 = IKW;
            i5 = i4 + 117;
            if (i5 != 36) {
                if (i5 == 197) {
                    IKW = ((i4 % 56) ^ 2053) * 63;
                }
            }
            while (true) {
                IKW = b0.A(IKW, i4, i4, 6);
            }
        } while (i5 != 333);
        while (true) {
            IKW = b0.t(IKW, 15, 39, i4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0043, code lost:
    
        r0 = (com.behaviosec.android.LogBridge.IKW * 5494) + r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bnqdUG() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.behaviosec.android.LogBridge.bnqdUG():void");
    }

    public static void e(String str, String str2, Throwable th) {
        if (GDGUtd) {
            mGeGVl.kaQKZH(6, str, str2, th);
        }
    }

    public static void init(Context context) {
        mGeGVl = new LogBridge(context);
        RYhhTm = true;
        GDGUtd = true;
    }

    public static void w(String str, String str2) {
        int i;
        if (!RYhhTm) {
            return;
        }
        LogBridge logBridge = mGeGVl;
        if (KLn > 2319) {
            logBridge.kaQKZH(5, str, str2);
            return;
        }
        while (true) {
            i = KLn;
            int i2 = i + 26;
            if (i2 == 97) {
                KLn = i * 988;
            } else if (i2 == 168) {
                break;
            }
        }
        while (true) {
            KLn = (KLn + i) >> 56;
        }
    }

    public static void w(String str, Throwable th) {
        int i;
        if (!RYhhTm) {
            return;
        }
        LogBridge logBridge = mGeGVl;
        if ((IKW ^ 5596) == 0) {
            logBridge.kaQKZH(5, str, null, th);
            return;
        }
        while (true) {
            int i2 = IKW;
            int i3 = i2 + 26;
            if (i3 != 52) {
                if (i3 == 111) {
                    i = IKW ^ 5609;
                    IKW = i;
                } else if (i3 == 224) {
                    IKW = ((i2 % 114) ^ 3176) % 44;
                } else if (i3 == 383) {
                    i = (i2 * 123) ^ 1403;
                    IKW = i;
                }
            }
            IKW = ((IKW % 82) >> 89) * 13;
            i = IKW ^ 5609;
            IKW = i;
        }
    }

    private void kaQKZH(int i, String str, String str2, Throwable th) {
        if (IKW <= 5595) {
            while (true) {
                int i2 = IKW;
                int i3 = i2 + 13;
                if (i3 == 20) {
                    IKW = i2 ^ 2274;
                    break;
                } else if (i3 == 81) {
                    IKW = (i2 * 118) % 14;
                } else if (i3 == 85) {
                    while (true) {
                        IKW = (IKW % 125) * 66;
                    }
                }
            }
        }
        kaQKZH(i, str, str2, th, false);
    }

    private void kaQKZH(int i, String str, String str2) {
        kaQKZH(i, str, str2, null);
    }
}
