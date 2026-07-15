package androidx.camera.camera2.pipe.compat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends y1 {
    public final androidx.camera.camera2.pipe.j a;

    public a2(androidx.camera.camera2.pipe.j jVar) {
        this.a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a2) && kotlin.jvm.internal.n.d(this.a, ((a2) obj).a);
    }

    public final int hashCode() {
        androidx.camera.camera2.pipe.j jVar = this.a;
        if (jVar == null) {
            return 0;
        }
        return Integer.hashCode(jVar.a);
    }

    public final String toString() {
        return "CameraStateClosing(cameraErrorCode=" + this.a + ')';
    }
}
