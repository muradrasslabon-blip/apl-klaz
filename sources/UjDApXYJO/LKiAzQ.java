package UjDApXYJO;

import UjDApXYJO.BXjVKU;
import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.IBehavioSecChunkConnector;
import com.behaviosec.android.IBehavioSecConnector;
import com.behaviosec.android.LogBridge;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
class LKiAzQ implements ThcTXN {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DdhAaL = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DmMZkG = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String EYQBTp = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String EtQdAa = null;
    public static int FBr = 3945;
    public static int FVX = 7433;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GRnjsX;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LJJkwb;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LNPOvx;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String Lpgtdg;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String LrEfag;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RnvMMb;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RqTdDz;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String YlMJwE;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String YtcqVj;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String brzCb;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bwEtBp;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cBdzrW;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cJQdeZ;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cgcGfW;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String cwKtsv;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kpqjhA;
    static String mhfEnr;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mzdJVD;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String nBbART;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String nnMjUl;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tXmcbE;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tsQQqO;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tvxBTk;
    KFSNjO YhGMWn;
    final TZULWu cwHUmp;
    TTUUcN nmBZnX;
    private AtomicBoolean YWifWr = new AtomicBoolean(false);
    final IiMLAB tcGEqU = new IiMLAB();
    private int dHvWt = 0;
    final ConcurrentHashMap<Activity, KFSNjO> EtJLYJ = new ConcurrentHashMap<>();

    public static class IiMLAB {
        public static int KaJ = 9377;
        public static int zdm = 8848;
        private int GqSiDp = 0;
        private int RDCDmI = 0;
        private int nRwvVl;

        public IiMLAB() {
            int i;
            int i2;
            if ((KaJ ^ 9377) == 0) {
                this.nRwvVl = 0;
                LogBridge.d("BhsSdk".intern(), "ctor Counter".intern());
                return;
            }
            if (zdm <= 8847) {
                do {
                    i = zdm;
                    i2 = i + 26;
                    if (i2 == 68) {
                        while (true) {
                            zdm = (zdm >> 121) * 64;
                        }
                    }
                } while (i2 != 193);
                while (true) {
                    zdm = (zdm + i) ^ 5406;
                }
            } else {
                while (true) {
                    int i3 = KaJ;
                    int i4 = i3 + 13;
                    if (i4 == 73) {
                        KaJ = (i3 + i3) >> 10;
                        break;
                    } else {
                        if (i4 == 245) {
                            break;
                        }
                        if (i4 == 286) {
                            while (true) {
                                KaJ = (KaJ ^ 4393) >> 53;
                            }
                        } else if (i4 == 362) {
                            break;
                        }
                    }
                }
                KaJ = ((KaJ >> 37) ^ 2438) >> 77;
                if ((zdm ^ 8848) != 0) {
                    while (true) {
                        int i5 = zdm;
                        int i6 = i5 + 52;
                        if (i6 == 58) {
                            zdm = (i5 + i5) ^ 3307;
                        } else if (i6 == 168) {
                            break;
                        }
                    }
                    while (true) {
                        zdm = (zdm >> 13) ^ 2811;
                    }
                }
                while (true) {
                    KaJ = (KaJ % 43) ^ 4436;
                }
            }
        }

