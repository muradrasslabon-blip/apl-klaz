package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends l1 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!m1.g) {
                }
                break;
            default:
                if (!m1.g) {
                }
                break;
        }
        return m1.c(j, obj);
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final double d(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(g(j, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final float e(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(f(j, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void j(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!m1.g) {
                    m1.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    m1.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!m1.g) {
                    m1.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    m1.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void k(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!m1.g) {
                    m1.l(obj, j, b);
                } else {
                    m1.k(obj, j, b);
                }
                break;
            default:
                if (!m1.g) {
                    m1.l(obj, j, b);
                } else {
                    m1.k(obj, j, b);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void l(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final void m(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                n(obj, Float.floatToIntBits(f), j);
                break;
            default:
                n(obj, Float.floatToIntBits(f), j);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l1
    public final boolean r() {
        switch (this.b) {
        }
        return false;
    }
}
