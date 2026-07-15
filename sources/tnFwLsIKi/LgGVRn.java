package tnFwLsIKi;

import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.NativeGathererHelper;
import com.lexisnexisrisk.threatmetrix.YBvUkc;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.bouncycastle.pqc.crypto.util.a;
import tnFwLsIKi.AptETI;
import tnFwLsIKi.GQrwxA;
import tnFwLsIKi.KtMYPO;

/* JADX INFO: loaded from: classes5.dex */
public class LgGVRn {
    static String DBKzBG = null;
    static String EripIB = null;
    public static int HMn = 8602;
    private static String RRJlrU = null;
    static String RcdvdE = null;
    static String bcrCSt = null;
    static String bxRmbN = null;
    static String cNveOv = null;
    private static String czkWlZ = null;
    public static int hvY = 8784;
    private static String mhfEnr;
    static String tdnfrP;
    private boolean DtaKGr;
    boolean JPxTrE;
    private final NativeGathererHelper YIRcOn;
    private final Lock tIiPbt;

    public static class CCPJfE {
        private static final LgGVRn ktKuwN = new LgGVRn(null);

        private CCPJfE() {
        }
    }

    public class WATvjz implements FilenameFilter {
        public static int YUS = 9410;
        public static int zCn = 6973;
        /* synthetic */ String EghkYz;

        public WATvjz(String str) {
            if ((YUS ^ 9410) == 0) {
                this.EghkYz = str;
            } else {
                while (YUS + 13 != 12) {
                }
                while (true) {
                    YUS = b0.m(YUS, 9, 22, FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD);
                }
            }
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.contains(this.EghkYz);
        }
    }

