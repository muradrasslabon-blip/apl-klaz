package UjDApXYJO;

import UjDApXYJO.BfzgOr;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.camera.camera2.adapter.b0;
import com.behaviosec.android.BehavioSecCollector;
import com.behaviosec.android.IiikXx;
import com.behaviosec.android.LogBridge;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
class UvnNqk {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GBGisD = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GtXZdP = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GuQzOV = null;
    public static int Luc = 3637;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RAjdgK = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String RZvbNr = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String YFKvOT = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bMRUlq = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bMSWKF = null;
    public static int cKT = 2516;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String kkcLAG = null;
    static String mhfEnr = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String mveeCw = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String nRXMNT = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tCDWeM = null;
    private static final int tTEwrp = 1;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String tUmBwb;
    private final FvPeW DsRkYg;
    private WeakReference<View> ELBjvh;
    private Gmxatn ksBJmZ = null;
    private final ConcurrentLinkedQueue<KAvOsh> QdRqS = new ConcurrentLinkedQueue<>();

    public class CncMlZ implements Runnable {
        public static int LZd = 2470;
        public static int MCz = 7255;
        final /* synthetic */ Activity JHHHiF;
        final /* synthetic */ Gmxatn cIYrsK;

        public CncMlZ(Activity activity, Gmxatn gmxatn) {
            this.JHHHiF = activity;
            this.cIYrsK = gmxatn;
        }

