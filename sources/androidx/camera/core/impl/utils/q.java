package androidx.camera.core.impl.utils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final /* synthetic */ int a;
    public long b;
    public long c;

    public q(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = 60L;
                this.c = 43200L;
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b + "/" + this.c;
            default:
                return super.toString();
        }
    }

    public q(long j, long j2) {
        this.a = 0;
        this.b = j;
        this.c = j2;
    }

    public q(q qVar) {
        this.a = 4;
        this.b = qVar.b;
        this.c = qVar.c;
    }

    public q(long j, long j2, int i) {
        this.a = 5;
        this.b = j;
        this.c = j2;
    }

    public q(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.a = 1;
        this.b = j;
        this.c = j2;
    }
}
