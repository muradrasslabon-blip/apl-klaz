package tnFwLsIKi;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.YBvUkc;
import java.util.HashSet;
import java.util.Set;
import tnFwLsIKi.AptETI;
import tnFwLsIKi.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
public class EEGcMQ {
    static String DhpXwv = null;
    private static String EeAgVp = null;
    static String JQJKak = null;
    public static int XBx = 3727;
    private static final Set<String> YmGcRu;
    private static final Object nWHPiI;
    static String ngMDCc = null;
    public static int rDr = 3685;
    private static String tDqeuU;

    static {
        MYn(false);
        tDqeuU = ngMDCc;
        EeAgVp = JQJKak;
        YmGcRu = new HashSet();
        nWHPiI = new Object();
    }

    private EEGcMQ() {
    }

    public static void MYn(boolean z) {
        DhpXwv = YBvUkc.TRcVXj("s©\u0088ayÁ\u0089ò{Áð[v)\u0005â\u0082#\u0093dI³YV\u0093+v\u0018h$:¼}Ç", ((AptETI.WATvjz.pshZuY >>> 16) & 65535) ^ 56637);
        JQJKak = YBvUkc.NXZzvb("\u0018\u0086\u00162ÙA\u0015?íM\u0098E\u0017ÃúPºþ\u009c", 0);
        ngMDCc = YBvUkc.uwTqVV("\u0012B\u0012\u0015ðTcîgEï\u0089Õ\u00958q\\\n\u0091\u001cÍ\u00ad\"Dy\u0014¢fæ", 24);
    }

