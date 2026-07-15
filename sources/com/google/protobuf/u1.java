package com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u1 extends w1 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // com.google.protobuf.w1
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (x1.g) {
                    if (x1.h(j, obj) == 0) {
                    }
                } else if (x1.i(j, obj) == 0) {
                }
                break;
            default:
                if (x1.g) {
                    if (x1.h(j, obj) == 0) {
                    }
                } else if (x1.i(j, obj) == 0) {
                }
                break;
        }
        return false;
    }

    @Override // com.google.protobuf.w1
    public final byte d(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!x1.g) {
                }
                break;
            default:
                if (!x1.g) {
                }
                break;
        }
        return x1.i(j, obj);
    }

    @Override // com.google.protobuf.w1
    public final double e(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(h(j, obj));
    }

    @Override // com.google.protobuf.w1
    public final float f(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(g(j, obj));
    }

    @Override // com.google.protobuf.w1
    public final void k(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!x1.g) {
                    x1.m(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    x1.l(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!x1.g) {
                    x1.m(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    x1.l(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // com.google.protobuf.w1
    public final void l(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!x1.g) {
                    x1.m(obj, j, b);
                } else {
                    x1.l(obj, j, b);
                }
                break;
            default:
                if (!x1.g) {
                    x1.m(obj, j, b);
                } else {
                    x1.l(obj, j, b);
                }
                break;
        }
    }

    @Override // com.google.protobuf.w1
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                p(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // com.google.protobuf.w1
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                o(obj, Float.floatToIntBits(f), j);
                break;
            default:
                o(obj, Float.floatToIntBits(f), j);
                break;
        }
    }

    @Override // com.google.protobuf.w1
    public final boolean s() {
        switch (this.b) {
        }
        return false;
    }
}
