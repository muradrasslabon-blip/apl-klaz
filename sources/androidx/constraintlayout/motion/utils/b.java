package androidx.constraintlayout.motion.utils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.constraintlayout.motion.widget.q {
    public final androidx.constraintlayout.core.motion.utils.n a;
    public androidx.constraintlayout.core.motion.utils.k b;
    public androidx.constraintlayout.core.motion.utils.m c;

    public b() {
        androidx.constraintlayout.core.motion.utils.n nVar = new androidx.constraintlayout.core.motion.utils.n();
        nVar.k = false;
        this.a = nVar;
        this.c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.c.a();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        androidx.constraintlayout.core.motion.utils.n nVar = this.a;
        this.c = nVar;
        nVar.l = f;
        boolean z = f > f2;
        nVar.k = z;
        if (z) {
            nVar.d(-f3, f - f2, f5, f6, f4);
        } else {
            nVar.d(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.c.getInterpolation(f);
    }
}
