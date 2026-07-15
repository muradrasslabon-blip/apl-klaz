package androidx.camera.core;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 implements w0 {
    public final w0 b;
    public final Object a = new Object();
    public final HashSet c = new HashSet();

    public f0(w0 w0Var) {
        this.b = w0Var;
    }

    @Override // androidx.camera.core.w0
    public androidx.webkit.internal.i[] T() {
        return this.b.T();
    }

    public final void a(e0 e0Var) {
        synchronized (this.a) {
            this.c.add(e0Var);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.b.close();
        synchronized (this.a) {
            hashSet = new HashSet(this.c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((e0) it.next()).c(this);
        }
    }

    @Override // androidx.camera.core.w0
    public final int getFormat() {
        return this.b.getFormat();
    }

    @Override // androidx.camera.core.w0
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // androidx.camera.core.w0
    public int getWidth() {
        return this.b.getWidth();
    }

    @Override // androidx.camera.core.w0
    public final Image l() {
        return this.b.l();
    }

    @Override // androidx.camera.core.w0
    public u0 t0() {
        return this.b.t0();
    }
}
