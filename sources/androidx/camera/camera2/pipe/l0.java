package androidx.camera.camera2.pipe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends p0 {
    public final int b;
    public final boolean c;

    public l0(int i, boolean z) {
        super("GRAPH_ERROR");
        this.b = i;
        this.c = z;
    }

    @Override // androidx.camera.camera2.pipe.p0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("(cameraError=");
        sb.append((Object) j.a(this.b));
        sb.append(", willAttemptRetry=");
        return androidx.appcompat.app.s.x(sb, this.c, ')');
    }
}
