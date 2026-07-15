package io.reactivex.rxjava3.internal.util;

import androidx.appcompat.app.s;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.o;
import org.bouncycastle.asn1.n;
import org.bouncycastle.crypto.digests.j;
import org.bouncycastle.crypto.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static void a(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return;
            }
        } while (!atomicLong.compareAndSet(j2, b(j2, j)));
    }

    public static long b(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static h c(int i, n nVar) {
        h jVar;
        if (nVar.m(org.bouncycastle.asn1.nist.a.a)) {
            jVar = new org.bouncycastle.crypto.digests.f();
        } else {
            if (!nVar.m(org.bouncycastle.asn1.nist.a.m)) {
                com.google.firebase.datatransport.c.a(nVar, "unrecognized digest OID: ");
                return null;
            }
            jVar = new j(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        }
        return (org.bouncycastle.asn1.nist.a.m.m(nVar) || jVar.c() != i) ? new org.bouncycastle.pqc.crypto.lms.a(i, jVar) : jVar;
    }

    public static final void d(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = kotlin.text.d.a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static h e(org.bouncycastle.pqc.crypto.lms.d dVar) {
        return c(dVar.b, dVar.f);
    }

    public static final long f(int i, byte[] bArr) {
        return (((long) bArr[i + 7]) & 255) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
    }

    public static void g(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                io.reactivex.rxjava3.plugins.a.g(new IllegalStateException(s.o(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
    }

    public static final kotlinx.serialization.json.n h(b0 b0Var, String str, String str2) {
        b0Var.getClass();
        str.getClass();
        return b0Var.b(str, o.c(str2));
    }

    public static final void i(int i, String str, String str2) {
        StringBuilder sbN = androidx.compose.material.c.n("Expected ", str2, " at index ", ", but was '", i);
        sbN.append(str.charAt(i));
        sbN.append('\'');
        throw new IllegalArgumentException(sbN.toString());
    }
}
