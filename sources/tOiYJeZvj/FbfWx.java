package tOiYJeZvj;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.lexisnexisrisk.threatmetrix.tmxprofilingconnections.SOhtar;
import java.net.InetAddress;
import java.net.UnknownHostException;
import tOiYJeZvj.IuCfVI;

/* JADX INFO: loaded from: classes5.dex */
public class FbfWx implements Runnable {
    static String EdjRfQ = null;
    public static int KZt = 7390;
    public static int UJE = 8888;
    static String bDFDLA;
    static String cCCTLP;
    private static String mhfEnr;
    static String tBiep;
    private String GhEniT;

    static {
        uaO(false);
        if ((KZt ^ 7390) != 0) {
            while (true) {
                int i = KZt;
                int i2 = i + 13;
                if (i2 == 62) {
                    KZt = (i ^ 1051) * 1428;
                    break;
                } else if (i2 != 172) {
                    if (i2 == 257) {
                        break;
                    }
                } else {
                    break;
                }
            }
            KZt *= 720;
            KZt = (KZt % 84) * 36;
        }
        mhfEnr = IuCfVI.RLBXJd(FbfWx.class);
    }

    public FbfWx(String str) {
        this.GhEniT = str;
    }

    public static void uaO(boolean z) {
        EdjRfQ = SOhtar.QIcdkv("ÚñÄ+ï\u009eK¬az¾\u001c0FwñN", 54);
        if (KZt > 7389) {
            bDFDLA = SOhtar.QIcdkv("¿ú'{\u008a¸V÷¦/_s", 72);
            cCCTLP = SOhtar.QIcdkv("\u0095Å3Qn\u0000D\u000f\u0095ÿB\u0019\u009cãW6\u0093", (IuCfVI.GmfgRN.SwuLjU & 65535) ^ 40882);
            tBiep = SOhtar.QIcdkv("\u001e¯õ&ObÒ5E§2\u001f\u0013\u009f«U6\u009eô", FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT);
        } else {
            while (true) {
                int i = KZt;
                int i2 = i + 26;
                if (i2 == 49) {
                    break;
                } else if (i2 == 161) {
                    KZt = (i ^ 732) % 43;
                }
            }
            while (true) {
                KZt = (KZt * 4284) % 114;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            IuCfVI.GmfgRN.DKQBqR(mhfEnr, tBiep.intern());
            InetAddress byName = InetAddress.getByName(this.GhEniT);
            IuCfVI.GmfgRN.mYeRWN(mhfEnr, bDFDLA.intern() + byName + EdjRfQ.intern());
        } catch (UnknownHostException unused) {
            IuCfVI.GmfgRN.DKQBqR(mhfEnr, cCCTLP.intern());
        }
    }
}
