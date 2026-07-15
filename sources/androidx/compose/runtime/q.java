package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                r rVar = (r) obj;
                rVar.A--;
                break;
            default:
                androidx.compose.runtime.snapshots.t tVar = (androidx.compose.runtime.snapshots.t) obj;
                tVar.k--;
                break;
        }
    }

    public final void b() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((r) obj).A++;
                break;
            default:
                ((androidx.compose.runtime.snapshots.t) obj).k++;
                break;
        }
    }
}
