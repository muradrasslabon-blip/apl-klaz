package tSRLqt;

import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 implements Observer {
    public static String b = j1.a("bD^IZaTPiAIIIHaJmQImr");
    public static String c = j1.a("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013|V[BM\u001d_SSOg[\u0014Drfd}");
    public final /* synthetic */ v0 a;

    public u0(v0 v0Var) {
        this.a = v0Var;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        HashMap map = this.a.a;
        if (obj != null) {
            try {
                if (obj instanceof w0) {
                    w0 w0Var = (w0) obj;
                    int i = w0Var.a;
                    if (map.containsKey(Integer.valueOf(i)) || map.size() < 15) {
                        map.put(Integer.valueOf(i), new w0(w0Var.a, w0Var.b, w0Var.c, w0Var.d, w0Var.e, w0Var.f));
                    }
                }
            } catch (Exception e) {
                IeltIF.a.e(b, c, e);
                s0.a(e);
            }
        }
    }
}
