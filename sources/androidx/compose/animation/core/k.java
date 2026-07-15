package androidx.compose.animation.core;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends o {
    public float a;

    public k(float f) {
        this.a = f;
    }

    @Override // androidx.compose.animation.core.o
    public final float a(int i) {
        return i == 0 ? this.a : BitmapDescriptorFactory.HUE_RED;
    }

    @Override // androidx.compose.animation.core.o
    public final int b() {
        return 1;
    }

    @Override // androidx.compose.animation.core.o
    public final o c() {
        return new k(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // androidx.compose.animation.core.o
    public final void d() {
        this.a = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // androidx.compose.animation.core.o
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k) && ((k) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