        @Override // java.lang.Runnable
        public void run() {
            UvnNqk.GVBefr(this.JHHHiF, this.cIYrsK);
            if ((LZd ^ 2470) != 0) {
                while (true) {
                    int i = LZd;
                    int i2 = i + 13;
                    if (i2 != 76) {
                        if (i2 == 230) {
                            LZd = ((i >> 19) ^ 4533) % 24;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                LZd = (LZd % 42) % 11;
            }
            UvnNqk uvnNqk = UvnNqk.this;
            if ((MCz ^ 7255) == 0) {
                uvnNqk.ksBJmZ = null;
                UvnNqk.this.QdRqS.clear();
                return;
            }
            if ((LZd ^ 2470) == 0) {
                while (true) {
                    int i3 = MCz;
                    if (i3 + 13 == 73) {
                        MCz = (i3 ^ 5297) % FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS;
                        if ((LZd ^ 2470) != 0) {
                            break;
                        }
                    }
                }
            }
            while (true) {
                int i4 = LZd;
                int i5 = i4 + 39;
                if (i5 == 59) {
                    LZd = (i4 ^ 4300) + i4;
                } else if (i5 != 198) {
                }
                LZd = (LZd * 40) >> 114;
            }
        }
    }

    public class Gmxatn extends View {

        /* JADX INFO: Incorrect field signature: Lint; */
        static String DdZcUZ = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String EvnQln = null;
        public static int clT = 4855;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String mYhwiY = null;
        static String mhfEnr = null;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String zdHUE = null;
        public static int zkf = 3080;

        static {
            mjt(false);
            mhfEnr = DdZcUZ;
        }

        public Gmxatn(Context context) {
            super(context);
            String strIntern = DdZcUZ.intern();
            String strIntern2 = zdHUE.intern();
            if (zkf <= 3079) {
                while (true) {
                    int i = zkf;
                    int i2 = i + 13;
                    if (i2 == 63) {
                        while (true) {
                            zkf = ((zkf >> 27) ^ 1432) % 48;
                        }
                    } else if (i2 == 194) {
                        zkf = ((i ^ 1553) + i) ^ 2176;
                        break;
                    } else if (i2 == 245) {
                        zkf = ((i % 42) % 56) ^ 1539;
                    }
                }
            }
            LogBridge.d(strIntern, String.format(strIntern2, context, this));
        }

        public static /* synthetic */ void mjt(boolean z) {
            int i;
            int i2;
            int i3;
            int i4;
            DdZcUZ = IiikXx.xXYjpf("ÙÛÞ KSÂL÷Ð¤", ((BehavioSecCollector.AnonymousClass1.nYparl >>> 16) & 65535) ^ 2240);
            int i5 = (BehavioSecCollector.AnonymousClass1.WhQbjV & 65535) ^ 1600;
            if ((clT ^ 4855) != 0) {
                do {
                    i = clT + 13;
                    if (i == 35) {
                        while (true) {
                            clT = (clT % 74) ^ 5387;
                            if ((zkf ^ 3080) != 0) {
                                do {
                                    int i6 = zkf;
                                    i2 = i6 + 39;
                                    if (i2 == 75) {
                                        zkf = ((i6 >> 72) + i6) ^ 4380;
                                    }
                                } while (i2 != 181);
                            }
                        }
                        while (true) {
                            zkf ^= 163;
                        }
                    }
                } while (i != 55);
                while (true) {
                    clT = ((clT % 69) ^ 2910) * 87;
                    if ((zkf ^ 3080) != 0) {
                        do {
                            i3 = zkf;
                            i4 = i3 + 52;
                            if (i4 == 65) {
                                break;
                            }
                        } while (i4 != 255);
                        zkf = i3 * 825;
                    }
                }
                while (true) {
                    zkf = zkf + i3 + i3;
                }
            } else {
                zdHUE = IiikXx.TRcVXj("ÿ°ñ\u0010E(NEÀ\u0099\u009eî\u0017vjß\u008c ¦\u001b&\u0001th", i5);
                mYhwiY = IiikXx.NXZzvb("Q\u009e\u001d\u0096à³\u001a50ýoum½\f\u001d Ô\u0003", 204);
                int i7 = BehavioSecCollector.AnonymousClass1.MUPKpU;
                if ((zkf ^ 3080) == 0) {
                    EvnQln = IiikXx.uwTqVV("W¦\u0007[ñí@7¦\u0095õØ\\\n\u0091\u0089¼¼Ì\u0093\u009ad\u009dæ, \u009bN\tE\u0013¿êÍÉq\u0097\u0002h¡Ùê\u009evù\"", ((i7 >>> 16) & 65535) ^ 28675);
                    return;
                }
                while (true) {
                    int i8 = zkf;
                    int i9 = i8 + 91;
                    if (i9 != 32) {
                        if (i9 == 206) {
                            zkf = (i8 + i8) ^ 4389;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    zkf = (zkf >> 42) * 2592;
                }
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            LogBridge.d(DdZcUZ.intern(), mYhwiY.intern() + motionEvent);
            if (motionEvent.getAction() == 4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                double pressure = motionEvent.getPressure();
                ConcurrentLinkedQueue concurrentLinkedQueue = UvnNqk.this.QdRqS;
                FvPeW fvPeW = UvnNqk.this.DsRkYg;
                BfzgOr.WHCdUr wHCdUr = BfzgOr.WHCdUr.DOWN;
                concurrentLinkedQueue.add(new KAvOsh(jUptimeMillis, pressure, fvPeW.getAlStats(wHCdUr), UvnNqk.this.DsRkYg.getGyStats(wHCdUr), UvnNqk.this.DsRkYg.getMgStats(wHCdUr)));
                LogBridge.d(DdZcUZ.intern(), String.format(EvnQln.intern(), Long.valueOf(jUptimeMillis), Double.valueOf(pressure), Integer.valueOf(UvnNqk.this.QdRqS.size())));
                if (UvnNqk.this.QdRqS.size() > 1) {
                    UvnNqk.this.QdRqS.remove();
                }
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    public static class KAvOsh {
        public static int XBx = 6415;
        public static int cPh = 1235;
        private final Kgtxkv GgiGPH;
        private final double RLdWkA;
        private final long RZQEss;
        private final Kgtxkv bskDpD;
        private final Kgtxkv mHPLJp;

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public KAvOsh(long r3, double r5, UjDApXYJO.Kgtxkv r7, UjDApXYJO.Kgtxkv r8, UjDApXYJO.Kgtxkv r9) {
            /*
                Method dump skipped, instruction units count: 296
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UvnNqk.KAvOsh.<init>(long, double, UjDApXYJO.Kgtxkv, UjDApXYJO.Kgtxkv, UjDApXYJO.Kgtxkv):void");
        }

        public long RaURQt() {
            return this.RZQEss;
        }

        public Kgtxkv kAUPqb() {
            return this.bskDpD;
        }

        public Kgtxkv nFBPlT() {
            return this.mHPLJp;
        }

        public Kgtxkv nbzKOe() {
            return this.GgiGPH;
        }

        public double tnQhRm() {
            return this.RLdWkA;
        }
    }

    public class WATvjz implements Runnable {
        public static int FFg = 8034;
        public static int Lge = 9061;
        final /* synthetic */ Activity JHHHiF;
        final /* synthetic */ View tYfYBB;

        public WATvjz(Activity activity, View view) {
            int i;
            int i2;
            this.JHHHiF = activity;
            if ((FFg ^ 8034) != 0) {
                while (true) {
                    i = FFg;
                    int i3 = i + 13;
                    if (i3 == 24) {
                        int i4 = Lge;
                        if ((i4 ^ 9061) != 0) {
                            do {
                                i2 = Lge;
                            } while (i2 + 78 != 89);
                            while (true) {
                                Lge = (Lge * 1743) + i2;
                            }
                        } else {
                            int i5 = (i >> 28) >> 29;
                            if ((i4 ^ 9061) != 0) {
                                while (true) {
                                    int i6 = Lge;
                                    int i7 = i6 + 130;
                                    if (i7 == 33) {
                                        Lge = (i6 ^ 1149) >> 46;
                                    } else if (i7 == 178) {
                                        break;
                                    }
                                }
                                while (true) {
                                    Lge = (Lge >> 52) % 26;
                                }
                            } else {
                                FFg = i5 % 114;
                            }
                        }
                    } else if (i3 == 180) {
                        FFg = b0.x(i, FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, 97, i);
                        if ((Lge ^ 9061) != 0) {
                            while (true) {
                                int i8 = Lge;
                                if (i8 + 26 == 57) {
                                    Lge = (i8 * 31) + i8;
                                }
                            }
                        }
                    } else if (i3 == 211) {
                        break;
                    }
                }
                int i9 = FFg * 122;
                if ((Lge ^ 9061) != 0) {
                    while (Lge + 104 != 56) {
                    }
                    while (true) {
                        Lge = ((Lge % 6) >> 18) ^ 4502;
                    }
                } else {
                    FFg = (i9 + i) * 37;
                }
            }
            this.tYfYBB = view;
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
        
            r0 = UjDApXYJO.UvnNqk.WATvjz.FFg + r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
        
            if ((UjDApXYJO.UvnNqk.WATvjz.Lge ^ 9061) == 0) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0079, code lost:
        
            r7 = UjDApXYJO.UvnNqk.WATvjz.Lge + 91;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
        
            if (r7 == 30) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0083, code lost:
        
            if (r7 == 176) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0086, code lost:
        
            UjDApXYJO.UvnNqk.WATvjz.Lge = (UjDApXYJO.UvnNqk.WATvjz.Lge * 99) % 97;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
        
            UjDApXYJO.UvnNqk.WATvjz.Lge = (UjDApXYJO.UvnNqk.WATvjz.Lge ^ 5485) * 52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
        
            UjDApXYJO.UvnNqk.WATvjz.FFg = r0 * 3654;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 222
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UvnNqk.WATvjz.run():void");
        }
    }

    static {
        int i;
        int i2;
        if ((2516 ^ 2516) == 0) {
            Mst(false);
            mhfEnr = tUmBwb;
            return;
        }
        do {
            i = cKT;
            i2 = i + 13;
            if (i2 != 44) {
                if (i2 == 184) {
                    cKT = ((cKT ^ 1691) % 39) % 95;
                }
            }
            while (true) {
                cKT = ((cKT * 87) ^ 5274) + i;
                cKT = ((cKT ^ 1691) % 39) % 95;
            }
        } while (i2 != 345);
        while (true) {
            cKT = ((cKT * 18) + i) ^ 4236;
        }
    }

    public UvnNqk(FvPeW fvPeW) {
        LogBridge.d(tUmBwb.intern(), nRXMNT.intern());
        this.DsRkYg = fvPeW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void GVBefr(Activity activity, Gmxatn gmxatn) {
        try {
            Object systemService = activity.getSystemService(tCDWeM.intern());
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null) {
                LogBridge.d(tUmBwb.intern(), String.format(GtXZdP.intern(), gmxatn, activity));
                windowManager.removeView(gmxatn);
            }
        } catch (Exception e) {
            LogBridge.w(tUmBwb.intern(), kkcLAG.intern() + e.getMessage());
        }
    }

    public static /* synthetic */ void Mst(boolean z) {
        tUmBwb = IiikXx.TRcVXj("-|o\u0097\u0017Ð\u0082", 0);
        GuQzOV = IiikXx.NXZzvb("\u0018\u008c\u0016`×K\u0005xëA\u009eQD\u0095ú\u0015õóÇÂô½¯µ[qßÏ´Å\u008a", 0);
        RAjdgK = IiikXx.uwTqVV("\u0087sPÜ\u0081áÙ\u0098;¸Ýt~Í\u0096p\u0013n^\u008e\u0083\u001e\u000e\u001e\u0011F\u0013NûK\"ésKÝ\u0080Ä\u0085+|QS½\n\u008e½!U", 0);
        YFKvOT = IiikXx.xXYjpf("\u0093ò\u00894ä\u0002\u0080\u0017»'#ú¯¸\u009a", 0);
        mveeCw = IiikXx.TRcVXj("\rrNR\u0095ìÑ0e'ôLn\u0096KÑO\u0086.\u0002³ü@LgûQv\u009eâ¨\u0082y\u001a", 8);
        bMRUlq = IiikXx.NXZzvb("é5\u0095r>/z2ñ\u0010\u008f\\U¥0\u0007\u001b\u0095\u0088[Q®a@é*¯l.\u008b\u0093Þ\u0001ß¶õA\n\u0094ÂP¨\u001aa9\u0084\u0099²a¯è¾\u001c\u009f\u008bºRÖ°\u0080\u0004*é¶)òÅ\u0094þc¼çj\u008cê", (BehavioSecCollector.AnonymousClass1.nYparl & 65535) ^ 12186);
        bMSWKF = IiikXx.uwTqVV("\u001a¨8\u0089&?Ztâ=\u0002×½\u0015\u0000\u0014¤|)% \u008c\u0099áÿ\u0011 bÈF\u007f[¾\u0002\u001c\u009b\r\u001afM\u008fÈ", 49);
        RZvbNr = IiikXx.xXYjpf("J.**õßí&RK ä¾\u0005'&4\u009aÛæÓ\f\u008e³\u000fÇ\u0082QK\u0015\u009aÂv\u0097Îë\u00966\u0093", 23);
        GBGisD = IiikXx.TRcVXj("Å\u001a¦Ê\u009dä¹¸}ÿld\u0096\u000es¸ÛÎñ@)C^ªØ\u0080\u00038TsÆïè¾\u0016\n DE\u008eÙ\u0095", 48);
        nRXMNT = IiikXx.NXZzvb("³ÒWÓ", 115);
        kkcLAG = IiikXx.uwTqVV("²%Æ\u0013Z\u0013o|½\u001aßõ]8aw\u0087p", 95);
        GtXZdP = IiikXx.xXYjpf("!7{BM7èÄ^èrT*\\æ\u001f4b#n+dåí\u0086ª+V", 63);
        tCDWeM = IiikXx.TRcVXj("\u0084Åºª\u001d\"", 94);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RXFEcZ(Activity activity, View view) {
        IBinder windowToken;
        String strIntern;
        String str;
        Gmxatn gmxatn = this.ksBJmZ;
        if (gmxatn != null) {
            GVBefr(activity, gmxatn);
        }
        try {
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                if (view != null) {
                    windowToken = view.getWindowToken();
                } else {
                    view = null;
                    windowToken = null;
                }
                if (windowToken == null) {
                    windowToken = activity.getWindow().getDecorView().getRootView().getWindowToken();
                }
                if (windowToken == null) {
                    strIntern = tUmBwb.intern();
                    str = String.format(bMSWKF.intern(), view);
                } else {
                    LogBridge.d(tUmBwb.intern(), String.format(GBGisD.intern(), view, windowToken));
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1000, 262200, BehavioSecCollector.AnonymousClass1.nZAVfB ^ (-2061527589));
                    layoutParams.gravity = (BehavioSecCollector.AnonymousClass1.nYparl & 255) ^ 174;
                    layoutParams.width = 1;
                    layoutParams.height = 1;
                    if (Build.VERSION.SDK_INT > (((BehavioSecCollector.AnonymousClass1.pEzAPf >>> 24) & 255) ^ 55)) {
                        layoutParams.alpha = BitmapDescriptorFactory.HUE_RED;
                    }
                    layoutParams.token = windowToken;
                    Object systemService = activity.getSystemService(tCDWeM.intern());
                    WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                    if (windowManager != null) {
                        Gmxatn gmxatn2 = new Gmxatn(activity);
                        windowManager.addView(gmxatn2, layoutParams);
                        LogBridge.d(tUmBwb.intern(), String.format(mveeCw.intern(), gmxatn2, view));
                        this.ksBJmZ = gmxatn2;
                        return;
                    }
                    strIntern = tUmBwb.intern();
                    str = String.format(RZvbNr.intern(), view);
                }
                LogBridge.w(strIntern, str);
                this.ELBjvh = null;
                return;
            }
            LogBridge.d(tUmBwb.intern(), String.format(bMRUlq.intern(), activity));
        } catch (Exception e) {
            LogBridge.w(tUmBwb.intern(), YFKvOT.intern() + e.getMessage());
        }
    }

    public int GNMuZI() {
        return this.QdRqS.size();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final synchronized void JOuTsR(android.app.Activity r9, android.view.View r10) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.UvnNqk.JOuTsR(android.app.Activity, android.view.View):void");
    }

    public final synchronized void RqlBqI(Activity activity) {
        this.ELBjvh = null;
        Gmxatn gmxatn = this.ksBJmZ;
        if (gmxatn == null) {
            return;
        }
        if (activity != null) {
            activity.runOnUiThread(new CncMlZ(activity, gmxatn));
        } else {
            this.QdRqS.clear();
            this.ksBJmZ = null;
        }
    }

    public KAvOsh mqLfXd() {
        return this.QdRqS.peek();
    }

    public KAvOsh tXtJCk() {
        return this.QdRqS.poll();
    }
}
