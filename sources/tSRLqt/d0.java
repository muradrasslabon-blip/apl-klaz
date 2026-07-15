package tSRLqt;

import android.os.Handler;
import android.os.Looper;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 {
    public static String d = j1.a("de{jEvHLD\u0013");
    public static String e = j1.a("bD^APvVLXB{B\\[EHfdO{k");
    public final k1 a;
    public final ExecutorService b = Executors.newSingleThreadExecutor();
    public final Handler c = new Handler(Looper.getMainLooper());

    public d0(k1 k1Var) {
        this.a = k1Var;
    }

    public final void a(JSONObject jSONObject) {
        this.c.post(new c0(this, jSONObject));
    }

    public final void b(URL url) {
        try {
            this.b.execute(new b0(this, url));
        } catch (Exception e2) {
            IeltIF.a.c(e, d + e2, new Throwable[0]);
            a(null);
        }
    }
}
