package androidx.constraintlayout.core.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements d {
    public boolean a;
    public String b;
    public String c;
    public float d;
    public float e;

    @Override // androidx.constraintlayout.core.state.d
    public final float value() {
        float f = this.d;
        if (f >= this.e) {
            this.a = true;
        }
        if (!this.a) {
            this.d = f + 1.0f;
        }
        return this.d;
    }
}
