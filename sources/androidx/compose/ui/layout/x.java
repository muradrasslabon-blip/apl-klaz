package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements y0, t {
    public final /* synthetic */ t a;
    public final androidx.compose.ui.unit.m b;

    public x(t tVar, androidx.compose.ui.unit.m mVar) {
        this.a = tVar;
        this.b = mVar;
    }

    @Override // androidx.compose.ui.unit.c
    public final float A0() {
        return this.a.A0();
    }

    @Override // androidx.compose.ui.unit.c
    public final float B0(float f) {
        return this.a.B0(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final long D(float f) {
        return this.a.D(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final int G0(long j) {
        return this.a.G0(j);
    }

    @Override // androidx.compose.ui.layout.y0
    public final x0 H0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            androidx.compose.ui.internal.a.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new w(i, i2, map, function1);
    }

    @Override // androidx.compose.ui.unit.c
    public final long L0(long j) {
        return this.a.L0(j);
    }

    @Override // androidx.compose.ui.layout.t
    public final boolean N() {
        return this.a.N();
    }

    @Override // androidx.compose.ui.unit.c
    public final int X(float f) {
        return this.a.X(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final float Z(long j) {
        return this.a.Z(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float c() {
        return this.a.c();
    }

    @Override // androidx.compose.ui.layout.t
    public final androidx.compose.ui.unit.m getLayoutDirection() {
        return this.b;
    }

    @Override // androidx.compose.ui.unit.c
    public final long r(float f) {
        return this.a.r(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final long s(long j) {
        return this.a.s(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float v0(int i) {
        return this.a.v0(i);
    }

    @Override // androidx.compose.ui.unit.c
    public final float w(long j) {
        return this.a.w(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float x0(float f) {
        return this.a.x0(f);
    }
}
