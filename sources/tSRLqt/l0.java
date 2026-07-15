package tSRLqt;

import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ m0 b;

    public /* synthetic */ l0(m0 m0Var, int i) {
        this.a = i;
        this.b = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m0 m0Var = this.b;
                try {
                    m0Var.g = WebSettings.getDefaultUserAgent(m0Var.a);
                } catch (Exception unused) {
                    m0Var.g = j1.a("\f,");
                }
                m0Var.a(Boolean.TRUE);
                break;
            default:
                this.b.a(Boolean.FALSE);
                m0 m0Var2 = this.b;
                Boolean bool = Boolean.TRUE;
                m0Var2.c = bool;
                this.b.d();
                this.b.d = bool;
                break;
        }
    }
}
