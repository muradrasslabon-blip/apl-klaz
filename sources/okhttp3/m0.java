package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m0 implements Closeable {
    public static final l0 b;
    public k0 a;

    static {
        okio.h hVar = okio.h.d;
        hVar.getClass();
        okio.e eVar = new okio.e();
        eVar.S(hVar);
        b = new l0(null, hVar.a.length, eVar);
    }

    public abstract okio.g N0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final byte[] a() throws IOException {
        long jD = d();
        byte[] th = null;
        if (jD > 2147483647L) {
            okhttp3.internal.f.i(androidx.appcompat.app.s.o(jD, "Cannot buffer entire body for content length: "));
            return null;
        }
        okio.g gVarN0 = N0();
        try {
            byte[] bArrD0 = gVarN0.d0();
            try {
                gVarN0.close();
            } catch (Throwable th2) {
                th = th2;
            }
            byte[] bArr = th;
            th = bArrD0;
            th = bArr;
        } catch (Throwable th3) {
            th = th3;
            if (gVarN0 != null) {
                try {
                    gVarN0.close();
                } catch (Throwable th4) {
                    kotlin.d.b(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        int length = th.length;
        if (jD == -1 || jD == length) {
            return th;
        }
        throw new IOException("Content-Length (" + jD + ") and stream length (" + length + ") disagree");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        okhttp3.internal.e.b(N0());
    }

    public abstract long d();

    public abstract v e();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final String g() {
        Charset charsetA;
        okio.g gVarN0 = N0();
        String th = null;
        try {
            v vVarE = e();
            if (vVarE == null || (charsetA = v.a(vVarE)) == null) {
                charsetA = kotlin.text.a.a;
            }
            String strP0 = gVarN0.p0(okhttp3.internal.h.f(gVarN0, charsetA));
            try {
                gVarN0.close();
            } catch (Throwable th2) {
                th = th2;
            }
            String str = th;
            th = strP0;
            th = str;
        } catch (Throwable th3) {
            th = th3;
            if (gVarN0 != null) {
                try {
                    gVarN0.close();
                } catch (Throwable th4) {
                    kotlin.d.b(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }
}
