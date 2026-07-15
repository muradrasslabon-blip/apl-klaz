package androidx.camera.camera2.pipe.compat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h3 implements j3 {
    public final androidx.camera.camera2.pipe.j a;

    public h3(androidx.camera.camera2.pipe.j jVar) {
        this.a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h3) && kotlin.jvm.internal.n.d(this.a, ((h3) obj).a);
    }

    public final int hashCode() {
        androidx.camera.camera2.pipe.j jVar = this.a;
        if (jVar == null) {
            return 0;
        }
        return Integer.hashCode(jVar.a);
    }

    public final String toString() {
        return "Error(lastCameraError=" + this.a + ')';
    }
}
