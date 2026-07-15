package UjDApXYJO;

import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.behaviosec.android.BehavioSecCollector;
import com.behaviosec.android.LogBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
class MZBFZU {

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DBiltu = null;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String DqSiFx = null;
    public static int MQa = 4299;
    static final int UYMXX = 20;
    private static String mhfEnr = null;
    public static int rVx = 7841;
    private static final long tPJUCf = 60000;
    private final boolean RGbFFn;
    private String brOTUR;
    private final int cBicZG;
    private boolean cJDWTu;
    private boolean tZNndK;
    private final List<MiFwA> tbmKpc = new ArrayList();
    private final List<JSONArray> mOUslu = new ArrayList(((BehavioSecCollector.AnonymousClass1.pEzAPf >>> 8) & 255) ^ 36);
    private final EIelt GlwbtW = new EIelt();
    private final Kgtxkv kPYkED = new Kgtxkv(tPJUCf);
    private final Kgtxkv cbqCsp = new Kgtxkv(tPJUCf);

    static {
        kWE(false);
        mhfEnr = DBiltu;
    }

    public MZBFZU(String str, int i, boolean z) {
        LogBridge.d(DBiltu.intern(), String.format(DqSiFx.intern(), str, Integer.valueOf(i), Boolean.valueOf(z)));
        this.brOTUR = str;
        this.cBicZG = i;
        this.tZNndK = false;
        this.RGbFFn = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c5, code lost:
    
        UjDApXYJO.MZBFZU.rVx = ((UjDApXYJO.MZBFZU.rVx % 112) >> 104) >> 27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d5, code lost:
    
        r7 = (UjDApXYJO.MZBFZU.rVx >> 73) ^ 2457;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void kWE(boolean r7) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MZBFZU.kWE(boolean):void");
    }

    public void DiOkqW() {
        synchronized (this.tbmKpc) {
            this.tbmKpc.clear();
        }
        synchronized (this.mOUslu) {
            this.mOUslu.clear();
            this.cJDWTu = false;
        }
        this.GlwbtW.DiOkqW();
        cgmUKX();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if ((r0 ^ 7841) != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        r3 = UjDApXYJO.MZBFZU.MQa;
        r4 = r3 + 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r4 == 70) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        if (r4 == 190) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r4 == 360) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        r3 = ((r3 % com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) >> 39) % 95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        UjDApXYJO.MZBFZU.MQa = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0046, code lost:
    
