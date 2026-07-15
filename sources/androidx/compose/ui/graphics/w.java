package androidx.compose.ui.graphics;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final long b = d0.d(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final /* synthetic */ int k = 0;
    public final long a;

    static {
        d0.d(4282664004L);
        c = d0.d(4287137928L);
        d = d0.d(4291611852L);
        e = d0.d(4294967295L);
        f = d0.d(4294901760L);
        d0.d(4278255360L);
        g = d0.d(4278190335L);
        h = d0.d(4294967040L);
        d0.d(4278255615L);
        d0.d(4294902015L);
        i = d0.c(0);
        float[] fArr = androidx.compose.ui.graphics.colorspace.d.a;
        j = d0.b(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, androidx.compose.ui.graphics.colorspace.d.u);
    }

    public /* synthetic */ w(long j2) {
        this.a = j2;
    }

    public static final long a(long j2, androidx.compose.ui.graphics.colorspace.b bVar) {
        androidx.compose.ui.graphics.colorspace.g gVarE;
        androidx.compose.ui.graphics.colorspace.b bVarF = f(j2);
        int i2 = bVarF.c;
        int i3 = bVar.c;
        if ((i2 | i3) < 0) {
            gVarE = androidx.compose.ui.graphics.colorspace.j.e(bVarF, bVar);
        } else {
            androidx.collection.c0 c0Var = androidx.compose.ui.graphics.colorspace.h.a;
            int i4 = i2 | (i3 << 6);
            Object objB = c0Var.b(i4);
            if (objB == null) {
                objB = androidx.compose.ui.graphics.colorspace.j.e(bVarF, bVar);
                c0Var.i(i4, objB);
            }
            gVarE = (androidx.compose.ui.graphics.colorspace.g) objB;
        }
        return gVarE.a(j2);
    }

    public static long b(long j2, float f2) {
        return d0.b(h(j2), g(j2), e(j2), f2, f(j2));
    }

    public static final boolean c(long j2, long j3) {
        return j2 == j3;
    }

    public static final float d(long j2) {
        float fI;
        float f2;
        if ((63 & j2) == 0) {
            fI = (float) kotlin.e0.i((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fI = (float) kotlin.e0.i((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fI / f2;
    }

    public static final float e(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) kotlin.e0.i((j2 >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - a0.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final androidx.compose.ui.graphics.colorspace.b f(long j2) {
        float[] fArr = androidx.compose.ui.graphics.colorspace.d.a;
        return androidx.compose.ui.graphics.colorspace.d.y[(int) (j2 & 63)];
    }

    public static final float g(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) kotlin.e0.i((j2 >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - a0.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float h(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) kotlin.e0.i((j2 >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - a0.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String i(long j2) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(h(j2));
        sb.append(", ");
        sb.append(g(j2));
        sb.append(", ");
        sb.append(e(j2));
        sb.append(", ");
        sb.append(d(j2));
        sb.append(", ");
        return androidx.appcompat.app.s.v(sb, f(j2).a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.a == ((w) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
