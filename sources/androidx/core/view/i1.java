package androidx.core.view;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public final androidx.core.graphics.d a;
    public final androidx.core.graphics.d b;

    public i1(WindowInsetsAnimation.Bounds bounds) {
        this.a = o1.g(bounds);
        this.b = o1.f(bounds);
    }

    public final String toString() {
        return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
    }

    public i1(androidx.core.graphics.d dVar, androidx.core.graphics.d dVar2) {
        this.a = dVar;
        this.b = dVar2;
    }
}
