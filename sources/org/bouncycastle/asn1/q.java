package org.bouncycastle.asn1;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes5.dex */
public class q implements retrofit2.e {
    public final Object a;

    public /* synthetic */ q(Object obj) {
        this.a = obj;
    }

    public static q a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        return str.equals("DER") ? new t0(byteArrayOutputStream) : str.equals("DL") ? new e1(byteArrayOutputStream) : new q(byteArrayOutputStream);
    }

    public static int f(int i) {
        if (i < 128) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 8;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static int g(int i, boolean z) {
        return f(i) + (z ? 1 : 0) + i;
    }

    public static int h(int i) {
        if (i < 31) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 7;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    @Override // retrofit2.e
    public Type b() {
        return (Type) this.a;
    }

    public t0 c() {
        return new t0((ByteArrayOutputStream) this.a);
    }

    @Override // retrofit2.e
    public Object d(retrofit2.u uVar) {
        retrofit2.g gVar = new retrofit2.g(uVar);
        uVar.w(new ebk.ui.post_ad.location.b(gVar));
        return gVar;
    }

    public e1 e() {
        return new e1((ByteArrayOutputStream) this.a);
    }

    public void i(int i) throws IOException {
        ((ByteArrayOutputStream) this.a).write(i);
    }

    public void j(byte[] bArr, int i, int i2) throws IOException {
        ((ByteArrayOutputStream) this.a).write(bArr, i, i2);
    }

    public void k(int i) throws IOException {
        if (i < 128) {
            i(i);
            return;
        }
        int i2 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i3 = i2 - 1;
            bArr[i3] = (byte) i;
            i >>>= 8;
            if (i == 0) {
                int i4 = i2 - 2;
                bArr[i4] = (byte) ((5 - i3) | UserVerificationMethods.USER_VERIFY_PATTERN);
                j(bArr, i4, 6 - i3);
                return;
            }
            i2 = i3;
        }
    }

    public void l(e[] eVarArr) {
        for (e eVar : eVarArr) {
            eVar.f().j(this, true);
        }
    }

    public void m(byte[] bArr, int i, boolean z) {
        p(i, z);
        k(bArr.length);
        j(bArr, 0, bArr.length);
    }

    public void n(boolean z, int i, e[] eVarArr) throws IOException {
        p(i, z);
        i(UserVerificationMethods.USER_VERIFY_PATTERN);
        l(eVarArr);
        i(0);
        i(0);
    }

    public void o(int i, int i2) throws IOException {
        if (i2 < 31) {
            i(i | i2);
            return;
        }
        byte[] bArr = new byte[6];
        int i3 = 5;
        bArr[5] = (byte) (i2 & 127);
        while (i2 > 127) {
            i2 >>>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        int i4 = i3 - 1;
        bArr[i4] = (byte) (i | 31);
        j(bArr, i4, 6 - i4);
    }

    public void p(int i, boolean z) throws IOException {
        if (z) {
            i(i);
        }
    }

    public void q(r rVar) {
        rVar.j(this, true);
    }

    public void r(r[] rVarArr) {
        for (r rVar : rVarArr) {
            rVar.j(this, true);
        }
    }
}
