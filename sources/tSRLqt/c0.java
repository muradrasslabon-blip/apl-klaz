package tSRLqt;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements Runnable {
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ d0 b;

    static {
        j1.a("g|qcPf\u0001WE\tOBZ\rhJwQ");
    }

    public c0(d0 d0Var, JSONObject jSONObject) {
        this.b = d0Var;
        this.a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k1 k1Var = this.b.a;
        JSONObject jSONObject = this.a;
        if (jSONObject != null) {
            k1Var.c(jSONObject);
        } else {
            k1Var.a();
        }
    }
}