    public static void RBkltN() {
        synchronized (nWHPiI) {
            YmGcRu.clear();
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void bVDRfE(java.lang.Exception r6) {
        /*
            boolean r0 = r6 instanceof java.lang.SecurityException
            if (r0 == 0) goto Lb1
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = tnFwLsIKi.EEGcMQ.JQJKak
            int r1 = tnFwLsIKi.EEGcMQ.rDr
            r2 = 85
            r3 = 3684(0xe64, float:5.162E-42)
            if (r1 > r3) goto L3a
        L12:
            int r6 = tnFwLsIKi.EEGcMQ.rDr
            int r0 = r6 + 104
            r1 = 30
            if (r0 == r1) goto L2b
            r3 = 44
            if (r0 == r3) goto L23
            r6 = 127(0x7f, float:1.78E-43)
            if (r0 == r6) goto L32
            goto L12
        L23:
            r6 = r6 ^ 4016(0xfb0, float:5.628E-42)
            int r6 = r6 >> 58
            int r6 = r6 % 50
        L29:
            tnFwLsIKi.EEGcMQ.rDr = r6
        L2b:
            int r6 = tnFwLsIKi.EEGcMQ.rDr
            int r6 = r6 >> r1
            int r6 = r6 % 93
            tnFwLsIKi.EEGcMQ.rDr = r6
        L32:
            int r6 = tnFwLsIKi.EEGcMQ.rDr
            r6 = r6 ^ 4488(0x1188, float:6.289E-42)
            int r6 = r6 >> 105
            int r6 = r6 * r2
            goto L29
        L3a:
            java.lang.String r0 = r0.intern()
            java.lang.String r1 = " "
            java.lang.String r1 = r1.intern()
            int r4 = tnFwLsIKi.EEGcMQ.XBx
            r5 = 3726(0xe8e, float:5.221E-42)
            if (r4 > r5) goto L90
            int r6 = tnFwLsIKi.EEGcMQ.rDr
            if (r6 > r3) goto L67
        L4e:
            int r6 = tnFwLsIKi.EEGcMQ.rDr
            int r0 = r6 + 39
            if (r0 == r2) goto L59
            r1 = 268(0x10c, float:3.76E-43)
            if (r0 == r1) goto L5f
            goto L4e
        L59:
            int r0 = r6 * 123
            int r0 = r0 % 4
            tnFwLsIKi.EEGcMQ.rDr = r0
        L5f:
            int r0 = tnFwLsIKi.EEGcMQ.rDr
            int r0 = r0 >> 2
            int r0 = r0 + r6
            tnFwLsIKi.EEGcMQ.rDr = r0
            goto L4e
        L67:
            int r6 = tnFwLsIKi.EEGcMQ.XBx
            int r0 = r6 + 26
            r1 = 81
            if (r0 == r1) goto L87
            r1 = 249(0xf9, float:3.49E-43)
            if (r0 == r1) goto L7e
            r1 = 446(0x1be, float:6.25E-43)
            if (r0 == r1) goto L78
            goto L67
        L78:
            int r0 = r6 * 56
            int r0 = r0 + r6
            tnFwLsIKi.EEGcMQ.XBx = r0
            goto L87
        L7e:
            int r6 = tnFwLsIKi.EEGcMQ.XBx
            int r6 = r6 % 60
            int r6 = r6 >> 9
            tnFwLsIKi.EEGcMQ.XBx = r6
            goto L7e
        L87:
            int r6 = tnFwLsIKi.EEGcMQ.XBx
            int r6 = r6 % 83
            int r6 = r6 % 32
            tnFwLsIKi.EEGcMQ.XBx = r6
            goto L87
        L90:
            r2 = 1
            java.lang.String r6 = tnFwLsIKi.QVfbML.RUmObC(r6, r0, r1, r2)
            int r0 = tnFwLsIKi.EEGcMQ.rDr
            r0 = r0 ^ 3685(0xe65, float:5.164E-42)
            if (r0 == 0) goto La8
        L9b:
            int r0 = tnFwLsIKi.EEGcMQ.rDr
            int r1 = r0 + 52
            r2 = 3
            if (r1 == r2) goto La3
            goto L9b
        La3:
            int r1 = r0 + r0
            int r1 = r1 + r0
            tnFwLsIKi.EEGcMQ.rDr = r1
        La8:
            boolean r0 = tnFwLsIKi.QVfbML.GRknAS(r6)
            if (r0 == 0) goto Lb1
            bVDRfE(r6)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.EEGcMQ.bVDRfE(java.lang.Exception):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        if ((tnFwLsIKi.EEGcMQ.rDr ^ 3685) != 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        r4 = tnFwLsIKi.EEGcMQ.XBx;
        r1 = r4 + 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r1 == 48) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r1 == 160) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (r1 == 203) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0088, code lost:
    
        if (r1 == 250) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008b, code lost:
    
        tnFwLsIKi.EEGcMQ.XBx = ((r4 ^ 5123) + r4) ^ 1712;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        r4 = r4 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
    
        if ((tnFwLsIKi.EEGcMQ.rDr ^ 3685) == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
    
        r4 = tnFwLsIKi.EEGcMQ.rDr + 117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        if (r4 == 57) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
    
        if (r4 == 87) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a7, code lost:
    
        tnFwLsIKi.EEGcMQ.rDr = (tnFwLsIKi.EEGcMQ.rDr >> 70) * 59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b0, code lost:
    
        tnFwLsIKi.EEGcMQ.rDr = (tnFwLsIKi.EEGcMQ.rDr % 2) ^ 2491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b9, code lost:
    
        tnFwLsIKi.EEGcMQ.XBx = (r4 >> com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) * 100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bf, code lost:
    
        tnFwLsIKi.EEGcMQ.XBx = ((tnFwLsIKi.EEGcMQ.XBx % 84) % 13) ^ 2501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
    
        if ((tnFwLsIKi.EEGcMQ.rDr ^ 3685) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cf, code lost:
    
        tnFwLsIKi.EEGcMQ.XBx = ((r4 ^ 5284) + r4) >> 85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00da, code lost:
    
        if ((tnFwLsIKi.EEGcMQ.rDr ^ 3685) == 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dc, code lost:
    
        r4 = tnFwLsIKi.EEGcMQ.rDr;
        r1 = r4 + 52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e0, code lost:
    
        if (r1 == 13) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e4, code lost:
    
        if (r1 == 139) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e7, code lost:
    
        tnFwLsIKi.EEGcMQ.rDr = (r4 ^ 3398) % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ee, code lost:
    
        tnFwLsIKi.EEGcMQ.rDr = (tnFwLsIKi.EEGcMQ.rDr % 13) ^ 4431;
     */
    /* JADX WARN: Path cross not found for [B:89:?, B:86:?], limit reached: 99 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x00e7 -> B:31:0x0076). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void tSztMM(java.util.Set<java.lang.String> r4) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.EEGcMQ.tSztMM(java.util.Set):void");
    }

    public static String tcKzqX() {
        String strIntern;
        synchronized (nWHPiI) {
            try {
                Set<String> set = YmGcRu;
                strIntern = set.isEmpty() ? "".intern() : set.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return strIntern;
    }

    public static void bVDRfE(Exception exc, String str) {
        IuCfVI.GmfgRN.mYeRWN(str, DhpXwv.intern(), exc.toString());
        bVDRfE(exc);
    }

    public static void bVDRfE(String str) {
        int i;
        if (str.indexOf(JQJKak.intern()) == 0) {
            str = str.substring(JQJKak.intern().length());
            if (XBx <= 3726) {
                do {
                    i = XBx;
                } while (i + 26 != 95);
                XBx = ((i + i) + i) ^ 4939;
            }
        } else if (str.indexOf(ngMDCc.intern()) == 0) {
            str = str.substring(ngMDCc.intern().length());
        }
        synchronized (nWHPiI) {
            YmGcRu.add("\"".intern() + str + "\"".intern());
        }
    }

    public static void bVDRfE(String str, String str2) {
        String strIntern = DhpXwv.intern();
        if ((rDr ^ 3685) != 0) {
            while (true) {
                int i = rDr;
                int i2 = i + 13;
                if (i2 != 2) {
                    if (i2 == 17) {
                        rDr = ((i * 10) + i) >> 100;
                        break;
                    } else if (i2 == 198) {
                        rDr = (i ^ 2560) >> 54;
                        break;
                    } else if (i2 == 226) {
                        rDr = ((i >> FacebookMediationAdapter.ERROR_NULL_CONTEXT) ^ 4393) >> 16;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                rDr = ((rDr % 30) * 14) ^ 1200;
            }
        }
        IuCfVI.GmfgRN.mYeRWN(str2, strIntern, str);
        bVDRfE(str);
    }
}
