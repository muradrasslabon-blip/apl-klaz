package androidx.compose.animation.core;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements z {
    public final float a;
    public final s0 b;

    public b0(float f, float f2, float f3) {
        this.a = f3;
        s0 s0Var = new s0();
        s0Var.a = 1.0f;
        s0Var.b = Math.sqrt(50.0d);
        s0Var.c = 1.0f;
        if (f < BitmapDescriptorFactory.HUE_RED) {
            p0.a("Damping ratio must be non-negative");
        }
        s0Var.c = f;
        double d = s0Var.b;
        if (((float) (d * d)) <= BitmapDescriptorFactory.HUE_RED) {
            p0.a("Spring stiffness constant must be positive.");
        }
        s0Var.b = Math.sqrt(f2);
        this.b = s0Var;
    }

    @Override // androidx.compose.animation.core.z
    public final float b(float f, float f2, float f3) {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // androidx.compose.animation.core.z
    public final float c(long j, float f, float f2, float f3) {
        s0 s0Var = this.b;
        s0Var.a = f2;
        return Float.intBitsToFloat((int) (s0Var.a(f, f3, j / 1000000) >> 32));
    }

    @Override // androidx.compose.animation.core.z
    public final float d(long j, float f, float f2, float f3) {
        s0 s0Var = this.b;
        s0Var.a = f2;
        return Float.intBitsToFloat((int) (s0Var.a(f, f3, j / 1000000) & 4294967295L));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    @Override // androidx.compose.animation.core.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long e(float r34, float r35, float r36) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.b0.e(float, float, float):long");
    }
}
