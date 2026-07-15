package androidx.compose.animation.core;

import android.util.Log;
import androidx.compose.foundation.text.o3;
import com.google.android.exoplayer2.Format;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements x1, androidx.compose.ui.text.input.q, androidx.compose.runtime.d, com.google.android.exoplayer2.extractor.mp4.d, io.ktor.client.plugins.logging.m {
    public final /* synthetic */ int a;
    public final int b;
    public int c;
    public final Object d;

    public c2(com.google.android.exoplayer2.extractor.mp4.b bVar, Format format) {
        this.a = 5;
        com.google.android.exoplayer2.text.cea.f fVar = bVar.c;
        this.d = fVar;
        fVar.y(12);
        int iR = fVar.r();
        if ("audio/raw".equals(format.l)) {
            int iM = com.google.android.exoplayer2.util.v.m(format.A, format.y);
            if (iR == 0 || iR % iM != 0) {
                StringBuilder sb = new StringBuilder(88);
                sb.append("Audio sample size mismatch. stsd sample size: ");
                sb.append(iM);
                sb.append(", stsz sample size: ");
                sb.append(iR);
                Log.w("AtomParsers", sb.toString());
                iR = iM;
            }
        }
        this.b = iR == 0 ? -1 : iR;
        this.c = fVar.r();
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int c() {
        int i = this.b;
        return i == -1 ? ((com.google.android.exoplayer2.text.cea.f) this.d).r() : i;
    }

    @Override // androidx.compose.runtime.d
    public void d(int i, int i2, int i3) {
        int i4 = this.c == 0 ? this.b : 0;
        ((androidx.compose.runtime.d) this.d).d(i + i4, i2 + i4, i3);
    }

    @Override // androidx.compose.runtime.d
    public void e(int i, int i2) {
        ((androidx.compose.runtime.d) this.d).e(i + (this.c == 0 ? this.b : 0), i2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int f() {
        return this.b;
    }

    @Override // androidx.compose.runtime.d
    public void g(Object obj, Function2 function2) {
        ((androidx.compose.runtime.d) this.d).g(obj, function2);
    }

    @Override // androidx.compose.runtime.d
    public void h(int i, Object obj) {
        ((androidx.compose.runtime.d) this.d).h(i + (this.c == 0 ? this.b : 0), obj);
    }

    @Override // androidx.compose.runtime.d
    public Object j() {
        return ((androidx.compose.runtime.d) this.d).j();
    }

    @Override // androidx.compose.animation.core.x1
    public int k() {
        return this.c;
    }

    @Override // androidx.compose.animation.core.x1
    public int m() {
        return this.b;
    }

    @Override // androidx.compose.runtime.d
    public void n(int i, Object obj) {
        ((androidx.compose.runtime.d) this.d).n(i + (this.c == 0 ? this.b : 0), obj);
    }

    @Override // androidx.compose.runtime.d
    public void o(Object obj) {
        this.c++;
        ((androidx.compose.runtime.d) this.d).o(obj);
    }

    @Override // androidx.compose.runtime.d
    public void p() {
        ((androidx.compose.runtime.d) this.d).p();
    }

    @Override // io.ktor.client.plugins.logging.m
    public void q(String str) {
        str.getClass();
        io.ktor.client.plugins.logging.m mVar = (io.ktor.client.plugins.logging.m) this.d;
        while (true) {
            int length = str.length();
            int i = this.b;
            if (length <= i) {
                mVar.q(str);
                return;
            }
            String strSubstring = str.substring(0, i);
            int iM = kotlin.text.x.M(strSubstring, '\n', 0, 6);
            if (iM >= this.c) {
                strSubstring = strSubstring.substring(0, iM);
                i = iM + 1;
            }
            mVar.q(strSubstring);
            str = str.substring(i);
        }
    }

    @Override // androidx.compose.animation.core.v1
    public o r(long j, o oVar, o oVar2, o oVar3) {
        return ((com.google.firebase.messaging.t) this.d).r(j, oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.ui.text.input.q
    public int s(int i) {
        int iS = ((androidx.compose.ui.text.input.q) this.d).s(i);
        if (i >= 0 && i <= this.c) {
            o3.c(iS, this.b, i);
        }
        return iS;
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int t() {
        return this.c;
    }

    public String toString() {
        switch (this.a) {
            case 9:
                StringBuffer stringBuffer = new StringBuffer("[");
                int i = 0;
                while (true) {
                    int i2 = this.b;
                    if (i >= i2) {
                        stringBuffer.append("]");
                        return stringBuffer.toString();
                    }
                    stringBuffer.append(((androidx.appcompat.widget.a0[]) this.d)[i].toString());
                    if (i != i2 - 1) {
                        stringBuffer.append(", ");
                    }
                    i++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public void u() {
        for (int i = 0; i < this.b; i++) {
            androidx.appcompat.widget.a0 a0Var = ((androidx.appcompat.widget.a0[]) this.d)[i];
            short[] sArr = (short[]) a0Var.c;
            short[] sArr2 = new short[UserVerificationMethods.USER_VERIFY_HANDPRINT];
            System.arraycopy(sArr, 0, sArr2, 0, UserVerificationMethods.USER_VERIFY_HANDPRINT);
            int i2 = 1;
            for (int i3 = UserVerificationMethods.USER_VERIFY_PATTERN; i3 >= 2; i3 >>= 1) {
                int i4 = 0;
                while (i4 < 256) {
                    int i5 = i2 + 1;
                    short s = org.bouncycastle.pqc.crypto.mlkem.d.a[i2];
                    int i6 = i4;
                    while (i6 < i4 + i3) {
                        int i7 = i6 + i3;
                        short sB = org.bouncycastle.pqc.crypto.mlkem.d.b(sArr2[i7] * s);
                        sArr2[i7] = (short) (sArr2[i6] - sB);
                        sArr2[i6] = (short) (sArr2[i6] + sB);
                        i6++;
                    }
                    i4 = i6 + i3;
                    i2 = i5;
                }
            }
            a0Var.c = sArr2;
            a0Var.w();
        }
    }

    public byte[] v() {
        byte[] bArr = new byte[this.c];
        for (int i = 0; i < this.b; i++) {
            androidx.appcompat.widget.a0 a0Var = ((androidx.appcompat.widget.a0[]) this.d)[i];
            byte[] bArr2 = new byte[384];
            for (int i2 = 0; i2 < 256; i2++) {
                short s = (short) (r7[i2] - 3329);
                ((short[]) a0Var.c)[i2] = (short) (s + ((s >> 15) & 3329));
            }
            for (int i3 = 0; i3 < 128; i3++) {
                int i4 = i3 * 2;
                short[] sArr = (short[]) a0Var.c;
                short s2 = sArr[i4];
                short s3 = sArr[i4 + 1];
                int i5 = i3 * 3;
                bArr2[i5] = (byte) s2;
                bArr2[i5 + 1] = (byte) ((s2 >> 8) | (s3 << 4));
                bArr2[i5 + 2] = (byte) (s3 >> 4);
            }
            a0Var.getClass();
            System.arraycopy(bArr2, 0, bArr, i * 384, 384);
        }
        return bArr;
    }

    @Override // androidx.compose.runtime.d
    public void w() {
        if (this.c <= 0) {
            androidx.compose.runtime.t.a("OffsetApplier up called with no corresponding down");
        }
        this.c--;
        ((androidx.compose.runtime.d) this.d).w();
    }

    @Override // androidx.compose.animation.core.v1
    public o x(long j, o oVar, o oVar2, o oVar3) {
        return ((com.google.firebase.messaging.t) this.d).x(j, oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.ui.text.input.q
    public int z(int i) {
        int iZ = ((androidx.compose.ui.text.input.q) this.d).z(i);
        if (i >= 0 && i <= this.b) {
            o3.b(iZ, this.c, i);
        }
        return iZ;
    }

    public c2(org.bouncycastle.pqc.crypto.mldsa.a aVar) {
        this.a = 9;
        int i = aVar.a;
        this.b = i;
        this.c = aVar.b;
        this.d = new androidx.appcompat.widget.a0[i];
        for (int i2 = 0; i2 < this.b; i2++) {
            ((androidx.appcompat.widget.a0[]) this.d)[i2] = new androidx.appcompat.widget.a0(aVar);
        }
    }

    public c2(io.ktor.client.plugins.logging.m mVar) {
        this.a = 7;
        this.b = 4000;
        this.c = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        this.d = mVar;
    }

    public c2(androidx.compose.ui.text.input.q qVar, int i, int i2) {
        this.a = 2;
        this.d = qVar;
        this.b = i;
        this.c = i2;
    }

    public c2(androidx.compose.runtime.d dVar, int i) {
        this.a = 3;
        this.d = dVar;
        this.b = i;
    }

    public c2() {
        this.a = 8;
        this.d = new c2[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        this.b = 0;
        this.c = 0;
    }

    public c2(int i, int i2) {
        this.a = 8;
        this.d = null;
        this.b = i;
        int i3 = i2 & 7;
        this.c = i3 == 0 ? 8 : i3;
    }

    public c2(int i, int i2, v vVar) {
        this.a = 0;
        this.b = i;
        this.c = i2;
        this.d = new com.google.firebase.messaging.t(new c0(i, i2, vVar));
    }

    public /* synthetic */ c2(int i, int i2, int i3, Object obj) {
        this.a = i3;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }
}
