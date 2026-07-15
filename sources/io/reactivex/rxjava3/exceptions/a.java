package io.reactivex.rxjava3.exceptions;

import java.io.Serializable;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.n;
import kotlin.v;
import kotlin.x;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.internal.d1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements kotlinx.serialization.encoding.c, kotlinx.serialization.encoding.a {
    public static final v J(int i, String str) {
        int i2;
        str.getClass();
        io.ktor.utils.io.core.a.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (n.e(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int i4 = 119304647;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            int i5 = i3 ^ Integer.MIN_VALUE;
            if (Integer.compare(i5, i4 ^ Integer.MIN_VALUE) > 0) {
                if (i4 != 119304647) {
                    return null;
                }
                i4 = (int) (4294967295L / (((long) i) & 4294967295L));
                if (Integer.compare(i5, i4 ^ Integer.MIN_VALUE) > 0) {
                    return null;
                }
            }
            int i6 = i3 * i;
            int i7 = iDigit + i6;
            if (Integer.compare(i7 ^ Integer.MIN_VALUE, i6 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            i3 = i7;
        }
        return new v(i3);
    }

    public static final x K(String str) {
        str.getClass();
        int i = 10;
        io.ktor.utils.io.core.a.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (n.e(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long j2 = 512409557603043100L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            long j3 = j ^ Long.MIN_VALUE;
            int i3 = length;
            if (Long.compare(j3, j2 ^ Long.MIN_VALUE) > 0) {
                if (j2 != 512409557603043100L || Long.compare(j3, -7378697629483820647L) > 0) {
                    return null;
                }
                j2 = 1844674407370955161L;
            }
            long j4 = j * 10;
            long j5 = (((long) iDigit) & 4294967295L) + j4;
            if (Long.compare(j5 ^ Long.MIN_VALUE, j4 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = j5;
            length = i3;
            i = 10;
        }
        return new x(j);
    }

    @Override // kotlinx.serialization.encoding.a
    public Object A(e eVar, int i, kotlinx.serialization.b bVar, Object obj) {
        eVar.getClass();
        bVar.getClass();
        if (bVar.getDescriptor().b() || z()) {
            return y(bVar);
        }
        return null;
    }

    @Override // kotlinx.serialization.encoding.a
    public kotlinx.serialization.encoding.c B(d1 d1Var, int i) {
        d1Var.getClass();
        return o(d1Var.h(i));
    }

    @Override // kotlinx.serialization.encoding.a
    public double C(e eVar, int i) {
        eVar.getClass();
        return s();
    }

    @Override // kotlinx.serialization.encoding.a
    public Object D(e eVar, int i, kotlinx.serialization.b bVar, Object obj) {
        eVar.getClass();
        bVar.getClass();
        return y(bVar);
    }

    @Override // kotlinx.serialization.encoding.c
    public abstract byte E();

    public abstract a F(Serializable serializable);

    public void G() {
        throw new SerializationException(k0.a(getClass()) + " can't retrieve untyped values");
    }

    public abstract short H(short s);

    public abstract short I(short s, short s2);

    @Override // kotlinx.serialization.encoding.c
    public kotlinx.serialization.encoding.a b(e eVar) {
        eVar.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.a
    public void c(e eVar) {
        eVar.getClass();
    }

    @Override // kotlinx.serialization.encoding.a
    public char e(d1 d1Var, int i) {
        d1Var.getClass();
        return v();
    }

    @Override // kotlinx.serialization.encoding.c
    public int f(e eVar) {
        eVar.getClass();
        G();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public long g(e eVar, int i) {
        eVar.getClass();
        return l();
    }

    @Override // kotlinx.serialization.encoding.a
    public byte h(d1 d1Var, int i) {
        d1Var.getClass();
        return E();
    }

    @Override // kotlinx.serialization.encoding.c
    public abstract int j();

    @Override // kotlinx.serialization.encoding.a
    public int k(e eVar, int i) {
        eVar.getClass();
        return j();
    }

    @Override // kotlinx.serialization.encoding.c
    public abstract long l();

    @Override // kotlinx.serialization.encoding.a
    public String m(e eVar, int i) {
        eVar.getClass();
        return w();
    }

    @Override // kotlinx.serialization.encoding.c
    public kotlinx.serialization.encoding.c o(e eVar) {
        eVar.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.c
    public abstract short p();

    @Override // kotlinx.serialization.encoding.c
    public float q() {
        G();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public float r(e eVar, int i) {
        eVar.getClass();
        return q();
    }

    @Override // kotlinx.serialization.encoding.c
    public double s() {
        G();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public short t(d1 d1Var, int i) {
        d1Var.getClass();
        return p();
    }

    @Override // kotlinx.serialization.encoding.c
    public boolean u() {
        G();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.c
    public char v() {
        G();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.c
    public String w() {
        G();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public boolean x(e eVar, int i) {
        eVar.getClass();
        return u();
    }

    @Override // kotlinx.serialization.encoding.c
    public boolean z() {
        return true;
    }
}
