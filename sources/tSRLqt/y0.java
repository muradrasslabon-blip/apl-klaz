package tSRLqt;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Timer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class y0 {
    public static int x = 7879;
    public static int y = 1272;
    public String a;
    public String e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public String k;
    public String l;
    public long m;
    public String n;
    public int o;
    public int p;
    public long q;
    public static final Locale z = Locale.US;
    public static final y0 A = new y0();
    public int d = -1;
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public ArrayList t = new ArrayList();
    public String u = "";
    public String v = "";
    public int w = 0;
    public int b = 0;
    public int c = 0;

    public static y0 c() {
        return A;
    }

    public final void a(int i, long j) {
        if (j > 0) {
            try {
                new Timer().schedule(new x0(this, i, 0), j);
            } catch (IllegalArgumentException e) {
                IeltIF.a.c(j1.a("qrO"), j1.a("de{jEvHLD\u0013") + e, new Throwable[0]);
            }
        }
    }

    public String b() {
        return this.a + j1.a("\u000eBzb\u001aeDWuYIUO@_\u0014wI^m=CVX\u0017IW@");
    }

    public final void d(int i, long j) {
        if (j > 0) {
            try {
                new Timer().schedule(new x0(this, i, 1), j);
            } catch (IllegalArgumentException e) {
                IeltIF.a.c(j1.a("qrO"), j1.a("de{jEvHLD\u0013") + e, new Throwable[0]);
            }
        }
    }

    public final synchronized String e() {
        if (this.d == 0) {
            return "";
        }
        if (this.v.length() != 0) {
            int i = this.w + 1;
            this.w = i;
            if (i >= this.i * 0.9d) {
                d(0, 100L);
            }
            return this.v;
        }
        if (this.u.length() != 0) {
            return this.u;
        }
        i iVar = i.j;
        iVar.getClass();
        String str = "";
        try {
            SharedPreferences sharedPreferencesC = iVar.c();
            if (sharedPreferencesC != null) {
                String string = sharedPreferencesC.getString(j1.a("QroPGgRSEG[B"), null);
                if (string != null) {
                    str = string;
                }
            }
        } catch (Exception e) {
            IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("Fxl_ZUsFYYGI]H\fN{SKxtY]]"), e);
        }
        return str;
    }

    public final Boolean f(JSONObject jSONObject, int i) {
        try {
            this.d = jSONObject.getInt(j1.a("Lr|j"));
            this.e = jSONObject.getString(j1.a("OrvlP"));
            this.f = jSONObject.getLong(j1.a("Uit"));
            this.g = jSONObject.getLong(j1.a("Et~i\\aTO^P"));
            this.h = jSONObject.getLong(j1.a("UtujZwU"));
            if (i == 0) {
                this.i = jSONObject.getLong(ApsMetricsDataMap.APSMETRICS_FIELD_NAME);
            }
            this.j = jSONObject.getLong(j1.a("RBlfXgNV^"));
            this.k = jSONObject.getString(j1.a("Bu}l^qTN"));
            if (this.d != 0) {
                j1.a("dsymYgE");
                this.c = 0;
                this.m = SystemClock.uptimeMillis();
                this.n = this.l + this.m + this.e;
                this.u = this.l + ";" + this.m + ";" + this.e + ";" + this.g + ";" + this.k;
                this.q = SystemClock.uptimeMillis();
                this.o = 0;
                if (this.b == 2) {
                    IeltIF.a.e(j1.a("qrO"), j1.a("b|vlPn\u0001dO]\bwO_MFp"), new Throwable[0]);
                    h();
                    return Boolean.TRUE;
                }
                a(i, 100L);
            } else {
                k(0);
                j1.a("etknWnDG");
            }
            if (i == 0) {
                d(i, this.f * 1000);
            }
            return Boolean.TRUE;
        } catch (Exception e) {
            IeltIF.a.c(j1.a("qrO"), j1.a("de{jEvHLD\u0013") + e, new Throwable[0]);
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    public void g(String str) {
        IeltIF.a.c(j1.a("qrO"), j1.a("doj`G8\u0001").concat(str), new Throwable[0]);
    }

    public void i() {
        i iVar = i.j;
        String str = this.v;
        synchronized (iVar) {
            SharedPreferences sharedPreferencesC = iVar.c();
            if (sharedPreferencesC == null) {
                return;
            }
            try {
                sharedPreferencesC.edit().putString(j1.a("QroPGgRSEG[B"), str).apply();
            } catch (Exception e) {
                IeltIF.a.c(j1.a("rxv|ZpeB^HkFMEI"), j1.a("R|njemvqOZXH@^I\u000bfHMmpD[\\T"), e);
            }
        }
    }

    public final void k(int i) {
        synchronized (this) {
            this.b = i;
        }
    }

    public final void l() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.u);
            sb.append(";");
            Iterator it = this.r.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(";");
            Iterator it2 = this.s.iterator();
            while (it2.hasNext()) {
                sb.append((Long) it2.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(";");
            Iterator it3 = this.t.iterator();
            while (it3.hasNext()) {
                sb.append((Integer) it3.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            synchronized (this) {
                this.v = sb.toString();
                this.w = 0;
            }
            IeltIF.a.d(j1.a("qrO"), j1.a("qrO/qcUB\u0010\t") + this.v, new Throwable[0]);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.m;
            IeltIF.a.d(j1.a("qrO"), j1.a("utuj\u0015v@HOG\bSA\r_DoFK(P_e\u0013YQY[RXR\\W\u001b ") + jUptimeMillis + j1.a("Ln"), new Throwable[0]);
            j1.a("rrtyPf\u0001JD\t");
            j1.a("Ln");
        } catch (Exception e) {
            s0.a(e);
        }
    }

    public final void m() {
        this.o = 0;
        this.p = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        h();
    }

    public void h() {
    }

    public void j(int i) {
    }
}
