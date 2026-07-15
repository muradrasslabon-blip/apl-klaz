package tSRLqt;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements Runnable {
    public static String b = j1.a("Fxl\u007fGmQ\u0003YP[\t[^N\u0005pDO|e");
    public static String c = j1.a("Fxl\u007fGmQ\u0003YP[\t[^N\u0005`_@niW");
    public final /* synthetic */ l a;

    public k(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                boolean zA = l.a(this.a, b);
                l lVar = this.a;
                if (zA) {
                    lVar.a = true;
                } else {
                    lVar.a = l.a(lVar, c);
                }
                l lVar2 = this.a;
                try {
                    l.k.submit(new j(lVar2, lVar2.e));
                } catch (Exception unused) {
                }
                l lVar3 = this.a;
                try {
                    l.k.submit(new j(lVar3, lVar3.f));
                } catch (Exception unused2) {
                }
                l lVar4 = this.a;
                l.k.submit(new j(lVar4, lVar4.g));
            } catch (Throwable th) {
                l.b(this.a);
                throw th;
            }
        } catch (Exception unused3) {
        }
        l.b(this.a);
    }
}
