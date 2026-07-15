package io.reactivex.rxjava3.exceptions;

import kotlin.jvm.internal.k0;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.d1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements d, kotlinx.serialization.encoding.b {
    public static kotlin.uuid.b I() {
        byte[] bArr = new byte[16];
        kotlin.uuid.a.a.nextBytes(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & 63);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        long jF = io.reactivex.rxjava3.internal.util.b.f(0, bArr);
        long jF2 = io.reactivex.rxjava3.internal.util.b.f(8, bArr);
        return (jF == 0 && jF2 == 0) ? kotlin.uuid.b.c : new kotlin.uuid.b(jF, jF2);
    }

    public static void J(int i, long j, byte[] bArr) {
        bArr[i] = (byte) (j & 255);
        bArr[i + 1] = (byte) ((j >> 8) & 255);
        bArr[i + 2] = (byte) ((j >> 16) & 255);
        bArr[i + 3] = (byte) ((j >> 24) & 255);
        bArr[i + 4] = (byte) ((j >> 32) & 255);
        bArr[i + 5] = (byte) ((j >> 40) & 255);
        bArr[i + 6] = (byte) ((j >> 48) & 255);
        bArr[i + 7] = (byte) ((j >> 56) & 255);
    }

    public static void K(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    @Override // kotlinx.serialization.encoding.b
    public void B(e eVar, int i, String str) {
        eVar.getClass();
        str.getClass();
        G(eVar, i);
        F(str);
    }

    @Override // kotlinx.serialization.encoding.d
    public void C(int i) {
        H(Integer.valueOf(i));
    }

    @Override // kotlinx.serialization.encoding.b
    public void D(e eVar, int i, double d) {
        eVar.getClass();
        G(eVar, i);
        e(d);
    }

    @Override // kotlinx.serialization.encoding.b
    public void E(e eVar, int i, long j) {
        eVar.getClass();
        G(eVar, i);
        p(j);
    }

    @Override // kotlinx.serialization.encoding.d
    public void F(String str) {
        str.getClass();
        H(str);
    }

    public void G(e eVar, int i) {
        eVar.getClass();
    }

    public void H(Object obj) {
        obj.getClass();
        throw new SerializationException("Non-serializable " + k0.a(obj.getClass()) + " is not supported by " + k0.a(getClass()) + " encoder");
    }

    @Override // kotlinx.serialization.encoding.d
    public kotlinx.serialization.encoding.b b(e eVar) {
        eVar.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.b
    public void c(e eVar) {
        eVar.getClass();
    }

    @Override // kotlinx.serialization.encoding.d
    public void e(double d) {
        H(Double.valueOf(d));
    }

    @Override // kotlinx.serialization.encoding.b
    public void f(d1 d1Var, int i, char c) {
        d1Var.getClass();
        G(d1Var, i);
        y(c);
    }

    @Override // kotlinx.serialization.encoding.b
    public void g(e eVar, int i, kotlinx.serialization.b bVar, Object obj) {
        eVar.getClass();
        bVar.getClass();
        G(eVar, i);
        o(bVar, obj);
    }

    @Override // kotlinx.serialization.encoding.d
    public void h(byte b) {
        H(Byte.valueOf(b));
    }

    @Override // kotlinx.serialization.encoding.b
    public void i(d1 d1Var, int i, byte b) {
        d1Var.getClass();
        G(d1Var, i);
        h(b);
    }

    @Override // kotlinx.serialization.encoding.b
    public void k(e eVar, int i, kotlinx.serialization.b bVar, Object obj) {
        eVar.getClass();
        bVar.getClass();
        G(eVar, i);
        A(bVar, obj);
    }

    @Override // kotlinx.serialization.encoding.b
    public d l(d1 d1Var, int i) {
        d1Var.getClass();
        G(d1Var, i);
        return n(d1Var.h(i));
    }

    @Override // kotlinx.serialization.encoding.d
    public void m(e eVar, int i) {
        eVar.getClass();
        H(Integer.valueOf(i));
    }

    @Override // kotlinx.serialization.encoding.d
    public d n(e eVar) {
        eVar.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.d
    public void p(long j) {
        H(Long.valueOf(j));
    }

    @Override // kotlinx.serialization.encoding.d
    public void r() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.d
    public void s(short s) {
        H(Short.valueOf(s));
    }

    @Override // kotlinx.serialization.encoding.b
    public void t(d1 d1Var, int i, short s) {
        d1Var.getClass();
        G(d1Var, i);
        s(s);
    }

    @Override // kotlinx.serialization.encoding.d
    public void u(boolean z) {
        H(Boolean.valueOf(z));
    }

    @Override // kotlinx.serialization.encoding.b
    public void v(e eVar, int i, float f) {
        eVar.getClass();
        G(eVar, i);
        x(f);
    }

    @Override // kotlinx.serialization.encoding.b
    public void w(int i, int i2, e eVar) {
        eVar.getClass();
        G(eVar, i);
        C(i2);
    }

    @Override // kotlinx.serialization.encoding.d
    public void x(float f) {
        H(Float.valueOf(f));
    }

    @Override // kotlinx.serialization.encoding.d
    public void y(char c) {
        H(Character.valueOf(c));
    }

    @Override // kotlinx.serialization.encoding.b
    public void z(e eVar, int i, boolean z) {
        eVar.getClass();
        G(eVar, i);
        u(z);
    }
}
