package UjDApXYJO;

import android.os.SystemClock;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.behaviosec.android.LogBridge;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
class CtGiez {
    static String DXbKFS = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String EdjRfQ = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String Ehwrct = null;
    public static int ISX = 9883;
    static String JKzaGS;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String JPXYVO;
    static String LFDDfs;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bDFDLA;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cCCTLP;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String ccqXgM;
    static String kjzgSA;
    static String mhfEnr;
    private static String nEKuTL;
    public static int rCX;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tBiep;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tYbNJC;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tmcOsO;
    long bgTugB;
    final Object mAgdSx = new Object();
    JSONArray kIwigS = new JSONArray();

    static {
        int i;
        if ((9883 ^ 9883) == 0) {
            rCX = 9417;
            Mrs(false);
            LFDDfs = ApsMetricsDataMap.APSMETRICS_FIELD_NAME;
            nEKuTL = "Z";
            if (ISX <= 9882) {
                while (true) {
                    int i2 = ISX;
                    int i3 = i2 + 13;
                    if (i3 == 38) {
                        ISX = (i2 >> 23) + i2;
                        break;
                    } else if (i3 != 214) {
                        if (i3 == 381) {
                            ISX = ((i2 >> 45) + i2) >> 23;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    ISX ^= 3393;
                }
            }
            DXbKFS = ApsMetricsDataMap.APSMETRICS_FIELD_VERSION;
            JKzaGS = "U";
            mhfEnr = tBiep;
            kjzgSA = ApsMetricsDataMap.APSMETRICS_FIELD_RESULT;
            return;
        }
        while (true) {
            i = ISX;
            int i4 = i + 26;
            if (i4 != 53) {
                if (i4 == 194) {
                    ISX = (i * 56) ^ 1908;
                    break;
                } else if (i4 == 299) {
                    break;
                }
            } else {
                break;
            }
        }
        ISX = (ISX ^ 3019) + i;
        while (true) {
            ISX = ((ISX ^ 3843) >> 113) + i;
        }
    }

    public CtGiez() {
        bSiNpL();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        if ((UjDApXYJO.CtGiez.ISX ^ 9883) != 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
    
        if (UjDApXYJO.CtGiez.ISX <= 9882) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ce, code lost:
    
        r8 = UjDApXYJO.CtGiez.ISX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d2, code lost:
    
        if ((r8 + 130) == 71) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d5, code lost:
    
        UjDApXYJO.CtGiez.ISX = (r8 + r8) * 15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void Mrs(boolean r8) {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.CtGiez.Mrs(boolean):void");
    }

    private void bSiNpL() {
        LogBridge.d(tBiep.intern(), tmcOsO.intern());
        this.bgTugB = nkDsMi();
        JSONArray jSONArrayPut = new JSONArray().put("Z".intern()).put(0).put(this.bgTugB);
        synchronized (this.mAgdSx) {
            this.kIwigS.put(jSONArrayPut);
        }
    }

    private String bfEGDI(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(JPXYVO.intern());
        return iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
    }

    private long nkDsMi() {
        return SystemClock.uptimeMillis();
    }

    public void DiOkqW(boolean z) {
        synchronized (this.mAgdSx) {
            try {
                this.kIwigS = new JSONArray();
                if (z) {
                    bSiNpL();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void EtIAxR(String str) {
        LogBridge.d(tBiep.intern(), cCCTLP.intern() + str);
        GRQrMh(ApsMetricsDataMap.APSMETRICS_FIELD_NAME.intern(), str);
    }

    public void GPXeLX(String str) {
        LogBridge.d(tBiep.intern(), ccqXgM.intern() + str);
        GRQrMh("U".intern(), str);
    }

    public void GRQrMh(String str, String str2) {
        long jNkDsMi = nkDsMi() - this.bgTugB;
        LogBridge.d(tBiep.intern(), String.format(EdjRfQ.intern(), str, Long.valueOf(jNkDsMi), str2));
        JSONArray jSONArrayPut = new JSONArray().put(str).put(jNkDsMi).put(bfEGDI(str2));
        synchronized (this.mAgdSx) {
            this.kIwigS.put(jSONArrayPut);
        }
    }

    public JSONArray YtLIwF() {
        synchronized (this.mAgdSx) {
            try {
                if (this.kIwigS.length() == 0) {
                    return null;
                }
                JSONArray jSONArray = this.kIwigS;
                this.kIwigS = new JSONArray();
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void nHQNlL() {
        LogBridge.d(tBiep.intern(), bDFDLA.intern());
        if ((ISX ^ 9883) != 0) {
            while (true) {
                int i = ISX;
                int i2 = i + 13;
                if (i2 == 85) {
                    ISX = ((i + i) * FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) ^ 2572;
                    break;
                } else if (i2 != 109) {
                    if (i2 == 231) {
                        ISX = ((i % FacebookMediationAdapter.ERROR_NULL_CONTEXT) % 116) ^ 4185;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                ISX = (ISX >> 46) >> 86;
            }
        }
        GRQrMh(ApsMetricsDataMap.APSMETRICS_FIELD_RESULT.intern(), (String) null);
    }

    public void tXUdVa() {
        LogBridge.d(tBiep.intern(), Ehwrct.intern());
        if ((ISX ^ 9883) != 0) {
            while (true) {
                int i = ISX;
                int i2 = i + 13;
                if (i2 == 56) {
                    ISX = (i % 22) + i;
                    break;
                } else if (i2 == 223) {
                    ISX = i * 187746;
                    break;
                }
            }
        }
        GRQrMh(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION.intern(), (String) null);
    }

    public void GRQrMh(String str, long j) {
        LogBridge.d(tBiep.intern(), String.format(tYbNJC.intern(), str, Long.valueOf(j)));
        JSONArray jSONArrayPut = new JSONArray().put(str).put(nkDsMi() - this.bgTugB).put(j);
        synchronized (this.mAgdSx) {
            this.kIwigS.put(jSONArrayPut);
        }
    }
}
