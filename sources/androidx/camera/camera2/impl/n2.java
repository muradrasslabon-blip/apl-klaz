package androidx.camera.camera2.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof n2) {
            return this.a == ((n2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("TorchMode(value=", this.a, ')');
    }
}