        r3 = r3 * 194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        UjDApXYJO.MZBFZU.MQa = (r3 + r3) >> 79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if ((UjDApXYJO.MZBFZU.rVx ^ 7841) == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        r3 = UjDApXYJO.MZBFZU.rVx;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        if ((r3 + 26) == 86) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        UjDApXYJO.MZBFZU.rVx = (r3 + r3) >> 89;
     */
    /* JADX WARN: Path cross not found for [B:51:?, B:49:?], limit reached: 49 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x005d -> B:17:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void DuDBYM(android.hardware.SensorManager r4, android.hardware.SensorEventListener r5) {
        /*
            r3 = this;
            int r0 = UjDApXYJO.MZBFZU.rVx
            r1 = r0 ^ 7841(0x1ea1, float:1.0988E-41)
            if (r1 == 0) goto L21
        L6:
            int r3 = UjDApXYJO.MZBFZU.rVx
            int r4 = r3 + 13
            r1 = 27
            if (r4 == r1) goto L13
            r3 = 103(0x67, float:1.44E-43)
            if (r4 == r3) goto L1b
            goto L6
        L13:
            r3 = r3 ^ 1829(0x725, float:2.563E-42)
            int r3 = r3 % 49
            int r3 = r3 * 59
        L19:
            UjDApXYJO.MZBFZU.rVx = r3
        L1b:
            int r3 = UjDApXYJO.MZBFZU.rVx
            int r3 = r3 >> 21
            int r3 = r3 * r1
            goto L19
        L21:
            int r1 = UjDApXYJO.MZBFZU.MQa
            r2 = 4298(0x10ca, float:6.023E-42)
            if (r1 > r2) goto L63
            r3 = r0 ^ 7841(0x1ea1, float:1.0988E-41)
            if (r3 == 0) goto L2c
            goto L54
        L2c:
            int r3 = UjDApXYJO.MZBFZU.MQa
            int r4 = r3 + 13
            r5 = 70
            if (r4 == r5) goto L49
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 == r5) goto L46
            r5 = 360(0x168, float:5.04E-43)
            if (r4 == r5) goto L3d
            goto L2c
        L3d:
            int r3 = r3 % 109
            int r3 = r3 >> 39
            int r3 = r3 % 95
        L43:
            UjDApXYJO.MZBFZU.MQa = r3
            goto L2c
        L46:
            int r3 = r3 * 194
            goto L43
        L49:
            int r3 = r3 + r3
            int r3 = r3 >> 79
            UjDApXYJO.MZBFZU.MQa = r3
            int r3 = UjDApXYJO.MZBFZU.rVx
            r3 = r3 ^ 7841(0x1ea1, float:1.0988E-41)
            if (r3 == 0) goto L2c
        L54:
            int r3 = UjDApXYJO.MZBFZU.rVx
            int r4 = r3 + 26
            r5 = 86
            if (r4 == r5) goto L5d
            goto L54
        L5d:
            int r3 = r3 + r3
            int r3 = r3 >> 89
            UjDApXYJO.MZBFZU.rVx = r3
            goto L2c
        L63:
            int r0 = r3.cBicZG
            android.hardware.Sensor r0 = r4.getDefaultSensor(r0)
            r1 = 1
            boolean r4 = r4.registerListener(r5, r0, r1)
            r3.tZNndK = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MZBFZU.DuDBYM(android.hardware.SensorManager, android.hardware.SensorEventListener):void");
    }

    public Kgtxkv DxpZan() {
        return this.cbqCsp.kTLZU();
    }

    public JSONArray GUBDcs() {
        synchronized (this.mOUslu) {
            try {
                if (!this.cJDWTu) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray();
                Iterator<JSONArray> it = this.mOUslu.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                this.mOUslu.clear();
                synchronized (this.tbmKpc) {
                    this.tbmKpc.clear();
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void JOuTsR(SensorEvent sensorEvent, boolean z) {
        if (this.RGbFFn) {
            synchronized (this.tbmKpc) {
                this.tbmKpc.add(new MiFwA(sensorEvent));
            }
        }
        if (z) {
            synchronized (this.GlwbtW) {
                this.GlwbtW.JOuTsR(sensorEvent);
            }
        }
        this.kPYkED.JOuTsR(sensorEvent);
        this.cbqCsp.JOuTsR(sensorEvent);
    }

    public void Ytnhwh() {
        synchronized (this.mOUslu) {
            try {
                this.mOUslu.add(this.GlwbtW.eNTxh());
                if (this.mOUslu.size() > (((BehavioSecCollector.AnonymousClass1.hBAwwY >>> 24) & 255) ^ 85)) {
                    this.mOUslu.remove(0);
                }
                this.cJDWTu = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void cGKVlp(SensorManager sensorManager, SensorEventListener sensorEventListener) {
        sensorManager.unregisterListener(sensorEventListener);
        this.tZNndK = false;
    }

    public Kgtxkv cTbIA() {
        return this.kPYkED.kTLZU();
    }

    public String cgKlPa() {
        return this.brOTUR;
    }

    public void cgmUKX() {
        this.kPYkED.DiOkqW();
        this.cbqCsp.DiOkqW();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        UjDApXYJO.MZBFZU.rVx = ((UjDApXYJO.MZBFZU.rVx * com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) ^ 3338) + r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int kUauIj() {
        /*
            r2 = this;
            boolean r0 = r2.tZNndK
            if (r0 == 0) goto L62
            int r2 = r2.cBicZG
            int r0 = UjDApXYJO.MZBFZU.MQa
            r1 = 4298(0x10ca, float:6.023E-42)
            if (r0 > r1) goto L61
        Lc:
            int r2 = UjDApXYJO.MZBFZU.MQa
            int r0 = r2 + 26
            r1 = 71
            if (r0 == r1) goto L25
            r1 = 189(0xbd, float:2.65E-43)
            if (r0 == r1) goto L19
            goto Lc
        L19:
            r0 = r2 ^ 5422(0x152e, float:7.598E-42)
            int r0 = r0 + r2
            UjDApXYJO.MZBFZU.MQa = r0
            int r2 = UjDApXYJO.MZBFZU.rVx
            r2 = r2 ^ 7841(0x1ea1, float:1.0988E-41)
            if (r2 == 0) goto Lc
            goto L31
        L25:
            int r2 = r2 >> 38
            int r2 = r2 % 37
            UjDApXYJO.MZBFZU.MQa = r2
            int r2 = UjDApXYJO.MZBFZU.rVx
            r0 = 7840(0x1ea0, float:1.0986E-41)
            if (r2 > r0) goto Lc
        L31:
            int r2 = UjDApXYJO.MZBFZU.rVx
            int r0 = r2 + 39
            r1 = 3
            if (r0 == r1) goto L5c
            r1 = 131(0x83, float:1.84E-43)
            if (r0 == r1) goto L4e
            r1 = 182(0xb6, float:2.55E-43)
            if (r0 == r1) goto L55
            r1 = 293(0x125, float:4.1E-43)
            if (r0 == r1) goto L45
            goto L31
        L45:
            int r0 = r2 % 126
            r0 = r0 ^ 5319(0x14c7, float:7.454E-42)
            int r0 = r0 % 26
        L4b:
            UjDApXYJO.MZBFZU.rVx = r0
            goto L5c
        L4e:
            r0 = r2 ^ 4558(0x11ce, float:6.387E-42)
            int r0 = r0 % 23
        L52:
            int r0 = r0 + r2
            UjDApXYJO.MZBFZU.rVx = r0
        L55:
            int r0 = UjDApXYJO.MZBFZU.rVx
            int r0 = r0 * 111
            r0 = r0 ^ 3338(0xd0a, float:4.678E-42)
            goto L52
        L5c:
            int r0 = UjDApXYJO.MZBFZU.rVx
            int r0 = r0 + r2
            int r0 = r0 + r2
            goto L4b
        L61:
            return r2
        L62:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MZBFZU.kUauIj():int");
    }

    public JSONArray mmkDNX() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.tbmKpc) {
            try {
                for (MiFwA miFwA : this.tbmKpc) {
                    jSONArray.put(new JSONArray().put(miFwA.mFrYDE()).put(miFwA.ciYSVG()));
                }
                this.tbmKpc.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }
}