    static {
        int i;
        int i2;
        PCq(false);
        int i3 = hvY;
        if (i3 <= 8783) {
            do {
                i2 = hvY;
            } while (i2 + 26 != 42);
            while (true) {
                hvY = (hvY + i2) >> 90;
            }
        } else {
            RRJlrU = bxRmbN;
            String str = bcrCSt;
            if (i3 > 8783) {
                czkWlZ = str;
                mhfEnr = IuCfVI.RLBXJd(LgGVRn.class);
                return;
            }
            while (true) {
                i = hvY;
                int i4 = i + 13;
                if (i4 != 42) {
                    if (i4 == 100) {
                        hvY = ((hvY + i) * 58) >> 118;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                hvY = (hvY % 117) % 49;
                hvY = ((hvY + i) * 58) >> 118;
            }
        }
    }

    private LgGVRn() {
        this.JPxTrE = false;
        this.tIiPbt = new ReentrantLock();
        this.DtaKGr = false;
        this.YIRcOn = new NativeGathererHelper();
    }

    public static KtMYPO.QeEBEs[] DZxKak() {
        try {
            if (tSidvx().mrhEri()) {
                return (KtMYPO.QeEBEs[]) tSidvx().kHfcsX().getAddresses(KtMYPO.QeEBEs.class);
            }
            return null;
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public static void PCq(boolean z) {
        RcdvdE = YBvUkc.xXYjpf("\nÎìB\u000bJ\\INÒ\u0082", FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS);
        bxRmbN = YBvUkc.TRcVXj("U\u0010\u008fí\u009aó\u008aþ\fmFæ", (AptETI.WATvjz.VhvPhR & 65535) ^ 26786);
        bcrCSt = YBvUkc.NXZzvb("\u0019°\b\u001d/Ä\u0019 \u000b\u0094ç2d½aE]lï<{³]|\u0011Ü²$NÊNV\u0004\u0096ý", 216);
        DBKzBG = YBvUkc.uwTqVV("0e4 \u008b\u008eéú\u0018%,\u0084W0", (AptETI.WATvjz.viPzNA & 65535) ^ 31995);
        tdnfrP = YBvUkc.xXYjpf(")Jx\u009fÎzà3\u008e\u008f}\u0095\u000bÛ4±\u00813+9[êî'¿§§w", 122);
        EripIB = YBvUkc.TRcVXj("è·@\u0085å\u000e\u009fTÝP»\u0084\u007f8Ñ\u0080ñ.", ((AptETI.WATvjz.NTbXde >>> 16) & 65535) ^ 39505);
        cNveOv = YBvUkc.NXZzvb("6A´9H³áËÌ\u0017Ê\u001dt½", 251);
    }

    public static LgGVRn tSidvx() {
        return CCPJfE.ktKuwN;
    }

    public LUPjjG DIqtOd() {
        int selinuxMode;
        LUPjjG lUPjjG = null;
        try {
            if (this.JPxTrE && ((selinuxMode = this.YIRcOn.getSelinuxMode()) >= 0 || selinuxMode <= 4)) {
                lUPjjG = LUPjjG.values()[selinuxMode];
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        if (!Thread.interrupted()) {
            return lUPjjG;
        }
        IuCfVI.DKQBqR(mhfEnr, bcrCSt.intern());
        throw new InterruptedException();
    }

    public List<String> DLXqYf(String str) {
        String[] fontList;
        List<String> listAsList = null;
        try {
            if (this.JPxTrE && str != null && (fontList = this.YIRcOn.getFontList(str)) != null) {
                listAsList = Arrays.asList(fontList);
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        if (!Thread.interrupted()) {
            return listAsList;
        }
        IuCfVI.DKQBqR(mhfEnr, bcrCSt.intern());
        throw new InterruptedException();
    }

    public String DfFqTs(String str) {
        try {
            if (!this.JPxTrE || str == null) {
                return null;
            }
            return this.YIRcOn.md5(str);
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public String[] EUJTfP(String[] strArr) {
        String[] strArrCheckURLs = null;
        try {
            IuCfVI.DKQBqR(mhfEnr, (this.JPxTrE ? RcdvdE : cNveOv).intern());
            if (this.JPxTrE && strArr != null) {
                strArrCheckURLs = this.YIRcOn.checkURLs(strArr);
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        if (!Thread.interrupted()) {
            return strArrCheckURLs;
        }
        IuCfVI.DKQBqR(mhfEnr, bcrCSt.intern());
        throw new InterruptedException();
    }

    public String EdONq(byte[] bArr) {
        try {
            if (!this.JPxTrE || bArr == null || bArr.length <= 0) {
                return null;
            }
            return this.YIRcOn.sha1Base32Encode(bArr);
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public String EhSRNY(int i) {
        try {
            if (!this.JPxTrE || i <= 0) {
                return null;
            }
            return this.YIRcOn.getRandomString(i);
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public String EwtDZG(byte[] bArr) {
        try {
            if (!this.JPxTrE || bArr == null) {
                return null;
            }
            return this.YIRcOn.sha1HexEncode(bArr);
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public void GgKOen(int i) {
        try {
            if (this.JPxTrE) {
                this.YIRcOn.setInfoLogging(i);
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        r3 = tnFwLsIKi.LgGVRn.HMn;
        r4 = r3 + 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r4 == 22) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        if (r4 == 188) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r4 == 317) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = (r3 * com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) >> 89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        if ((tnFwLsIKi.LgGVRn.hvY ^ 8784) == 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        r3 = tnFwLsIKi.LgGVRn.hvY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if ((r3 + 39) == 21) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = ((r3 + r3) + r3) ^ 4376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = ((r3 + r3) ^ 4170) * 63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = ((tnFwLsIKi.LgGVRn.HMn + r3) >> 71) + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        if (tnFwLsIKi.LgGVRn.hvY > 8783) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r4 = tnFwLsIKi.LgGVRn.hvY;
        r0 = r4 + 52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r0 == 63) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r0 == 212) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = ((r4 + r4) * 59) >> com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = ((r4 ^ 2097) + r4) >> 35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if ((tnFwLsIKi.LgGVRn.hvY ^ 8784) != 0) goto L51;
     */
    /* JADX WARN: Path cross not found for [B:51:?, B:49:?], limit reached: 58 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0040 -> B:11:0x0018). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long JtHawf(int r4) {
        /*
            r3 = this;
            boolean r0 = r3.JPxTrE     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto Lb
            com.lexisnexisrisk.threatmetrix.NativeGathererHelper r3 = r3.YIRcOn     // Catch: java.lang.Throwable -> L78
            long r3 = r3.getTamperCode(r4)     // Catch: java.lang.Throwable -> L78
            return r3
        Lb:
            int r3 = tnFwLsIKi.LgGVRn.HMn
            r3 = r3 ^ 8602(0x219a, float:1.2054E-41)
            if (r3 == 0) goto L80
            int r3 = tnFwLsIKi.LgGVRn.hvY
            r3 = r3 ^ 8784(0x2250, float:1.2309E-41)
            if (r3 == 0) goto L18
            goto L37
        L18:
            int r3 = tnFwLsIKi.LgGVRn.HMn
            int r4 = r3 + 26
            r0 = 22
            r1 = 63
            if (r4 == r0) goto L4f
            r0 = 188(0xbc, float:2.63E-43)
            if (r4 == r0) goto L48
            r0 = 317(0x13d, float:4.44E-43)
            if (r4 == r0) goto L2b
            goto L18
        L2b:
            int r3 = r3 * 109
            int r3 = r3 >> 89
            tnFwLsIKi.LgGVRn.HMn = r3
            int r3 = tnFwLsIKi.LgGVRn.hvY
            r3 = r3 ^ 8784(0x2250, float:1.2309E-41)
            if (r3 == 0) goto L18
        L37:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r4 = r3 + 39
            r0 = 21
            if (r4 == r0) goto L40
            goto L37
        L40:
            int r4 = r3 + r3
            int r4 = r4 + r3
            r3 = r4 ^ 4376(0x1118, float:6.132E-42)
            tnFwLsIKi.LgGVRn.hvY = r3
            goto L18
        L48:
            int r3 = r3 + r3
            r3 = r3 ^ 4170(0x104a, float:5.843E-42)
            int r3 = r3 * r1
            tnFwLsIKi.LgGVRn.HMn = r3
            goto L18
        L4f:
            int r4 = tnFwLsIKi.LgGVRn.HMn
            int r4 = r4 + r3
            int r4 = r4 >> 71
            int r4 = r4 + r3
            tnFwLsIKi.LgGVRn.HMn = r4
            int r4 = tnFwLsIKi.LgGVRn.hvY
            r0 = 8783(0x224f, float:1.2308E-41)
            if (r4 > r0) goto L4f
        L5d:
            int r4 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r4 + 52
            if (r0 == r1) goto L70
            r2 = 212(0xd4, float:2.97E-43)
            if (r0 == r2) goto L68
            goto L5d
        L68:
            int r4 = r4 + r4
            int r4 = r4 * 59
            int r4 = r4 >> 103
            tnFwLsIKi.LgGVRn.hvY = r4
            goto L5d
        L70:
            r0 = r4 ^ 2097(0x831, float:2.939E-42)
            int r0 = r0 + r4
            int r4 = r0 >> 35
            tnFwLsIKi.LgGVRn.hvY = r4
            goto L4f
        L78:
            r3 = move-exception
            java.lang.String r4 = tnFwLsIKi.LgGVRn.mhfEnr
            java.lang.String r0 = tnFwLsIKi.LgGVRn.bxRmbN
            org.bouncycastle.pqc.crypto.util.a.f(r0, r4, r3, r3)
        L80:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.LgGVRn.JtHawf(int):long");
    }

    public String JuHjHt(String str, String str2) {
        try {
            if (this.JPxTrE && QVfbML.GRknAS(str2) && QVfbML.GRknAS(str)) {
                return this.YIRcOn.xor(str, str2);
            }
            return null;
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public String RfwMUO(byte[] bArr) {
        try {
            if (!this.JPxTrE || bArr == null) {
                return null;
            }
            return this.YIRcOn.sha256HexEncode(bArr);
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public String RtXCmK(WGDMRJ wgdmrj) {
        try {
            if (this.JPxTrE && GQrwxA.UzJNCD.UJQHEh.cNchBs < GQrwxA.UzJNCD.MXTDuA.ctLBBT) {
                return this.YIRcOn.getConnections(wgdmrj.GIRFXE);
            }
            if (hvY > 8783) {
                return null;
            }
            while (true) {
                int i = hvY;
                int i2 = i + 26;
                if (i2 == 41) {
                    hvY = (i * 38) % 27;
                } else if (i2 != 134) {
                    if (i2 == 313) {
                        hvY = (hvY % 77) + i;
                    }
                }
                hvY = (hvY >> 66) % 40;
                hvY = (hvY % 77) + i;
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public String RwODwe(String str, QVxTIG qVxTIG) throws InterruptedException {
        String strHashFile = null;
        try {
            if (this.JPxTrE && QVfbML.GRknAS(str)) {
                strHashFile = this.YIRcOn.hashFile(str, qVxTIG.JPGTRO);
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        if (!Thread.interrupted()) {
            return strHashFile;
        }
        IuCfVI.DKQBqR(mhfEnr, bcrCSt.intern());
        throw new InterruptedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        r2 = tnFwLsIKi.LgGVRn.HMn;
        r0 = r2 + 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r0 == 80) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
    
        if (r0 == 249) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (r0 == 255) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r0 == 443) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002e, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = (r2 ^ 2458) % 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        if ((tnFwLsIKi.LgGVRn.hvY ^ 8784) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003b, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = (r2 + r2) ^ 2498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if ((tnFwLsIKi.LgGVRn.hvY ^ 8784) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r2 = tnFwLsIKi.LgGVRn.hvY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if ((r2 + 65) == 50) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = ((r2 % 98) * 51) >> 62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = (tnFwLsIKi.LgGVRn.HMn >> 77) * 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        if ((tnFwLsIKi.LgGVRn.hvY ^ 8784) == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        r2 = tnFwLsIKi.LgGVRn.hvY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if ((r2 + 78) == 79) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = (tnFwLsIKi.LgGVRn.hvY ^ 1385) + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        tnFwLsIKi.LgGVRn.HMn = ((tnFwLsIKi.LgGVRn.HMn >> 75) ^ 5282) * 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (tnFwLsIKi.LgGVRn.hvY > 8783) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        r2 = tnFwLsIKi.LgGVRn.hvY;
        r0 = r2 + 39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        if (r0 == 40) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        if (r0 == 112) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = (r2 >> 58) ^ 5152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = (tnFwLsIKi.LgGVRn.hvY + r2) >> 54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if ((tnFwLsIKi.LgGVRn.hvY ^ 8784) != 0) goto L64;
     */
    /* JADX WARN: Path cross not found for [B:64:?, B:61:?], limit reached: 69 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0094 -> B:11:0x0019). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int RzAqZC() {
        /*
            r2 = this;
            boolean r0 = r2.JPxTrE     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto Lb
            com.lexisnexisrisk.threatmetrix.NativeGathererHelper r2 = r2.YIRcOn     // Catch: java.lang.Throwable -> La4
            int r2 = r2.getCpuCores()     // Catch: java.lang.Throwable -> La4
            return r2
        Lb:
            int r2 = tnFwLsIKi.LgGVRn.HMn
            r0 = 8601(0x2199, float:1.2053E-41)
            if (r2 > r0) goto Lac
            int r2 = tnFwLsIKi.LgGVRn.hvY
            r2 = r2 ^ 8784(0x2250, float:1.2309E-41)
            if (r2 == 0) goto L19
            goto L87
        L19:
            int r2 = tnFwLsIKi.LgGVRn.HMn
            int r0 = r2 + 26
            r1 = 80
            if (r0 == r1) goto L3b
            r1 = 249(0xf9, float:3.49E-43)
            if (r0 == r1) goto L58
            r1 = 255(0xff, float:3.57E-43)
            if (r0 == r1) goto L77
            r1 = 443(0x1bb, float:6.21E-43)
            if (r0 == r1) goto L2e
            goto L19
        L2e:
            r2 = r2 ^ 2458(0x99a, float:3.444E-42)
            int r2 = r2 % 31
            tnFwLsIKi.LgGVRn.HMn = r2
            int r2 = tnFwLsIKi.LgGVRn.hvY
            r2 = r2 ^ 8784(0x2250, float:1.2309E-41)
            if (r2 == 0) goto L58
            goto L46
        L3b:
            int r2 = r2 + r2
            r2 = r2 ^ 2498(0x9c2, float:3.5E-42)
            tnFwLsIKi.LgGVRn.HMn = r2
            int r2 = tnFwLsIKi.LgGVRn.hvY
            r2 = r2 ^ 8784(0x2250, float:1.2309E-41)
            if (r2 == 0) goto L58
        L46:
            int r2 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r2 + 65
            r1 = 50
            if (r0 == r1) goto L4f
            goto L46
        L4f:
            int r2 = r2 % 98
            int r2 = r2 * 51
            int r2 = r2 >> 62
            tnFwLsIKi.LgGVRn.hvY = r2
            goto L46
        L58:
            int r2 = tnFwLsIKi.LgGVRn.HMn
            int r2 = r2 >> 77
            int r2 = r2 * 16
            tnFwLsIKi.LgGVRn.HMn = r2
            int r2 = tnFwLsIKi.LgGVRn.hvY
            r2 = r2 ^ 8784(0x2250, float:1.2309E-41)
            if (r2 == 0) goto L77
        L66:
            int r2 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r2 + 78
            r1 = 79
            if (r0 == r1) goto L6f
            goto L66
        L6f:
            int r0 = tnFwLsIKi.LgGVRn.hvY
            r0 = r0 ^ 1385(0x569, float:1.941E-42)
            int r0 = r0 + r2
            tnFwLsIKi.LgGVRn.hvY = r0
            goto L6f
        L77:
            int r2 = tnFwLsIKi.LgGVRn.HMn
            int r2 = r2 >> 75
            r2 = r2 ^ 5282(0x14a2, float:7.402E-42)
            int r2 = r2 * 7
            tnFwLsIKi.LgGVRn.HMn = r2
            int r2 = tnFwLsIKi.LgGVRn.hvY
            r0 = 8783(0x224f, float:1.2308E-41)
            if (r2 > r0) goto L19
        L87:
            int r2 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r2 + 39
            r1 = 40
            if (r0 == r1) goto L9c
            r1 = 112(0x70, float:1.57E-43)
            if (r0 == r1) goto L94
            goto L87
        L94:
            int r2 = r2 >> 58
            r2 = r2 ^ 5152(0x1420, float:7.22E-42)
            tnFwLsIKi.LgGVRn.hvY = r2
            goto L19
        L9c:
            int r0 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r0 + r2
            int r0 = r0 >> 54
            tnFwLsIKi.LgGVRn.hvY = r0
            goto L9c
        La4:
            r2 = move-exception
            java.lang.String r0 = tnFwLsIKi.LgGVRn.mhfEnr
            java.lang.String r1 = tnFwLsIKi.LgGVRn.bxRmbN
            org.bouncycastle.pqc.crypto.util.a.f(r1, r0, r2, r2)
        Lac:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.LgGVRn.RzAqZC():int");
    }

    public String YMXMYv() {
        int i;
        int i2;
        try {
            if (this.JPxTrE) {
                return this.YIRcOn.getBinaryArch();
            }
            if (HMn > 8601) {
                return null;
            }
            while (true) {
                i = HMn;
                int i3 = i + 26;
                if (i3 == 33) {
                    break;
                }
                if (i3 == 111) {
                    HMn = (i % 121) * 84;
                    if (hvY <= 8783) {
                        while (true) {
                            int i4 = hvY;
                            int i5 = i4 + 78;
                            if (i5 == 6) {
                                i2 = ((i4 * 24) % 10) >> 123;
                            } else if (i5 == 144) {
                                i2 = (i4 >> 29) * 86;
                            }
                            hvY = i2;
                        }
                    }
                } else if (i3 == 127) {
                    break;
                }
            }
            HMn = ((HMn >> FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) + i;
            do {
                HMn = ((HMn % 1) ^ 4635) * 7;
            } while ((hvY ^ 8784) == 0);
            while (hvY + 52 != 59) {
            }
            while (true) {
                hvY = ((hvY >> 19) * 68) >> FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x00b1, code lost:
    
        r3 = (tnFwLsIKi.LgGVRn.hvY * 71) ^ 2133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean YSNrWX(java.lang.String r4, boolean r5, boolean r6) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.LgGVRn.YSNrWX(java.lang.String, boolean, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x002c, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = ((tnFwLsIKi.LgGVRn.hvY * 42) + r1) ^ 3809;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bjSfrL() {
        /*
            r3 = this;
            boolean r0 = r3.JPxTrE
            if (r0 == 0) goto L43
            com.lexisnexisrisk.threatmetrix.NativeGathererHelper r0 = r3.YIRcOn
            int r1 = tnFwLsIKi.LgGVRn.hvY
            r2 = 8783(0x224f, float:1.2308E-41)
            if (r1 > r2) goto L40
        Lc:
            int r1 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r1 + 26
            r0 = 48
            if (r3 == r0) goto L38
            r0 = 64
            if (r3 == r0) goto L2f
            r0 = 67
            if (r3 == r0) goto L28
            r0 = 256(0x100, float:3.59E-43)
            if (r3 == r0) goto L21
            goto Lc
        L21:
            int r3 = r1 * 7
            r3 = r3 ^ 3083(0xc0b, float:4.32E-42)
        L25:
            tnFwLsIKi.LgGVRn.hvY = r3
            goto L2f
        L28:
            int r3 = r1 % 86
            int r3 = r3 >> 16
        L2c:
            tnFwLsIKi.LgGVRn.hvY = r3
            goto L38
        L2f:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            r0 = 28
            int r3 = androidx.camera.camera2.adapter.b0.p(r3, r1, r1, r0)
            goto L25
        L38:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r3 * 42
            int r3 = r3 + r1
            r3 = r3 ^ 3809(0xee1, float:5.338E-42)
            goto L2c
        L40:
            r0.finit()
        L43:
            r0 = 0
            r3.JPxTrE = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.LgGVRn.bjSfrL():void");
    }

    public String bptLUU(String str) {
        boolean z;
        int i;
        int i2;
        int i3;
        try {
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        int iJniDetectedDebugStatus = this.JPxTrE ? this.YIRcOn.jniDetectedDebugStatus(str) : -1;
        if (-1 != iJniDetectedDebugStatus) {
            if (iJniDetectedDebugStatus > 0) {
                if ((HMn ^ 8602) != 0) {
                    while (true) {
                        i = HMn;
                        int i4 = i + 78;
                        if (i4 == 52) {
                            HMn = (i % 102) * 16;
                            break;
                        }
                        if (i4 == 146) {
                            HMn = (i % 77) * 4648;
                            if ((hvY ^ 8784) != 0) {
                                do {
                                    i2 = hvY;
                                } while (i2 + 91 != 89);
                                hvY = (i2 >> 21) + i2;
                            }
                        } else if (i4 == 151) {
                            break;
                        }
                    }
                    HMn = (HMn + i) ^ 1182;
                }
                z = true;
            } else {
                z = false;
            }
            return String.valueOf(z);
        }
        String strIntern = "".intern();
        if (HMn > 8601) {
            return strIntern;
        }
        if ((hvY ^ 8784) != 0) {
            while (true) {
                int i5 = hvY;
                int i6 = i5 + 65;
                if (i6 == 38) {
                    hvY = b0.z(i5, 40, i5, i5);
                } else if (i6 == 102) {
                    while (true) {
                        hvY ^= 4570;
                    }
                } else if (i6 == 281) {
                    while (true) {
                        hvY = (hvY ^ 3390) * 68;
                    }
                }
            }
        } else {
            while (true) {
                i3 = HMn;
                int i7 = i3 + 52;
                if (i7 == 8) {
                    HMn = (i3 + i3) % 60;
                } else if (i7 == 39) {
                    break;
                }
            }
            while (true) {
                HMn = (HMn % 89) + i3;
            }
        }
    }

    public String bulLrZ(String str) {
        int i;
        int i2;
        try {
            if (this.JPxTrE) {
                return this.YIRcOn.getTextSectionHash(str);
            }
            if ((HMn ^ 8602) != 0) {
                if ((hvY ^ 8784) != 0) {
                    do {
                        i2 = hvY;
                    } while (i2 + 39 != 30);
                    hvY = i2 + i2 + i2;
                }
                do {
                    i = HMn;
                } while (i + 26 != 56);
                HMn = (i + i) % 46;
                if (hvY <= 8783) {
                    while (true) {
                        int i3 = hvY;
                        if (i3 + 26 == 4) {
                            hvY = (i3 ^ 4082) >> 94;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        return "".intern();
    }

    public String[] bwaUVP() throws InterruptedException {
        String[] networkInfo = null;
        try {
            if (this.JPxTrE && GQrwxA.UzJNCD.UJQHEh.cNchBs < GQrwxA.UzJNCD.MXTDuA.ctLBBT) {
                networkInfo = this.YIRcOn.getNetworkInfo();
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
        }
        if (!Thread.interrupted()) {
            return networkInfo;
        }
        IuCfVI.DKQBqR(mhfEnr, bcrCSt.intern());
        throw new InterruptedException();
    }

    public String cDvQkA(String str) {
        try {
            if (!this.JPxTrE || str == null) {
                return null;
            }
            return this.YIRcOn.urlEncode(str);
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public boolean cPthtr() {
        return this.DtaKGr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
    
        tnFwLsIKi.LgGVRn.hvY = (tnFwLsIKi.LgGVRn.hvY % 97) * 102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int cTpFzz() {
        /*
            r3 = this;
            boolean r0 = r3.JPxTrE     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto Lb
            com.lexisnexisrisk.threatmetrix.NativeGathererHelper r3 = r3.YIRcOn     // Catch: java.lang.Throwable -> Lb8
            int r3 = r3.waitUntilCancelled()     // Catch: java.lang.Throwable -> Lb8
            return r3
        Lb:
            int r3 = tnFwLsIKi.LgGVRn.HMn
            r0 = 8601(0x2199, float:1.2053E-41)
            if (r3 > r0) goto Lc0
            int r3 = tnFwLsIKi.LgGVRn.hvY
            r3 = r3 ^ 8784(0x2250, float:1.2309E-41)
            r0 = 53
            if (r3 == 0) goto L46
        L19:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r1 = r3 + 39
            r2 = 10
            if (r1 == r2) goto L40
            if (r1 == r0) goto L33
            r2 = 135(0x87, float:1.89E-43)
            if (r1 == r2) goto L2c
            r3 = 251(0xfb, float:3.52E-43)
            if (r1 == r3) goto L39
            goto L19
        L2c:
            int r0 = r3 >> 52
            r0 = r0 ^ 210(0xd2, float:2.94E-43)
        L30:
            tnFwLsIKi.LgGVRn.hvY = r0
            goto L40
        L33:
            int r3 = r3 * 103
            r3 = r3 ^ 3953(0xf71, float:5.54E-42)
        L37:
            tnFwLsIKi.LgGVRn.hvY = r3
        L39:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r3 % 97
            int r3 = r3 * 102
            goto L37
        L40:
            int r0 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r0 >> 13
            int r0 = r0 + r3
            goto L30
        L46:
            int r3 = tnFwLsIKi.LgGVRn.HMn
            int r1 = r3 + 26
            r2 = 27
            if (r1 == r2) goto L64
            r2 = 132(0x84, float:1.85E-43)
            if (r1 == r2) goto L5b
            r2 = 170(0xaa, float:2.38E-43)
            if (r1 == r2) goto L9b
            r2 = 236(0xec, float:3.31E-43)
            if (r1 == r2) goto L8d
            goto L46
        L5b:
            int r1 = r3 % 121
            int r1 = r1 >> 93
            int r1 = r1 * 116
            tnFwLsIKi.LgGVRn.HMn = r1
            goto L8d
        L64:
            int r1 = r3 + r3
            r1 = r1 ^ 3364(0xd24, float:4.714E-42)
            int r1 = r1 + r3
            tnFwLsIKi.LgGVRn.HMn = r1
            int r1 = tnFwLsIKi.LgGVRn.hvY
            r1 = r1 ^ 8784(0x2250, float:1.2309E-41)
            if (r1 == 0) goto L8d
        L71:
            int r1 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r1 + 91
            r0 = 95
            if (r3 == r0) goto L7e
            r0 = 143(0x8f, float:2.0E-43)
            if (r3 == r0) goto L85
            goto L71
        L7e:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r3 + r1
            int r3 = r3 % 43
            tnFwLsIKi.LgGVRn.hvY = r3
        L85:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r3 % 70
            int r3 = r3 + r1
            tnFwLsIKi.LgGVRn.hvY = r3
            goto L7e
        L8d:
            int r1 = tnFwLsIKi.LgGVRn.HMn
            int r1 = r1 >> 109
            int r1 = r1 * r0
            tnFwLsIKi.LgGVRn.HMn = r1
            int r0 = tnFwLsIKi.LgGVRn.hvY
            r1 = 8783(0x224f, float:1.2308E-41)
            if (r0 > r1) goto L9b
            goto Laa
        L9b:
            int r0 = tnFwLsIKi.LgGVRn.HMn
            int r0 = r0 % 126
            int r0 = r0 + r3
            r0 = r0 ^ 2863(0xb2f, float:4.012E-42)
            tnFwLsIKi.LgGVRn.HMn = r0
            int r0 = tnFwLsIKi.LgGVRn.hvY
            r0 = r0 ^ 8784(0x2250, float:1.2309E-41)
            if (r0 == 0) goto L9b
        Laa:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r3 + 78
            r1 = 74
            if (r0 == r1) goto Lb3
            goto Laa
        Lb3:
            r3 = r3 ^ 6106(0x17da, float:8.556E-42)
            tnFwLsIKi.LgGVRn.hvY = r3
            goto Laa
        Lb8:
            r3 = move-exception
            java.lang.String r0 = tnFwLsIKi.LgGVRn.mhfEnr
            java.lang.String r1 = tnFwLsIKi.LgGVRn.bxRmbN
            org.bouncycastle.pqc.crypto.util.a.f(r1, r0, r3, r3)
        Lc0:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.LgGVRn.cTpFzz():int");
    }

    public NativeGathererHelper kHfcsX() {
        return this.YIRcOn;
    }

    public String mdDXlJ(String str) {
        int i;
        int i2;
        try {
            if (this.JPxTrE) {
                return this.YIRcOn.validatePackage(str);
            }
            if ((HMn ^ 8602) == 0) {
                return null;
            }
            if ((hvY ^ 8784) != 0) {
                do {
                    i2 = hvY;
                } while (i2 + 39 != 36);
                hvY = ((i2 >> 55) ^ 4731) + i2;
            }
            do {
                i = HMn;
            } while (i + 26 != 47);
            while (true) {
                HMn = (HMn + i) * 32;
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return null;
        }
    }

    public boolean mrhEri() {
        return this.JPxTrE;
    }

    public long pfevS(String str, boolean z) {
        int i;
        try {
            if (this.JPxTrE) {
                return this.YIRcOn.getAppTime(str, z);
            }
            if (hvY > 8783) {
                return 0L;
            }
            while (true) {
                i = hvY;
                int i2 = i + 26;
                if (i2 == 54) {
                    break;
                }
                if (i2 == 171) {
                    hvY = ((i ^ 5199) >> 73) * 94;
                }
            }
            while (true) {
                hvY = b0.s(hvY, i, 12, i);
            }
        } catch (Throwable th) {
            a.f(bxRmbN, mhfEnr, th, th);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[LOOP:3: B:29:0x0062->B:63:0x0062, LOOP_START] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x004b -> B:27:0x0052). Please report as a decompilation issue!!! */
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
    public int tvtAmz() {
        /*
            r3 = this;
            boolean r0 = r3.JPxTrE     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto Lb
            com.lexisnexisrisk.threatmetrix.NativeGathererHelper r3 = r3.YIRcOn     // Catch: java.lang.Throwable -> La0
            int r3 = r3.cancel()     // Catch: java.lang.Throwable -> La0
            return r3
        Lb:
            int r3 = tnFwLsIKi.LgGVRn.HMn
            r0 = 8601(0x2199, float:1.2053E-41)
            if (r3 > r0) goto La8
            int r3 = tnFwLsIKi.LgGVRn.hvY
            r0 = 8783(0x224f, float:1.2308E-41)
            if (r3 > r0) goto L36
        L17:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r3 + 39
            r1 = 70
            if (r0 == r1) goto L2c
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 == r1) goto L24
            goto L17
        L24:
            int r0 = r3 * 25
            r0 = r0 ^ 1823(0x71f, float:2.555E-42)
            int r0 = r0 + r3
            tnFwLsIKi.LgGVRn.hvY = r0
            goto L36
        L2c:
            int r0 = tnFwLsIKi.LgGVRn.hvY
            int r0 = r0 * 7
            int r0 = r0 + r3
            int r0 = r0 >> 78
            tnFwLsIKi.LgGVRn.hvY = r0
            goto L2c
        L36:
            int r3 = tnFwLsIKi.LgGVRn.HMn
            int r0 = r3 + 26
            r1 = 48
            if (r0 == r1) goto L8c
            r1 = 161(0xa1, float:2.26E-43)
            if (r0 == r1) goto L4b
            r1 = 337(0x151, float:4.72E-43)
            if (r0 == r1) goto L52
            r1 = 340(0x154, float:4.76E-43)
            if (r0 == r1) goto L96
            goto L36
        L4b:
            int r0 = tnFwLsIKi.LgGVRn.HMn
            int r0 = r0 >> 50
            int r0 = r0 + r3
            tnFwLsIKi.LgGVRn.HMn = r0
        L52:
            int r0 = tnFwLsIKi.LgGVRn.HMn
            r1 = 85
            int r0 = androidx.camera.camera2.adapter.b0.y(r0, r3, r1, r3)
            tnFwLsIKi.LgGVRn.HMn = r0
            int r0 = tnFwLsIKi.LgGVRn.hvY
            r0 = r0 ^ 8784(0x2250, float:1.2309E-41)
            if (r0 == 0) goto L4b
        L62:
            int r0 = tnFwLsIKi.LgGVRn.hvY
            int r1 = r0 + 65
            r2 = 36
            if (r1 == r2) goto L83
            r2 = 164(0xa4, float:2.3E-43)
            if (r1 == r2) goto L7b
            r2 = 228(0xe4, float:3.2E-43)
            if (r1 == r2) goto L73
            goto L62
        L73:
            int r3 = tnFwLsIKi.LgGVRn.hvY
            int r3 = r3 * 3658
            int r3 = r3 + r0
            tnFwLsIKi.LgGVRn.hvY = r3
            goto L73
        L7b:
            r1 = r0 ^ 4547(0x11c3, float:6.372E-42)
            int r1 = r1 * 54
            int r1 = r1 + r0
            tnFwLsIKi.LgGVRn.hvY = r1
            goto L4b
        L83:
            int r0 = r0 % 83
            r0 = r0 ^ 1030(0x406, float:1.443E-42)
            int r0 = r0 % 9
            tnFwLsIKi.LgGVRn.hvY = r0
            goto L62
        L8c:
            r0 = 102(0x66, float:1.43E-43)
            r1 = 108(0x6c, float:1.51E-43)
            int r0 = androidx.camera.camera2.adapter.b0.i(r3, r3, r0, r1)
            tnFwLsIKi.LgGVRn.HMn = r0
        L96:
            int r0 = tnFwLsIKi.LgGVRn.HMn
            int r0 = r0 + r3
            r3 = r0 ^ 2747(0xabb, float:3.85E-42)
            int r3 = r3 % 14
            tnFwLsIKi.LgGVRn.HMn = r3
            goto L36
        La0:
            r3 = move-exception
            java.lang.String r0 = tnFwLsIKi.LgGVRn.mhfEnr
            java.lang.String r1 = tnFwLsIKi.LgGVRn.bxRmbN
            org.bouncycastle.pqc.crypto.util.a.f(r1, r0, r3, r3)
        La8:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tnFwLsIKi.LgGVRn.tvtAmz():int");
    }

    public /* synthetic */ LgGVRn(WATvjz wATvjz) {
        this();
    }

    public boolean YSNrWX(WGDMRJ wgdmrj, String str, boolean z, boolean z2) {
        String strYPRYqd = new GQrwxA.CMvmXD(wgdmrj).YPRYqd();
        try {
            if (!YSNrWX(str, z, z2)) {
                String[] list = new File(strYPRYqd).list(new WATvjz(str));
                if (list != null && list.length != 0) {
                    this.DtaKGr = true;
                }
            }
        } catch (SecurityException e) {
            IuCfVI.DKQBqR(mhfEnr, tdnfrP.intern() + e.toString());
            MkRZuc.tSidvx().RkvKkW(e);
        }
        return this.JPxTrE;
    }
}
