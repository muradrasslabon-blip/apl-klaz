package com.behaviosec.android;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.BehavioSecCollector;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.wallet.WalletConstants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BehavioWebView extends WebView {
    public static int UDK = 6884;
    public static int XYJ = 4137;
    private static String mhfEnr;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tvffMt;
    private String DJqhBE;
    private TempData JGLuUn;
    private TempDataWithBaseURL kbvVfM;
    private TempUrlWithAdditionalHttpHeaders tUFdnu;

    /* JADX INFO: loaded from: classes5.dex */
    public class TMXCallbackHandler {

        /* JADX INFO: Incorrect field signature: Lint; */
        static String DQUhFk = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String DgsrGc = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String DvKLg = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String EnAOUk = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String EnMjmn = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String GEZfvf = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String GEvbYs = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String GYDCIh = null;
        public static int Hbz = 3687;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String JaiicQ = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String JufQSj = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String RffVaM = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String RsGSaU = null;
        public static int UDA = 3659;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String YOLdKI;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String YlCMrJ;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String YlErrt;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String YwaLXZ;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String bihIQR;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String ctOKSZ;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String dPNZD;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String dsYBf;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String kIAtlZ;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String kXLHUU;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String kkxLkr;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String kqsNJ;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String muRSZG;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String nCChkz;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String nTrZau;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String tWrzCv;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String tpDPnf;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String twMtUw;

        static {
            rTk(false);
        }

        private TMXCallbackHandler() {
        }

        public static /* synthetic */ void rTk(boolean z) {
            twMtUw = IiikXx.NXZzvb("©FÈ#î±mµQÛº¥åþ", 159);
            kIAtlZ = IiikXx.uwTqVV("\u001cÏC\u001anW\u0080ÑGû\u009cb·)ß\u0014\f\u0015Uxª\rÝà\u0004\u001amj\u0084j\u009b", (BehavioSecCollector.AnonymousClass1.nZAVfB & 65535) ^ 27509);
            kXLHUU = IiikXx.xXYjpf("\u0083\u008eÉÎß\u0082QMè\u009fÝåÔóKB³q£\u001f\t÷\t\u0086[®;\rçðï", 495);
            DvKLg = IiikXx.TRcVXj("A\u009f\u001b\u009c", (BehavioSecCollector.AnonymousClass1.pVqvjR & 65535) ^ 6209);
            DgsrGc = IiikXx.NXZzvb("ÔA\u0016ÄÌ2¸\u0087s\u008a\fë³\u000b\u0014_\u009eTq+\u0089Æ\u001d[Êi", (BehavioSecCollector.AnonymousClass1.hRUZPc & 65535) ^ 49517);
            GEvbYs = IiikXx.uwTqVV("\u0082ç`\u0017nK\u0094Y+õ?6.ßT¤", ((BehavioSecCollector.AnonymousClass1.SSPjZf >>> 16) & 65535) ^ 22380);
            JufQSj = IiikXx.xXYjpf("i&;\u0017¹\u009aö.\u0013", (BehavioSecCollector.AnonymousClass1.pVqvjR & 65535) ^ 7107);
            YlCMrJ = IiikXx.TRcVXj("eµ\u0083g<Ý\u0098´aÔµ\u0012u{", (BehavioSecCollector.AnonymousClass1.IbcNP & 65535) ^ 50917);
            YOLdKI = IiikXx.NXZzvb("¼ç¢\u001d\u0002fè`s>±\u0014\u001fnêj\u0006+", 207);
            kkxLkr = IiikXx.uwTqVV("n\u001d³\u0085è\u0096\\\u000f\u0094Ú", (BehavioSecCollector.AnonymousClass1.nYparl & 65535) ^ 11826);
            dsYBf = IiikXx.xXYjpf("ê\u009fò\u0096J\u0081»\u000eÇÆ\u001e\u0003\u0003\u0099\u0085.ÎÎñ\u008cz", ((BehavioSecCollector.AnonymousClass1.RisLqw >>> 16) & 65535) ^ 40819);
            tWrzCv = IiikXx.TRcVXj("6é\u0095/\u0094u\f§\u001cW\u009d0l\u001buk9ùuÉì\u0014\u009cél", (BehavioSecCollector.AnonymousClass1.vOIbwF & 65535) ^ 16307);
            GYDCIh = IiikXx.NXZzvb("Ð%q¡bE\u0018zï,>¹M#U", 226);
            JaiicQ = IiikXx.uwTqVV("×nè\u008aR\bZ\u0005®¸Å\u0096'\u0097O/·\u0090ä\u0082<¹|ð", WalletConstants.ERROR_CODE_ILLEGAL_CALLER);
            GEZfvf = IiikXx.xXYjpf("ÐWïl", ((BehavioSecCollector.AnonymousClass1.RisLqw >>> 16) & 65535) ^ 40733);
            int i = BehavioSecCollector.AnonymousClass1.WhQbjV;
            if ((UDA ^ 3659) != 0) {
                while (true) {
                    int i2 = UDA;
                    int i3 = i2 + 13;
                    if (i3 == 82) {
                        UDA = (i2 ^ 3486) >> 61;
                        break;
                    } else if (i3 == 98) {
                        UDA = (i2 ^ 2574) + i2;
                        break;
                    } else if (i3 == 290) {
                        break;
                    }
                }
                while (true) {
                    UDA = (UDA >> 120) % 91;
                }
            }
            kqsNJ = IiikXx.TRcVXj("5\u0086¸Â»1y#w\u0091\u0091¹Àß]\u0013\bi", ((i >>> 16) & 65535) ^ 36865);
            tpDPnf = IiikXx.NXZzvb("ù4K¡k{ çËÓ\u0002Ú\u0010eôG\u0084[^ÓèU¹õÖ", 250);
            nTrZau = IiikXx.uwTqVV("]-\u0090Ò\u0085%¨Ø³ø\u001e", 444);
            RffVaM = IiikXx.xXYjpf("mmô÷\u0098", ((BehavioSecCollector.AnonymousClass1.hRUZPc >>> 16) & 65535) ^ 35532);
            RsGSaU = IiikXx.TRcVXj("¼ß", 483);
            EnAOUk = IiikXx.NXZzvb("¨¯}mÎ", ((BehavioSecCollector.AnonymousClass1.WhQbjV >>> 16) & 65535) ^ 37086);
            EnMjmn = IiikXx.uwTqVV("ùÃ\b\u0089ÒUÙÎáÎ\u0006", 463);
            YlErrt = IiikXx.xXYjpf("K&\u008d\u008bï\u008b\u0006", (BehavioSecCollector.AnonymousClass1.MUPKpU & 65535) ^ 65100);
            int i4 = BehavioSecCollector.AnonymousClass1.vOIbwF;
            if (UDA > 3658) {
                bihIQR = IiikXx.TRcVXj("Ò¯Í×\u0099\u001cJ", (i4 & 65535) ^ 16383);
                ctOKSZ = IiikXx.NXZzvb("\u0090\u0098nÀn£m3", (BehavioSecCollector.AnonymousClass1.pVqvjR & 65535) ^ 6345);
                DQUhFk = IiikXx.uwTqVV("°%§B\u008fØ\u0093Ò", ((BehavioSecCollector.AnonymousClass1.rdLhgk >>> 16) & 65535) ^ 15857);
                YwaLXZ = IiikXx.xXYjpf("á~\u0014Z\u0011R^Î", (BehavioSecCollector.AnonymousClass1.WCwKVw & 65535) ^ 41837);
                muRSZG = IiikXx.TRcVXj("q Å¥Ïu('Ú®ÒÕÿi\u0010", 498);
                dPNZD = IiikXx.NXZzvb("{;ä9¸RU", (BehavioSecCollector.AnonymousClass1.SSPjZf & 65535) ^ 38838);
                nCChkz = IiikXx.uwTqVV("`Ý\u009eí", ((BehavioSecCollector.AnonymousClass1.kUzqUW >>> 16) & 65535) ^ 49375);
                return;
            }
            while (true) {
                int i5 = UDA;
                int i6 = i5 + 26;
                if (i6 == 76) {
                    UDA = (i5 >> 120) % 63;
                    break;
                } else if (i6 == 226) {
                    break;
                } else if (i6 == 348) {
                    UDA = b0.A(i5, i5, i5, 80);
                }
            }
            while (true) {
                UDA = (UDA ^ 3146) * 1738;
            }
        }

        @JavascriptInterface
        public void postMessage(String str) {
            Activity activity;
            int i;
            int i2;
            int i3;
            int i4;
            LogBridge.d(BehavioWebView.mhfEnr, tWrzCv.intern() + str);
            Context context = BehavioWebView.this.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
                if ((Hbz ^ 3687) != 0) {
                    if ((UDA ^ 3659) != 0) {
                        do {
                            i4 = UDA;
                        } while (i4 + 39 != 11);
                        UDA = (i4 >> 26) * 47;
                    }
                    while (Hbz + 26 != 91) {
                    }
                    while (true) {
                        Hbz = (Hbz ^ 3126) >> 56;
                        if (UDA <= 3658) {
                            while (true) {
                                i3 = UDA;
                                int i5 = i3 + 182;
                                if (i5 != 82) {
                                    if (i5 == 249) {
                                        UDA = (i3 * 9) % 33;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            UDA = (UDA + i3) ^ 2459;
                        }
                    }
                }
            } else {
                activity = null;
            }
            if (activity == null) {
                LogBridge.w(BehavioWebView.mhfEnr, GEvbYs.intern());
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString(nCChkz.intern());
                if (string.equalsIgnoreCase(DQUhFk.intern())) {
                    String string2 = jSONObject.getString(RsGSaU.intern());
                    boolean z = jSONObject.getBoolean(EnMjmn.intern());
                    LogBridge.d(BehavioWebView.mhfEnr, GYDCIh.intern() + string2 + DgsrGc.intern() + z);
                    BehavioSecClient.registerKeyboardTarget(string2, z, activity);
                    return;
                }
                if (string.equalsIgnoreCase(RffVaM.intern())) {
                    String string3 = jSONObject.getString(RsGSaU.intern());
                    String string4 = jSONObject.getString(nTrZau.intern());
                    LogBridge.d(BehavioWebView.mhfEnr, kkxLkr.intern() + string3 + kIAtlZ.intern() + string4);
                    BehavioSecClient.setCurrentKeyboardTarget(string3, string4, activity);
                    return;
                }
                if (string.equalsIgnoreCase(GEZfvf.intern())) {
                    String string5 = jSONObject.getString(RsGSaU.intern());
                    String string6 = jSONObject.getString(nTrZau.intern());
                    LogBridge.d(BehavioWebView.mhfEnr, JufQSj.intern() + string5 + kXLHUU.intern() + string6);
                    BehavioSecClient.unsetCurrentKeyboardTarget(string5, string6, activity);
                    return;
                }
                if (string.equalsIgnoreCase(EnAOUk.intern())) {
                    String string7 = jSONObject.getString(RsGSaU.intern());
                    String string8 = jSONObject.getString(bihIQR.intern());
                    String string9 = jSONObject.getString(YlErrt.intern());
                    LogBridge.d(BehavioWebView.mhfEnr, YlCMrJ.intern() + string7 + twMtUw.intern() + string8 + DvKLg.intern() + string9);
                    BehavioSecClient.keyboardTargetTextChanged(string7, string8, string9, activity);
                    return;
                }
                if (string.equalsIgnoreCase(dPNZD.intern())) {
                    String string10 = jSONObject.getString(ctOKSZ.intern());
                    LogBridge.d(BehavioWebView.mhfEnr, dsYBf.intern() + string10);
                    BehavioSecClient.setPageName(activity, string10);
                    return;
                }
                if (string.equalsIgnoreCase(kqsNJ.intern())) {
                    LogBridge.d(BehavioWebView.mhfEnr, tpDPnf.intern());
                    BehavioSecClient.clearRegistrations(activity);
                } else {
                    if (string.equalsIgnoreCase(YwaLXZ.intern())) {
                        LogBridge.d(BehavioWebView.mhfEnr, muRSZG.intern());
                        BehavioSecClient.sendData(activity);
                        return;
                    }
                    LogBridge.d(BehavioWebView.mhfEnr, JaiicQ.intern() + string);
                }
            } catch (JSONException e) {
                LogBridge.e(BehavioWebView.mhfEnr, YOLdKI.intern(), e);
                if ((UDA ^ 3659) != 0) {
                    do {
                        i = UDA;
                        i2 = i + 169;
                        if (i2 == 8) {
                            while (true) {
                                UDA = (UDA * 95) ^ 4522;
                            }
                        } else if (i2 == 140) {
                            UDA = (i >> 9) + i;
                            return;
                        }
                    } while (i2 != 228);
                    UDA = (i % 126) ^ 5191;
                }
            } catch (Exception e2) {
                LogBridge.e(BehavioWebView.mhfEnr, e2.getMessage(), e2);
            }
        }
    }

    public class TempData {
        public static int Hpw = 4852;
        private String GiTXKf;
        private String ROMFkO;
        private String cSKcVJ;

        public TempData(String str, String str2, String str3) {
            this.GiTXKf = str;
            this.cSKcVJ = str2;
            this.ROMFkO = str3;
        }

        public String getData() {
            return this.GiTXKf;
        }

        public String getEncoding() {
            return this.ROMFkO;
        }

        public String getMimeType() {
            return this.cSKcVJ;
        }
    }

    public class TempDataWithBaseURL {
        public static int LFs = 8975;
        public static int YbC = 2446;
        private String GalFHd;
        private String GiTXKf;
        private String ROMFkO;
        private String YfxsSH;
        private String cSKcVJ;

        public TempDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
            if ((LFs ^ 8975) == 0) {
                this.YfxsSH = str;
                this.GiTXKf = str2;
                this.cSKcVJ = str3;
                this.ROMFkO = str4;
                this.GalFHd = str5;
                return;
            }
            while (true) {
                int i = LFs;
                int i2 = i + 13;
                if (i2 != 78) {
                    if (i2 == 159) {
                        LFs = ((i * 64) + i) >> 115;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                LFs *= 1485;
            }
        }

        public String getBaseUrl() {
            return this.YfxsSH;
        }

        public String getData() {
            return this.GiTXKf;
        }

        public String getEncoding() {
            return this.ROMFkO;
        }

        public String getHistoryUrl() {
            return this.GalFHd;
        }

        public String getMimeType() {
            return this.cSKcVJ;
        }
    }

    public class TempUrlWithAdditionalHttpHeaders {
        public static int ItZ = 3994;
        private String JLcLsB;
        private final Map<String, String> bzrPSR;

        public TempUrlWithAdditionalHttpHeaders(String str, Map<String, String> map) {
            this.JLcLsB = str;
            this.bzrPSR = map;
        }

        public Map<String, String> getAdditionalHttpHeaders() {
            return this.bzrPSR;
        }

        public String getUrl() {
            return this.JLcLsB;
        }
    }

    static {
        ffl(false);
        mhfEnr = "BehavioWebView";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BehavioWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        int i4;
        int i5;
        super(context, attributeSet, i, i2);
        int i6 = UDK;
        if ((XYJ ^ 4137) != 0) {
            while (true) {
                i5 = XYJ;
                int i7 = i5 + 65;
                if (i7 == 21) {
                    break;
                } else if (i7 == 193) {
                    XYJ = ((i5 >> 78) + i5) ^ 3445;
                }
            }
            XYJ = i5 * 1552;
        }
        if (i6 > 6883) {
            YSNrWX();
            return;
        }
        while (true) {
            int i8 = UDK;
            int i9 = i8 + 13;
            if (i9 == 93) {
                break;
            }
            if (i9 == 143) {
                int i10 = i8 % 10;
                int i11 = XYJ;
                if ((i11 ^ 4137) != 0) {
                    do {
                        int i12 = XYJ;
                        i4 = i12 + 78;
                        if (i4 != 66) {
                            if (i4 == 82) {
                                XYJ = (i12 + i12) % 37;
                            }
                        }
                        XYJ = b0.r(XYJ, i12, i12, i12);
                        break;
                    } while (i4 != 204);
                    while (true) {
                        XYJ = (XYJ ^ 5276) % 78;
                    }
                } else {
                    UDK = i10 ^ 7973;
                    if ((i11 ^ 4137) != 0) {
                        do {
                            int i13 = XYJ;
                            i3 = i13 + 39;
                            if (i3 != 48) {
                                if (i3 == 122) {
                                    XYJ = (i13 >> 63) + i13 + i13;
                                } else if (i3 != 263) {
                                }
                                while (true) {
                                    XYJ >>= 30;
                                }
                            } else {
                                while (true) {
                                    XYJ = (XYJ >> 92) ^ 5162;
                                }
                            }
                        } while (i3 != 327);
                        while (true) {
                            XYJ = (XYJ ^ 3507) * 702;
                        }
                    }
                }
            }
        }
        while (true) {
            UDK = ((UDK * 53) % 93) ^ 3372;
        }
    }

    private void YSNrWX() {
        getSettings().setJavaScriptEnabled(true);
        addJavascriptInterface(new TMXCallbackHandler(), tvffMt.intern());
    }

    public static /* synthetic */ void ffl(boolean z) {
        tvffMt = IiikXx.NXZzvb("\u0092\u0095\u0019\"ÌÔ6ú\u008fc²!ä®\u0006\fS\u009a", (BehavioSecCollector.AnonymousClass1.kUzqUW & 65535) ^ 31578);
    }

    @Override // android.webkit.WebView
    public void loadData(String str, String str2, String str3) {
        if (BehavioSecClient.EJRrJv() != null) {
            super.loadData(str, str2, str3);
            return;
        }
        this.DJqhBE = null;
        this.tUFdnu = null;
        this.JGLuUn = new TempData(str, str2, str3);
        this.kbvVfM = null;
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (BehavioSecClient.EJRrJv() != null) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
            return;
        }
        this.DJqhBE = null;
        this.tUFdnu = null;
        this.JGLuUn = null;
        this.kbvVfM = new TempDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public void loadTempUrl() {
        int i;
        int i2;
        if (this.DJqhBE != null) {
            if ((XYJ ^ 4137) != 0) {
                while (true) {
                    i2 = XYJ;
                    int i3 = i2 + 26;
                    if (i3 == 16) {
                        break;
                    } else if (i3 == 200) {
                        XYJ = (i2 ^ 4101) * 46;
                    }
                }
                XYJ = (i2 * 47) + i2;
            }
            loadUrl(this.DJqhBE);
            if ((XYJ ^ 4137) == 0) {
                return;
            }
        } else {
            TempUrlWithAdditionalHttpHeaders tempUrlWithAdditionalHttpHeaders = this.tUFdnu;
            if (tempUrlWithAdditionalHttpHeaders != null) {
                loadUrl(tempUrlWithAdditionalHttpHeaders.getUrl(), this.tUFdnu.getAdditionalHttpHeaders());
                if ((UDK ^ 6884) == 0) {
                    return;
                }
                if (XYJ <= 4136) {
                    while (true) {
                        int i4 = XYJ;
                        int i5 = i4 + 65;
                        if (i5 == 15) {
                            XYJ = ((i4 >> 23) >> 121) ^ 3572;
                            break;
                        } else if (i5 == 214) {
                            break;
                        }
                    }
                    XYJ = ((XYJ >> 42) ^ 4086) >> 53;
                }
                while (UDK + 26 != 71) {
                }
                do {
                    UDK = (UDK % 4) % 42;
                } while (XYJ > 4136);
                while (true) {
                    int i6 = XYJ;
                    int i7 = i6 + 117;
                    if (i7 != 39) {
                        if (i7 == 139) {
                            break;
                        }
                        if (i7 == 174) {
                            XYJ = ((i6 + i6) + i6) >> FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                        } else if (i7 == 313) {
                            XYJ = ((i6 * 88) >> 49) * 125;
                            break;
                        }
                    }
                    XYJ = (XYJ >> 72) * 3927;
                }
                while (true) {
                    XYJ = ((XYJ % 74) ^ 3157) >> 99;
                }
            } else {
                TempData tempData = this.JGLuUn;
                if (tempData == null) {
                    TempDataWithBaseURL tempDataWithBaseURL = this.kbvVfM;
                    if (tempDataWithBaseURL != null) {
                        loadDataWithBaseURL(tempDataWithBaseURL.getBaseUrl(), this.kbvVfM.getData(), this.kbvVfM.getMimeType(), this.kbvVfM.getEncoding(), this.kbvVfM.getHistoryUrl());
                        return;
                    }
                    return;
                }
                loadData(tempData.getData(), this.JGLuUn.getMimeType(), this.JGLuUn.getEncoding());
                if ((XYJ ^ 4137) == 0) {
                    return;
                }
            }
        }
        do {
            i = XYJ;
        } while (i + 52 != 20);
        XYJ = (i ^ 3435) % 122;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        int i;
        int i2;
        int i3;
        if (BehavioSecClient.EJRrJv() != null) {
            super.loadUrl(str);
            return;
        }
        this.DJqhBE = str;
        int i4 = XYJ;
        if ((i4 ^ 4137) == 0) {
            this.tUFdnu = null;
            if ((i4 ^ 4137) != 0) {
                do {
                    i = XYJ;
                    i2 = i + 39;
                    if (i2 != 73) {
                        if (i2 == 142) {
                            XYJ = (i * 65) % 67;
                        } else if (i2 == 207) {
                            while (true) {
                                XYJ = ((XYJ % 8) + i) >> 84;
                            }
                        }
                    }
                    while (true) {
                        XYJ = ((XYJ * 18) ^ 1140) + i;
                    }
                } while (i2 != 250);
                XYJ = ((i >> 42) * 7) + i;
            }
            this.JGLuUn = null;
            this.kbvVfM = null;
            return;
        }
        while (true) {
            i3 = XYJ;
            int i5 = i3 + 26;
            if (i5 == 45) {
                while (true) {
                    XYJ = (XYJ % 46) >> FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
                }
            } else if (i5 != 244) {
                if (i5 == 311) {
                    XYJ = b0.v(i3, 92, FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, 44);
                    break;
                }
            } else {
                break;
            }
        }
        while (true) {
            XYJ = ((XYJ + i3) * 85) >> 10;
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (BehavioSecClient.EJRrJv() != null) {
            super.loadUrl(str, map);
            return;
        }
        this.DJqhBE = null;
        this.tUFdnu = new TempUrlWithAdditionalHttpHeaders(str, map);
        this.JGLuUn = null;
        this.kbvVfM = null;
    }

    public BehavioWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        YSNrWX();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BehavioWebView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        super(context, attributeSet, i);
        if (UDK <= 6883) {
            do {
                i2 = UDK;
            } while (i2 + 13 != 78);
            if (XYJ <= 4136) {
                while (true) {
                    int i4 = XYJ;
                    int i5 = i4 + 52;
                    if (i5 == 24) {
                        while (true) {
                            XYJ = (XYJ % 19) * 73;
                        }
                    } else if (i5 == 198) {
                        i3 = ((i4 >> 65) + i4) ^ 1843;
                        break;
                    } else if (i5 == 337) {
                        i3 = (i4 % 41) * 6138;
                        break;
                    }
                }
                XYJ = i3;
            }
            UDK = ((i2 * 121) % 33) ^ 4708;
        }
        YSNrWX();
    }

    public BehavioWebView(Context context) {
        super(context);
        YSNrWX();
    }
}
