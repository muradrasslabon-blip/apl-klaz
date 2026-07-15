package androidx.constraintlayout.core.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d {
    public float a;
    public float b;

    @Override // androidx.constraintlayout.core.state.d
    public final float value() {
        float f = this.b + this.a;
        this.b = f;
        return f;
    }
}
