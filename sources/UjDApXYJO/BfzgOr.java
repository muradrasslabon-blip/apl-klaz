package UjDApXYJO;

import com.behaviosec.android.BehavioSecCollector;
import com.behaviosec.android.IiikXx;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
class BfzgOr extends JSONArray {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DZlwMB = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LDNrvG = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LUBFLB = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LccuKh = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RYZifU = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RvxiFz = null;
    public static int hUS = 8852;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tvgEp;

    public enum WHCdUr {
        DOWN,
        UP;


        /* JADX INFO: Incorrect field signature: Lint; */
        static String DvqFAS = null;
        public static int YGp = 1967;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String brsYJe = null;
        public static int hVQ = 6431;

        static {
            TYJ(false);
        }

        public static /* synthetic */ void TYJ(boolean z) {
            DvqFAS = IiikXx.TRcVXj("\u0080ã\u0081$", 71);
            int i = BehavioSecCollector.AnonymousClass1.qqNqJN;
            if ((hVQ ^ 6431) != 0) {
                while (true) {
                    int i2 = hVQ;
                    int i3 = i2 + 13;
                    if (i3 == 76) {
                        break;
                    }
                    if (i3 == 162) {
                        hVQ = (i2 >> 116) % 71;
                    } else if (i3 == 324) {
                        hVQ = ((i2 % 121) >> 118) * 41;
                        break;
                    }
                }
                hVQ = (hVQ >> 51) ^ 4012;
            }
            brsYJe = IiikXx.NXZzvb("ä\u00ad", (i & 65535) ^ 7108);
        }
    }

    static {
        urX(false);
    }

    public static void GCVWcp(JSONArray jSONArray, String str, Kgtxkv kgtxkv) {
        INJbgr iNJbgrDupeep = kgtxkv.Dupeep();
        INJbgr iNJbgrKxeIhV = kgtxkv.kxeIhV();
        INJbgr iNJbgrPpAXA = kgtxkv.PpAXA();
        if (iNJbgrDupeep.RQDtis() == 0 && iNJbgrKxeIhV.RQDtis() == 0 && iNJbgrPpAXA.RQDtis() == 0) {
            return;
        }
        try {
            jSONArray.put(new JSONArray().put(str).put(iNJbgrDupeep.nsKaMn()).put(iNJbgrKxeIhV.nsKaMn()).put(iNJbgrPpAXA.nsKaMn()));
        } catch (JSONException unused) {
        }
        try {
            double dTSbdxZ = iNJbgrDupeep.tSbdxZ();
            double dTSbdxZ2 = iNJbgrKxeIhV.tSbdxZ();
            double dTSbdxZ3 = iNJbgrPpAXA.tSbdxZ();
            if (dTSbdxZ != 0.0d || dTSbdxZ2 != 0.0d || dTSbdxZ3 != 0.0d) {
                jSONArray.put(new JSONArray().put(str + LDNrvG.intern()).put(dTSbdxZ).put(dTSbdxZ2).put(dTSbdxZ3));
            }
        } catch (JSONException unused2) {
        }
        try {
            double dTEuvmj = iNJbgrDupeep.tEuvmj();
            double dTEuvmj2 = iNJbgrKxeIhV.tEuvmj();
            double dTEuvmj3 = iNJbgrPpAXA.tEuvmj();
            if (dTEuvmj != 0.0d || dTEuvmj2 != 0.0d || dTEuvmj3 != 0.0d) {
                jSONArray.put(new JSONArray().put(str + DZlwMB.intern()).put(dTEuvmj).put(dTEuvmj2).put(dTEuvmj3));
            }
        } catch (JSONException unused3) {
        }
        try {
            double dLUXWAH = iNJbgrDupeep.LUXWAH();
            double dLUXWAH2 = iNJbgrKxeIhV.LUXWAH();
            double dLUXWAH3 = iNJbgrPpAXA.LUXWAH();
            if (dLUXWAH == 0.0d && dLUXWAH2 == 0.0d && dLUXWAH3 == 0.0d) {
                return;
            }
            jSONArray.put(new JSONArray().put(str + tvgEp.intern()).put(dLUXWAH).put(dLUXWAH2).put(dLUXWAH3));
        } catch (JSONException unused4) {
        }
    }

    public static JSONArray GaPkZi(long j, int i, int i2, double d, Kgtxkv kgtxkv, Kgtxkv kgtxkv2, Kgtxkv kgtxkv3) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(i);
        jSONArray.put(i2);
        jSONArray.put(j);
        if (d > 0.0d) {
            JSONArray jSONArrayPut = new JSONArray().put(RvxiFz.intern());
            try {
                jSONArrayPut.put(d);
            } catch (JSONException unused) {
                jSONArrayPut.put(0);
            }
            jSONArray.put(jSONArrayPut);
        }
        if (kgtxkv != null && ARutrU.klMDVr()) {
            GCVWcp(jSONArray, LUBFLB.intern(), kgtxkv);
        }
        if (kgtxkv2 != null && ARutrU.cEIABW()) {
            GCVWcp(jSONArray, RYZifU.intern(), kgtxkv2);
        }
        if (kgtxkv3 != null && ARutrU.qnPrL()) {
            GCVWcp(jSONArray, LccuKh.intern(), kgtxkv3);
        }
        return jSONArray;
    }

    public static /* synthetic */ void urX(boolean z) {
        LUBFLB = IiikXx.NXZzvb("\u0019-", (BehavioSecCollector.AnonymousClass1.MUPKpU & 65535) ^ 64973);
        RYZifU = IiikXx.uwTqVV("Ù¡", 316);
        DZlwMB = IiikXx.xXYjpf(">3n", 575);
        LccuKh = IiikXx.TRcVXj("/b", (BehavioSecCollector.AnonymousClass1.nZAVfB & 65535) ^ 27284);
        if (hUS > 8851) {
            tvgEp = IiikXx.NXZzvb("ÍP'", (BehavioSecCollector.AnonymousClass1.qqNqJN & 65535) ^ 7038);
            RvxiFz = IiikXx.uwTqVV("».", ((BehavioSecCollector.AnonymousClass1.nZAVfB >>> 16) & 65535) ^ 31649);
            LDNrvG = IiikXx.xXYjpf("%ký", (BehavioSecCollector.AnonymousClass1.MUPKpU & 65535) ^ 65117);
            return;
        }
        while (true) {
            int i = hUS;
            int i2 = i + 13;
            if (i2 != 28) {
                if (i2 == 117) {
                    hUS = (i * FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) >> 119;
                    break;
                }
            } else {
                break;
            }
        }
        while (true) {
            hUS = (hUS >> 88) >> 73;
        }
    }
}
