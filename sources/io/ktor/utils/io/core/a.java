package io.ktor.utils.io.core;

import androidx.appcompat.app.s;
import java.io.EOFException;
import kotlin.ranges.f;
import kotlinx.io.i;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.internal.i1;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static void a(int i) {
        if (2 > i || i >= 37) {
            q0.c(new f(2, 36, 1), s.z(i, "radix ", " was not in valid range "));
        }
    }

    public static final long b(i iVar, long j) throws EOFException {
        iVar.getClass();
        iVar.request(j);
        long jMin = Math.min(j, iVar.c().c);
        iVar.c().skip(jMin);
        return jMin;
    }

    public static final boolean c(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static int d(int i) {
        int i2 = i & 65535;
        int i3 = (i2 | (i2 << 8)) & 16711935;
        int i4 = (i3 | (i3 << 4)) & 252645135;
        int i5 = (i4 | (i4 << 2)) & 858993459;
        return (i5 | (i5 << 1)) & 1431655765;
    }

    public static final kotlin.jvm.internal.f e(e eVar) {
        eVar.getClass();
        if (eVar instanceof kotlinx.serialization.descriptors.b) {
            return ((kotlinx.serialization.descriptors.b) eVar).b;
        }
        if (eVar instanceof i1) {
            return e(((i1) eVar).a);
        }
        return null;
    }

    public static final long f(i iVar) {
        iVar.getClass();
        return iVar.c().c;
    }

    public static boolean g(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
