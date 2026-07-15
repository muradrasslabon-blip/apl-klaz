package androidx.camera.camera2.impl;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h2 {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final kotlinx.coroutines.q d;

    public h2(ArrayList arrayList, int i, int i2, kotlinx.coroutines.q qVar) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            return this.a.equals(h2Var.a) && this.b == h2Var.b && this.c == h2Var.c && this.d == h2Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.appcompat.app.s.c(this.c, androidx.appcompat.app.s.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "CaptureRequest(captureConfigs=" + this.a + ", captureMode=" + this.b + ", flashType=" + this.c + ", result=" + this.d + ')';
    }
}
