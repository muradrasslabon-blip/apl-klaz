package androidx.camera.video.internal.encoder;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements u {
    public final u a;

    public s(u uVar) {
        this.a = uVar;
        if (uVar.a()) {
            return;
        }
        com.google.gson.internal.b.n("Failed requirement.");
        throw null;
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean a() {
        return this.a.a();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range b(int i) {
        return this.a.h(i);
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final int c() {
        return this.a.f();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean d(int i, int i2) {
        return this.a.d(i2, i);
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean e(int i, int i2) {
        return this.a.e(i2, i);
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final int f() {
        return this.a.c();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range g() {
        return this.a.g();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range h(int i) {
        return this.a.b(i);
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range i() {
        return this.a.j();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range j() {
        return this.a.i();
    }
}
