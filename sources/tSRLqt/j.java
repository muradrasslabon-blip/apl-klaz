package tSRLqt;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements Runnable {
    public static String c = j1.a("\u0010//!\u0005,\u0011\r\u001b");
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;

    public j(l lVar, int i) {
        this.b = lVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (l.d(this.a, c)) {
                int i = this.a;
                l lVar = this.b;
                if (i == lVar.e) {
                    lVar.b = true;
                } else if (i == lVar.f) {
                    lVar.c = true;
                } else {
                    lVar.d = true;
                }
            }
        } catch (Exception unused) {
        }
    }
}