        public synchronized int DVdKqx() {
            int i;
            int i2;
            try {
                i = this.nRwvVl;
                if ((zdm ^ 8848) != 0) {
                    while (true) {
                        i2 = zdm;
                        int i3 = i2 + 13;
                        if (i3 == 24) {
                            break;
                        }
                        if (i3 == 73) {
                            zdm = ((i2 % 35) >> 95) ^ 2300;
                        } else {
                            if (i3 == 169) {
                                zdm = ((zdm + i2) % FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % 16;
                                break;
                            }
                            if (i3 == 300) {
                                while (true) {
                                    zdm = (zdm >> 30) % FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                                }
                            }
                        }
                    }
                    while (true) {
                        zdm = (zdm ^ 2278) + i2;
                        zdm = ((zdm + i2) % FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % 16;
                    }
                } else {
                    this.nRwvVl = i + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
            return i;
        }

        public synchronized int EjEOGs() {
            int i;
            i = this.GqSiDp;
            this.GqSiDp = i + 1;
            return i;
        }

        public synchronized int GtrXED() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            try {
                i = this.RDCDmI;
                int i7 = zdm;
                if ((i7 ^ 8848) != 0) {
                    do {
                        int i8 = zdm;
                        i6 = i8 + 13;
                        if (i6 == 13) {
                            zdm = ((i8 + i8) * 58) >> FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
                        } else if (i6 == 207) {
                            zdm = (i8 ^ 4794) >> 11;
                        } else if (i6 != 310) {
                        }
                        while (true) {
                            zdm = (zdm + i8) ^ 3998;
                        }
                    } while (i6 != 474);
                    while (true) {
                        zdm = ((zdm % 81) % FacebookMediationAdapter.ERROR_NULL_CONTEXT) ^ 2733;
                    }
                } else if ((KaJ ^ 9377) != 0) {
                    if (i7 <= 8847) {
                        do {
                            i4 = zdm;
                            i5 = i4 + 26;
                            if (i5 == 47) {
                                while (true) {
                                    zdm = (zdm >> 115) >> 116;
                                }
                            }
                        } while (i5 != 161);
                        zdm = ((i4 * 105) % 116) + i4;
                    }
                    do {
                        i2 = KaJ;
                        if ((zdm ^ 8848) != 0) {
                            do {
                                i3 = zdm + 78;
                                if (i3 == 63) {
                                    while (true) {
                                        zdm = (zdm % 17) ^ 2241;
                                    }
                                }
                            } while (i3 != 171);
                            while (true) {
                                zdm ^= 1139;
                            }
                        }
                    } while (i2 + 13 != 90);
                    while (true) {
                        int i9 = KaJ;
                        if ((zdm ^ 8848) != 0) {
                            break;
                        }
                        KaJ = (i9 * 4680) >> 19;
                    }
                    while (true) {
                        int i10 = zdm;
                        int i11 = i10 + 52;
                        if (i11 != 55) {
                            if (i11 == 69) {
                                zdm = ((i10 * 35) % 91) * 35;
                            } else if (i11 == 134) {
                                break;
                            }
                        }
                        zdm = ((zdm ^ 4217) >> 40) % FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
                    }
                    while (true) {
                        zdm = (zdm >> 65) ^ 4061;
                    }
                } else {
                    this.RDCDmI = i + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
            return i;
        }

        public synchronized void tiuLmR() {
            this.GqSiDp = 0;
            this.RDCDmI = 0;
            this.nRwvVl = 0;
        }
    }

    static {
        fYd(false);
        mhfEnr = tXmcbE;
    }

    public LKiAzQ() {
        LogBridge.d(tXmcbE.intern(), nBbART.intern());
        this.cwHUmp = new TZULWu(this);
    }

    private KFSNjO DOEcxI(Activity activity) {
        LogBridge.d(tXmcbE.intern(), String.format(bwEtBp.intern(), activity));
        int i = this.dHvWt;
        this.dHvWt = i + 1;
        KFSNjO kFSNjO = new KFSNjO(activity, i, this.tcGEqU);
        this.EtJLYJ.put(activity, kFSNjO);
        return kFSNjO;
    }

    private boolean IWElh(Activity activity) {
        boolean zContains;
        String strIntern;
        String str;
        int i;
        if (!ARutrU.JQTIhJ().isEmpty() ? ARutrU.JQTIhJ().contains(activity.getClass().getSimpleName()) : false) {
            strIntern = tXmcbE.intern();
            str = String.format(LNPOvx, this, activity);
        } else {
            if (ARutrU.tivNft().isEmpty()) {
                zContains = true;
            } else {
                Set<String> setTivNft = ARutrU.tivNft();
                Class<?> cls = activity.getClass();
                if (FVX <= 7432) {
                    do {
                        i = FVX;
                    } while (i + 52 != 37);
                    FVX = i ^ 4818;
                }
                zContains = setTivNft.contains(cls.getSimpleName());
            }
            if (zContains) {
                return false;
            }
            strIntern = tXmcbE.intern();
            int i2 = FVX;
            if (i2 <= 7432) {
                while (true) {
                    int i3 = FVX;
                    int i4 = i3 + 117;
                    if (i4 == 24) {
                        FVX = (i3 >> 44) * 81;
                    } else if (i4 == 185) {
                        break;
                    }
                }
                while (true) {
                    FVX = (FVX * 56) >> 68;
                }
            } else {
                String str2 = LJJkwb;
                if ((i2 ^ 7433) != 0) {
                    while (true) {
                        int i5 = FVX;
                        if (i5 + 169 == 81) {
                            FVX = (i5 % 48) % 102;
                        }
                    }
                } else {
                    str = String.format(str2, this, activity);
                }
            }
        }
        LogBridge.v(strIntern, str);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00bf, code lost:
    
        if ((UjDApXYJO.LKiAzQ.FVX ^ 7433) != 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00c3, code lost:
    
        r7 = UjDApXYJO.LKiAzQ.FBr;
        r0 = r7 + 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00c8, code lost:
    
        if (r0 == 5) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00cc, code lost:
    
        if (r0 == 99) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cf, code lost:
    
        r0 = r7 % 5;
        r5 = UjDApXYJO.LKiAzQ.FVX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d5, code lost:
    
        if ((r5 ^ 7433) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d7, code lost:
    
        r7 = UjDApXYJO.LKiAzQ.FVX;
        r0 = r7 + 65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00dd, code lost:
    
        if (r0 == 51) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e1, code lost:
    
        if (r0 == 101) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e4, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = ((r7 >> 28) ^ 5470) * 120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ed, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = (UjDApXYJO.LKiAzQ.FVX ^ 4592) >> 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f6, code lost:
    
        UjDApXYJO.LKiAzQ.FBr = (r0 + r7) + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00fc, code lost:
    
        if ((r5 ^ 7433) == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00fe, code lost:
    
        r0 = UjDApXYJO.LKiAzQ.FVX;
        r5 = r0 + 39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0104, code lost:
    
        if (r5 == 61) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0108, code lost:
    
        if (r5 == 179) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x010c, code lost:
    
        if (r5 == 378) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0114, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = ((r0 >> 82) % 114) % 99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x011b, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = ((r0 + r0) + r0) ^ 1735;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0122, code lost:
    
        UjDApXYJO.LKiAzQ.FBr = (UjDApXYJO.LKiAzQ.FBr + r7) % 91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012b, code lost:
    
        if (UjDApXYJO.LKiAzQ.FVX > 7432) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012d, code lost:
    
        r7 = UjDApXYJO.LKiAzQ.FVX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0133, code lost:
    
        if ((r7 + 26) == 56) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0136, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = (r7 >> 20) ^ 1612;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0114, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = (UjDApXYJO.LKiAzQ.FVX >> 24) % 32;
     */
    /* JADX WARN: Path cross not found for [B:80:?, B:78:?], limit reached: 91 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0136 -> B:13:0x00c3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void fYd(boolean r7) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.fYd(boolean):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0025 -> B:14:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private UjDApXYJO.KFSNjO nNcwQc(android.app.Activity r4) {
        /*
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<android.app.Activity, UjDApXYJO.KFSNjO> r0 = r3.EtJLYJ
            java.lang.Object r0 = r0.get(r4)
            UjDApXYJO.KFSNjO r0 = (UjDApXYJO.KFSNjO) r0
            int r1 = UjDApXYJO.LKiAzQ.FVX
            r2 = 7432(0x1d08, float:1.0414E-41)
            if (r1 > r2) goto L35
        Le:
            int r3 = UjDApXYJO.LKiAzQ.FVX
            int r4 = r3 + 39
            r0 = 95
            if (r4 == r0) goto L28
            r0 = 283(0x11b, float:3.97E-43)
            if (r4 == r0) goto L1f
            r3 = 450(0x1c2, float:6.3E-43)
            if (r4 == r3) goto L2c
            goto Le
        L1f:
            int r3 = r3 >> 32
            int r3 = r3 % 36
            int r3 = r3 >> 51
        L25:
            UjDApXYJO.LKiAzQ.FVX = r3
            goto L2c
        L28:
            int r3 = r3 + r3
            int r3 = r3 * 882
            goto L25
        L2c:
            int r3 = UjDApXYJO.LKiAzQ.FVX
            int r3 = r3 * 51
            int r3 = r3 >> 22
            int r3 = r3 % 55
            goto L25
        L35:
            if (r0 != 0) goto L3c
            UjDApXYJO.KFSNjO r3 = r3.DOEcxI(r4)
            return r3
        L3c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.nNcwQc(android.app.Activity):UjDApXYJO.KFSNjO");
    }

    @Override // UjDApXYJO.ThcTXN
    public void clearCurrentKeyboardTarget(String str, Activity activity) {
        int i;
        String strIntern = tXmcbE.intern();
        String strIntern2 = kpqjhA.intern();
        if (FVX > 7432) {
            LogBridge.d(strIntern, String.format(strIntern2, activity, str));
            nNcwQc(activity).clearCurrentTarget(str);
            return;
        }
        do {
            int i2 = FVX;
            i = i2 + 26;
            if (i != 48) {
                if (i == 175) {
                    FVX = i2 ^ 6956;
                }
            }
            while (true) {
                FVX = ((FVX % FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD) + i2) ^ 1980;
            }
        } while (i != 321);
        while (true) {
            FVX = b0.o(FVX, 96, 98, 29);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        UjDApXYJO.LKiAzQ.FVX ^= 2243;
     */
    @Override // UjDApXYJO.ThcTXN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clearRegistrations(android.app.Activity r5) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.clearRegistrations(android.app.Activity):void");
    }

    @Override // UjDApXYJO.ThcTXN
    public boolean dismissOverlayViewGroup(Activity activity) {
        return true;
    }

    public void dispatchTouchEvent(MotionEvent motionEvent) {
        LogBridge.d(tXmcbE.intern(), Lpgtdg.intern());
        KFSNjO kFSNjO = this.YhGMWn;
        if (kFSNjO != null) {
            kFSNjO.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // UjDApXYJO.ThcTXN
    public TTUUcN getConfig() {
        return this.nmBZnX;
    }

    @Override // UjDApXYJO.ThcTXN
    public String getData(Activity activity) {
        return IWElh(activity) ? "".intern() : getTimingData(activity).toString();
    }

    public JSONArray getTimingData(Activity activity) {
        LogBridge.d(tXmcbE.intern(), cBdzrW + activity);
        KFSNjO kFSNjO = this.EtJLYJ.get(activity);
        if (kFSNjO != null) {
            return kFSNjO.getTimingData();
        }
        return null;
    }

    @Override // UjDApXYJO.ThcTXN
    public void keyboardTargetTextChanged(String str, String str2, String str3, Activity activity) {
        int i;
        int i2;
        int iC;
        int i3;
        String strIntern = tXmcbE.intern();
        String strIntern2 = tsQQqO.intern();
        if ((FVX ^ 7433) != 0) {
            while (true) {
                int i4 = FVX;
                int i5 = i4 + 130;
                if (i5 != 58) {
                    if (i5 == 225) {
                        FVX = i4 * 11160;
                    } else if (i5 != 408) {
                    }
                    i3 = (FVX + i4) >> 20;
                } else {
                    i3 = (i4 * 5) % 54;
                }
                FVX = i3;
            }
        } else {
            if ((FBr ^ 3945) == 0) {
                LogBridge.d(strIntern, String.format(strIntern2, activity, str));
                nNcwQc(activity).textChanged(str, str2, str3);
                return;
            }
            while (true) {
                i = FBr;
                int i6 = i + 13;
                if (i6 == 3) {
                    break;
                }
                if (i6 == 22) {
                    FBr = (i >> 38) ^ 5066;
                } else if (i6 != 113) {
                }
                FBr = (FBr ^ 3939) * 4508;
            }
            do {
                int i7 = FBr;
                i2 = FVX;
                if ((i2 ^ 7433) != 0) {
                    while (true) {
                        int i8 = FVX;
                        int i9 = i8 + 91;
                        if (i9 == 6) {
                            iC = i8 >> 18;
                        } else if (i9 == 167) {
                            iC = b0.C(i8, 27, 92, 54);
                        } else if (i9 == 338) {
                            while (true) {
                                FVX = ((FVX + i8) ^ 5430) % 23;
                            }
                        } else if (i9 == 503) {
                            while (true) {
                                FVX = (FVX >> 31) * 53;
                            }
                        }
                        FVX = iC;
                    }
                } else {
                    FBr = ((i7 ^ 2288) + i) >> 48;
                }
            } while ((i2 ^ 7433) == 0);
            while (true) {
                int i10 = FVX;
                int i11 = i10 + 52;
                if (i11 == 89) {
                    FVX = (i10 % 117) >> 47;
                } else if (i11 == 113) {
                    while (true) {
                        FVX = (FVX % 38) * 20;
                    }
                } else if (i11 == 176) {
                    while (true) {
                        FVX = b0.u(FVX, 66, i10, 105);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iY;
        int i8;
        int i9;
        int i10;
        String strIntern = tXmcbE.intern();
        String str = cwKtsv;
        if (FBr <= 3944) {
            if ((FVX ^ 7433) != 0) {
                do {
                    i8 = FVX;
                    i9 = i8 + 26;
                    if (i9 != 45) {
                        if (i9 == 240) {
                            i10 = (i8 % 37) >> 28;
                        } else if (i9 == 263) {
                            i10 = (i8 % 92) % 65;
                        }
                        FVX = i10;
                        break;
                    }
                    break;
                } while (i9 != 418);
                FVX = ((FVX ^ 1931) * 77) >> 31;
                FVX = ((FVX >> 116) % 94) + i8;
            }
            do {
                i5 = FBr;
                i6 = i5 + 39;
                if (i6 == 26) {
                    while (true) {
                        FBr = (FBr % 49) ^ 5113;
                        if ((FVX ^ 7433) != 0) {
                            while (true) {
                                i7 = FVX;
                                int i11 = i7 + 78;
                                if (i11 == 90) {
                                    iY = b0.y(i7, i7, 39, i7);
                                } else if (i11 == 225) {
                                    FVX = b0.z(i7, 1, i7, i7);
                                    break;
                                } else if (i11 == 351) {
                                    break;
                                } else if (i11 == 479) {
                                    iY = ((i7 >> 121) % 7) ^ 1449;
                                }
                                FVX = iY;
                            }
                        }
                    }
                    while (true) {
                        FVX = FVX + i7 + i7;
                    }
                }
            } while (i6 != 215);
            FBr = (i5 * 47) % 32;
        }
        LogBridge.d(strIntern, String.format(str, activity, bundle));
        if (IWElh(activity)) {
            return;
        }
        KFSNjO kFSNjO = this.EtJLYJ.get(activity);
        if (FVX > 7432) {
            KFSNjO kFSNjO2 = kFSNjO;
            if (kFSNjO2 == null) {
                nNcwQc(activity);
                return;
            }
            String strIntern2 = tXmcbE.intern();
            String str2 = RnvMMb;
            if (FBr <= 3944) {
                if (FVX <= 7432) {
                    while (FVX + 104 != 79) {
                    }
                    while (true) {
                        FVX = (FVX >> 102) % 41;
                    }
                } else {
                    do {
                        i = FBr;
                        i2 = i + 52;
                        if (i2 == 77) {
                            while (true) {
                                FBr = (FBr % 38) + i;
                            }
                        }
                    } while (i2 != 149);
                    FBr = (i * 4752) ^ 5015;
                    if (FVX <= 7432) {
                        do {
                            i3 = FVX;
                            i4 = i3 + 143;
                            if (i4 == 33) {
                                while (true) {
                                    FVX = b0.p(FVX, i3, i3, 65);
                                }
                            }
                        } while (i4 != 139);
                        FVX = b0.y(i3, i3, 71, i3);
                    }
                }
            }
            LogBridge.d(strIntern2, String.format(str2, activity));
            kFSNjO2.resetPageNavigation(true);
            return;
        }
        while (true) {
            int i12 = FVX;
            int i13 = i12 + 156;
            if (i13 == 88) {
                FVX = (i12 * 6888) % 38;
            } else if (i13 != 159) {
                if (i13 == 347) {
                    break;
                }
            }
            FVX = (FVX ^ 1793) >> 95;
        }
        while (true) {
            FVX = ((FVX >> 10) * 115) >> FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        LogBridge.d(tXmcbE.intern(), DdhAaL + activity);
        KFSNjO kFSNjO = this.EtJLYJ.get(activity);
        if (kFSNjO == null) {
            return;
        }
        if (this.YhGMWn == kFSNjO) {
            this.YhGMWn = null;
        }
        kFSNjO.onDestroyed();
        this.EtJLYJ.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        KFSNjO kFSNjO;
        LogBridge.d(tXmcbE.intern(), LrEfag + activity);
        if (IWElh(activity) || (kFSNjO = this.EtJLYJ.get(activity)) == null) {
            return;
        }
        kFSNjO.onPaused();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        LogBridge.d(tXmcbE.intern(), RqTdDz + activity);
        if (IWElh(activity)) {
            return;
        }
        KFSNjO kFSNjO = this.EtJLYJ.get(activity);
        if (kFSNjO != null) {
            kFSNjO.onResumed();
            this.YhGMWn = kFSNjO;
        }
        this.cwHUmp.set(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        LogBridge.d(tXmcbE.intern(), String.format(EYQBTp, activity, bundle));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = ((UjDApXYJO.LKiAzQ.FVX * 86) >> 77) % 2;
     */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityStarted(android.app.Activity r5) {
        /*
            r4 = this;
            java.lang.String r0 = UjDApXYJO.LKiAzQ.tXmcbE
            java.lang.String r0 = r0.intern()
            java.lang.String r1 = UjDApXYJO.LKiAzQ.mzdJVD
            java.lang.Object[] r2 = new java.lang.Object[]{r5}
            java.lang.String r1 = java.lang.String.format(r1, r2)
            com.behaviosec.android.LogBridge.d(r0, r1)
            boolean r0 = r4.IWElh(r5)
            if (r0 == 0) goto L1a
            return
        L1a:
            java.util.concurrent.ConcurrentHashMap<android.app.Activity, UjDApXYJO.KFSNjO> r0 = r4.EtJLYJ
            java.lang.Object r0 = r0.get(r5)
            UjDApXYJO.KFSNjO r0 = (UjDApXYJO.KFSNjO) r0
            if (r0 == 0) goto L60
            int r1 = UjDApXYJO.LKiAzQ.FVX
            r1 = r1 ^ 7433(0x1d09, float:1.0416E-41)
            if (r1 == 0) goto L5b
        L2a:
            int r1 = UjDApXYJO.LKiAzQ.FVX
            int r2 = r1 + 39
            r3 = 75
            if (r2 == r3) goto L4e
            r3 = 246(0xf6, float:3.45E-43)
            if (r2 == r3) goto L45
            r3 = 428(0x1ac, float:6.0E-43)
            if (r2 == r3) goto L3f
            r1 = 446(0x1be, float:6.25E-43)
            if (r2 == r1) goto L52
            goto L2a
        L3f:
            int r1 = r1 % 67
            int r1 = r1 % 7
            UjDApXYJO.LKiAzQ.FVX = r1
        L45:
            int r1 = UjDApXYJO.LKiAzQ.FVX
            int r1 = r1 % 91
            int r1 = r1 * 15
            UjDApXYJO.LKiAzQ.FVX = r1
            goto L5b
        L4e:
            r4 = r1 ^ 926(0x39e, float:1.298E-42)
        L50:
            UjDApXYJO.LKiAzQ.FVX = r4
        L52:
            int r4 = UjDApXYJO.LKiAzQ.FVX
            int r4 = r4 * 86
            int r4 = r4 >> 77
            int r4 = r4 % 2
            goto L50
        L5b:
            r0.onStarted()
            r4.YhGMWn = r0
        L60:
            UjDApXYJO.TZULWu r4 = r4.cwHUmp
            r4.set(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.onActivityStarted(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        String strIntern = tXmcbE.intern();
        String str = GRnjsX;
        if ((FVX ^ 7433) != 0) {
            while (true) {
                int i = FVX;
                int i2 = i + 65;
                if (i2 == 15) {
                    FVX = (i * FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) ^ 4243;
                } else if (i2 == 37) {
                    FVX = b0.y(i, i, 66, i);
                    break;
                } else if (i2 == 67) {
                    while (true) {
                        FVX = (FVX ^ 3012) >> 115;
                    }
                }
            }
        }
        if (FVX <= 7432) {
            while (true) {
                int i3 = FVX;
                int i4 = i3 + 13;
                if (i4 == 83) {
                    FVX = ((i3 % 37) ^ 4468) * 77;
                } else if (i4 == 255) {
                    break;
                } else if (i4 == 365) {
                    FVX = ((i3 ^ 4317) + i3) * 75;
                }
            }
            while (true) {
                FVX = (FVX % 1) % 2;
            }
        } else {
            LogBridge.d(strIntern, String.format(str, activity));
            if ((FVX ^ 7433) != 0) {
                while (true) {
                    int i5 = FVX;
                    if (i5 + 78 == 87) {
                        FVX = ((i5 ^ 3590) >> 78) + i5;
                    }
                }
            } else {
                if (IWElh(activity)) {
                    return;
                }
                KFSNjO kFSNjO = this.EtJLYJ.get(activity);
                if ((FVX ^ 7433) == 0) {
                    if (kFSNjO != null) {
                        kFSNjO.onStopped();
                        return;
                    }
                    return;
                }
                while (FVX + 26 != 68) {
                }
                while (true) {
                    FVX = ((FVX >> 105) ^ 2768) * 85;
                }
            }
        }
    }

    public void onWindowFocusChanged(boolean z) {
        int i;
        LogBridge.d(tXmcbE.intern(), EtQdAa + z);
        KFSNjO kFSNjO = this.YhGMWn;
        if (kFSNjO == null) {
            LogBridge.d(tXmcbE.intern(), YlMJwE);
            return;
        }
        if (z) {
            kFSNjO.addOverlay();
            return;
        }
        kFSNjO.removeOverlay();
        kFSNjO.searchAndRegisterTargetsForDialogs();
        if (FVX <= 7432) {
            do {
                i = FVX;
            } while (i + 39 != 98);
            FVX = i * 5418;
        }
    }

    @Override // UjDApXYJO.ThcTXN
    public void registerKeyboardTarget(String str, boolean z, Activity activity) {
        BXjVKU.BUtxXX bUtxXX;
        int i;
        int i2;
        int i3;
        String strIntern = tXmcbE.intern();
        String strIntern2 = YtcqVj.intern();
        if ((FBr ^ 3945) == 0) {
            LogBridge.d(strIntern, String.format(strIntern2, activity, str));
            KFSNjO kFSNjONNcwQc = nNcwQc(activity);
            if (z) {
                bUtxXX = BXjVKU.BUtxXX.FM;
                if (FBr <= 3944) {
                    loop2: while (true) {
                        int i4 = FBr;
                        int i5 = i4 + 26;
                        if (i5 != 63) {
                            if (i5 == 183) {
                                FBr = ((i4 + i4) ^ 5036) >> 20;
                                if ((FVX ^ 7433) != 0) {
                                    while (true) {
                                        i = FVX;
                                        int i6 = i + 104;
                                        if (i6 == 87) {
                                            FVX = ((i >> 120) + i) >> 82;
                                        } else if (i6 == 223) {
                                            break;
                                        } else if (i6 == 319) {
                                            FVX = (i >> 58) + i;
                                        }
                                    }
                                    FVX = i ^ 3119;
                                }
                            } else if (i5 != 246) {
                                continue;
                            }
                            int i7 = FBr * 59;
                            if ((FVX ^ 7433) != 0) {
                                do {
                                    i2 = FVX;
                                    i3 = i2 + 130;
                                    if (i3 == 5) {
                                        FVX = (i2 ^ 2796) % 113;
                                    } else if (i3 != 90) {
                                        if (i3 == 160) {
                                            FVX = ((FVX ^ 3068) + i2) ^ 5029;
                                            break loop2;
                                        }
                                    } else {
                                        break loop2;
                                    }
                                } while (i3 != 178);
                                while (true) {
                                    FVX = (FVX ^ 1031) * 77;
                                }
                            }
                            FBr = (i7 + i4) % 88;
                        } else {
                            FBr = (i4 >> 59) % 10;
                            if ((FVX ^ 7433) != 0) {
                                while (true) {
                                    int i8 = FVX;
                                    int i9 = i8 + 65;
                                    if (i9 == 77) {
                                        FVX = (i8 + i8) >> 105;
                                        break;
                                    } else if (i9 == 95) {
                                        while (true) {
                                            FVX = ((FVX + i8) % 58) ^ 4408;
                                        }
                                    } else if (i9 == 269) {
                                        break;
                                    }
                                }
                                while (true) {
                                    FVX = ((FVX % 66) % 96) ^ 4918;
                                }
                            }
                        }
                    }
                    while (true) {
                        FVX = (FVX + i2) * 26;
                        FVX = ((FVX ^ 3068) + i2) ^ 5029;
                    }
                }
            } else {
                bUtxXX = BXjVKU.BUtxXX.F;
            }
            kFSNjONNcwQc.registerTarget(str, bUtxXX);
            return;
        }
        while (FBr + 39 != 96) {
        }
        while (true) {
            FBr = (FBr * 40) >> 63;
        }
    }

    @Override // UjDApXYJO.ThcTXN
    public void resetCounters() {
        this.tcGEqU.tiuLmR();
    }

    @Override // UjDApXYJO.ThcTXN
    public void resetData(Activity activity) {
        if (IWElh(activity)) {
            return;
        }
        nNcwQc(activity).resetData();
    }

    @Override // UjDApXYJO.ThcTXN
    public void sendData(Activity activity) {
        if (IWElh(activity)) {
            return;
        }
        nNcwQc(activity).flushData();
    }

    @Override // UjDApXYJO.ThcTXN
    public void setChunkConnector(IBehavioSecChunkConnector iBehavioSecChunkConnector) {
        ARutrU.YwkdFl(iBehavioSecChunkConnector);
    }

    @Override // UjDApXYJO.ThcTXN
    public void setConfig(TTUUcN tTUUcN) {
        this.nmBZnX = tTUUcN;
        ARutrU.cbBbjm(tTUUcN);
        setInjectJavaScriptCollector(tTUUcN.DJJaJe(), new JSONArray((Collection) tTUUcN.maAfmr()).toString(), new JSONArray((Collection) tTUUcN.GUnfMB()).toString(), tTUUcN.LZZxtf());
    }

    @Override // UjDApXYJO.ThcTXN
    public void setConnector(IBehavioSecConnector iBehavioSecConnector) {
        ARutrU.kYOrTM(iBehavioSecConnector);
    }

    /* JADX WARN: Path cross not found for [B:118:?, B:109:?], limit reached: 123 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // UjDApXYJO.ThcTXN
    public void setCurrentKeyboardTarget(java.lang.String r8, android.app.Activity r9) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.setCurrentKeyboardTarget(java.lang.String, android.app.Activity):void");
    }

    public void setInjectJavaScriptCollector(boolean z, String str, String str2, String str3) {
        ARutrU.mFejkE(z);
        ARutrU.mqNOB(str);
        if ((FVX ^ 7433) == 0) {
            ARutrU.JHBWIT(str2);
            ARutrU.mGCbl(str3);
            return;
        }
        while (true) {
            int i = FVX;
            int i2 = i + 13;
            if (i2 == 86) {
                FVX = (i % 40) >> 43;
                break;
            } else if (i2 == 152) {
                break;
            }
        }
        while (true) {
            FVX = (FVX ^ 1760) >> 48;
        }
    }

    @Override // UjDApXYJO.ThcTXN
    public void setJourneyId(String str) {
        LogBridge.v(tXmcbE.intern(), String.format(DmMZkG.intern(), this, str));
        IBehavioSecConnector iBehavioSecConnectorKKQFTA = ARutrU.kKQFTA();
        if ((FVX ^ 7433) != 0) {
            while (true) {
                int i = FVX;
                int i2 = i + 39;
                if (i2 == 94) {
                    while (true) {
                        FVX = (FVX ^ 7159) * 62;
                    }
                } else if (i2 == 277) {
                    FVX = b0.v(i, 86, 1, 50);
                    break;
                } else if (i2 == 360) {
                    FVX = ((i >> 13) ^ 1213) >> 63;
                }
            }
        }
        if (iBehavioSecConnectorKKQFTA != null) {
            iBehavioSecConnectorKKQFTA.setNewJourneyId(str);
        }
    }

    @Override // UjDApXYJO.ThcTXN
    public boolean setOverlayViewGroup(Activity activity, ViewGroup viewGroup) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0106, code lost:
    
        if (r0 <= 7432) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013a, code lost:
    
        if (UjDApXYJO.LKiAzQ.FVX <= 7432) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x013c, code lost:
    
        r9 = UjDApXYJO.LKiAzQ.FVX;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0142, code lost:
    
        if ((r9 + 91) == 63) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0145, code lost:
    
        UjDApXYJO.LKiAzQ.FVX = ((UjDApXYJO.LKiAzQ.FVX % 23) + r9) ^ 5164;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x013a -> B:73:0x0109). Please report as a decompilation issue!!! */
    @Override // UjDApXYJO.ThcTXN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setPageName(android.app.Activity r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.setPageName(android.app.Activity, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3 A[LOOP:7: B:41:0x009d->B:43:0x00a3, LOOP_END] */
    @Override // UjDApXYJO.ThcTXN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void startCollection(android.app.Activity r10) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.startCollection(android.app.Activity):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        UjDApXYJO.LKiAzQ.FBr = (UjDApXYJO.LKiAzQ.FBr % 23) >> 46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        UjDApXYJO.LKiAzQ.FBr = (UjDApXYJO.LKiAzQ.FBr % 82) ^ 1461;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (UjDApXYJO.LKiAzQ.FVX > 7432) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        UjDApXYJO.LKiAzQ.FBr ^= 5865;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x006d, code lost:
    
        UjDApXYJO.LKiAzQ.FBr ^= 5865;
     */
    @Override // UjDApXYJO.ThcTXN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void stopCollection() {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.LKiAzQ.stopCollection():void");
    }
}
