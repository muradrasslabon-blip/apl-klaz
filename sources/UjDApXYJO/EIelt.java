package UjDApXYJO;

import UjDApXYJO.Gzvbel;
import android.hardware.SensorEvent;
import android.os.SystemClock;
import androidx.camera.camera2.adapter.b0;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
class EIelt {
    private static final int GpRJMs = 0;
    private static final float GvjLcX = 50.0f;
    private static final int Lklntz = 3;
    public static int XQH = 6468;
    public static int Xqt = 7874;
    private static final int YezsaF = 1;
    private static final float bFWnlj = 0.02f;
    private static final int tBILke = 2;
    private long GbQBWH;
    final GRMbTt[] JEgXZE;
    final GRMbTt[] mDaBHZ;
    final GRMbTt[] nbRQkq;
    CSXFLg DnZhYU = new CSXFLg(GvjLcX, Gzvbel.GLwjdE.HIGH_PASS);
    CSXFLg kRCnbM = new CSXFLg(GvjLcX, Gzvbel.GLwjdE.LOW_PASS);

    public EIelt() {
        GRMbTt[] gRMbTtArr = new GRMbTt[3];
        this.nbRQkq = gRMbTtArr;
        GRMbTt[] gRMbTtArr2 = new GRMbTt[3];
        this.JEgXZE = gRMbTtArr2;
        GRMbTt[] gRMbTtArr3 = new GRMbTt[3];
        this.mDaBHZ = gRMbTtArr3;
        YSNrWX(gRMbTtArr);
        YSNrWX(gRMbTtArr2);
        YSNrWX(gRMbTtArr3);
        this.GbQBWH = SystemClock.uptimeMillis();
    }

    private void DiOkqW(GRMbTt[] gRMbTtArr) {
        gRMbTtArr[0].DiOkqW();
        if ((Xqt ^ 7874) == 0) {
            gRMbTtArr[1].DiOkqW();
            gRMbTtArr[2].DiOkqW();
            return;
        }
        while (true) {
            int i = Xqt;
            int i2 = i + 13;
            if (i2 == 58) {
                Xqt = i * 5106;
            } else if (i2 == 71) {
                Xqt = (i * 8) + i;
            }
        }
    }

    private void JOuTsR(GRMbTt[] gRMbTtArr, float[] fArr) {
        int i;
        int i2;
        int i3;
        kaZaRe(fArr[0], gRMbTtArr[0]);
        if (Xqt <= 7873) {
            do {
                i = Xqt;
                i2 = i + 52;
                if (i2 == 80) {
                    Xqt = (i % 63) >> FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
                } else if (i2 != 190) {
                }
                i3 = (Xqt % 95) % 92;
                break;
            } while (i2 != 368);
            i3 = ((i * 86) + i) ^ 1984;
            Xqt = i3;
        }
        if (fArr.length > 1) {
            kaZaRe(fArr[1], gRMbTtArr[1]);
        }
        if (fArr.length > 2) {
            kaZaRe(fArr[2], gRMbTtArr[2]);
        }
    }

    private void YSNrWX(GRMbTt[] gRMbTtArr) {
        gRMbTtArr[0] = new GRMbTt();
        gRMbTtArr[1] = new GRMbTt();
        gRMbTtArr[2] = new GRMbTt();
    }

    private void kaZaRe(float f, GRMbTt gRMbTt) {
        int i;
        int i2;
        int i3;
        if (Float.isNaN(f)) {
            return;
        }
        boolean zIsInfinite = Float.isInfinite(f);
        if ((Xqt ^ 7874) == 0) {
            if (zIsInfinite) {
                return;
            }
            if (XQH <= 6467) {
                while (true) {
                    i = XQH;
                    int i4 = i + 26;
                    if (i4 == 70) {
                        XQH = (i ^ 2176) + i;
                        if ((Xqt ^ 7874) != 0) {
                            while (true) {
                                int i5 = Xqt;
                                int i6 = i5 + 39;
                                if (i6 != 2) {
                                    if (i6 == 46) {
                                        Xqt = (i5 + i5) * 88;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            Xqt = (Xqt >> 29) >> 50;
                        }
                    } else if (i4 == 83) {
                        break;
                    }
                }
                XQH = (i * 96) % 26;
            }
            gRMbTt.JOuTsR(Math.abs(f));
            return;
        }
        do {
            i2 = Xqt;
            i3 = i2 + 26;
            if (i3 == 13) {
                while (true) {
                    Xqt = b0.l(Xqt, 95, 86, i2);
                }
            }
        } while (i3 != 168);
        while (true) {
            Xqt = b0.A(Xqt, i2, i2, 88);
        }
    }

    public synchronized JSONArray eNTxh() {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        jSONArray.put(this.GbQBWH);
        jSONArray.put(this.nbRQkq[0].EVjXde());
        jSONArray.put(this.nbRQkq[1].EVjXde());
        jSONArray.put(this.nbRQkq[2].EVjXde());
        jSONArray.put(this.JEgXZE[0].EVjXde());
        jSONArray.put(this.JEgXZE[1].EVjXde());
        jSONArray.put(this.JEgXZE[2].EVjXde());
        jSONArray.put(this.mDaBHZ[0].EVjXde());
        jSONArray.put(this.mDaBHZ[1].EVjXde());
        jSONArray.put(this.mDaBHZ[2].EVjXde());
        DiOkqW();
        return jSONArray;
    }

    public synchronized void DiOkqW() {
        DiOkqW(this.nbRQkq);
        DiOkqW(this.JEgXZE);
        DiOkqW(this.mDaBHZ);
        this.DnZhYU.DiOkqW();
        this.kRCnbM.DiOkqW();
        this.GbQBWH = SystemClock.uptimeMillis();
    }

    public synchronized void JOuTsR(float[] fArr) {
        JOuTsR(this.nbRQkq, fArr);
        JOuTsR(this.JEgXZE, this.DnZhYU.Ldjqix(fArr));
        JOuTsR(this.mDaBHZ, this.kRCnbM.Ldjqix(fArr));
    }

    public void JOuTsR(SensorEvent sensorEvent) {
        JOuTsR(sensorEvent.values);
    }
}
