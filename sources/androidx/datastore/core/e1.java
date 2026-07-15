package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements kotlin.coroutines.e {
    public static final e1 a = new e1();

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006f -> B:27:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.io.FileOutputStream r12, kotlin.coroutines.jvm.internal.c r13) throws java.io.IOException {
        /*
            boolean r0 = r13 instanceof androidx.datastore.core.k0
            if (r0 == 0) goto L13
            r0 = r13
            androidx.datastore.core.k0 r0 = (androidx.datastore.core.k0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.datastore.core.k0 r0 = new androidx.datastore.core.k0
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.l
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2c
            long r4 = r0.k
            java.io.FileOutputStream r12 = r0.j
            kotlin.p.n(r13)
            r13 = r0
            goto L72
        L2c:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r12)
            r12 = 0
            return r12
        L33:
            kotlin.p.n(r13)
            r4 = 10
            r13 = r0
        L39:
            r6 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L77
            java.nio.channels.FileChannel r6 = r12.getChannel()     // Catch: java.io.IOException -> L55
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = 0
            r7 = 0
            java.nio.channels.FileLock r0 = r6.lock(r7, r9, r11)     // Catch: java.io.IOException -> L55
            r0.getClass()     // Catch: java.io.IOException -> L55
            r1 = r0
            goto L8a
        L55:
            r0 = move-exception
            java.lang.String r2 = r0.getMessage()
            if (r2 == 0) goto L76
            java.lang.String r6 = "Resource deadlock would occur"
            r7 = 0
            boolean r2 = kotlin.text.x.y(r2, r6, r7)
            if (r2 != r3) goto L76
            r13.j = r12
            r13.k = r4
            r13.m = r3
            java.lang.Object r0 = kotlinx.coroutines.b0.m(r4, r13)
            if (r0 != r1) goto L72
            goto L8a
        L72:
            r6 = 2
            long r4 = r4 * r6
            goto L39
        L76:
            throw r0
        L77:
            java.nio.channels.FileChannel r6 = r12.getChannel()
            r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r11 = 0
            r7 = 0
            java.nio.channels.FileLock r1 = r6.lock(r7, r9, r11)
            r1.getClass()
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.e1.a(java.io.FileOutputStream, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }
}
