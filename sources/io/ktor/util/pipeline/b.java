package io.ktor.util.pipeline;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {
    public final List b;
    public final kotlin.coroutines.f c;
    public Object d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object obj, List list, Object obj2, kotlin.coroutines.f fVar) {
        super(obj);
        obj.getClass();
        list.getClass();
        obj2.getClass();
        this.b = list;
        this.c = fVar;
        this.d = obj2;
    }

    @Override // io.ktor.util.pipeline.e
    public final Object a(Object obj, kotlin.coroutines.jvm.internal.c cVar) {
        this.e = 0;
        obj.getClass();
        this.d = obj;
        return c(cVar);
    }

    @Override // io.ktor.util.pipeline.e
    public final Object b() {
        return this.d;
    }

    @Override // io.ktor.util.pipeline.e
    public final Object c(Continuation continuation) {
        int i = this.e;
        if (i < 0) {
            return this.d;
        }
        if (i < this.b.size()) {
            return e(continuation);
        }
        this.e = -1;
        return this.d;
    }

    @Override // io.ktor.util.pipeline.e
    public final Object d(Object obj, Continuation continuation) {
        obj.getClass();
        this.d = obj;
        return c(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.util.pipeline.a
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.util.pipeline.a r0 = (io.ktor.util.pipeline.a) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.util.pipeline.a r0 = new io.ktor.util.pipeline.a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L2b
            if (r2 != r3) goto L24
            goto L2b
        L24:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r6)
            r6 = 0
            return r6
        L2b:
            kotlin.p.n(r7)
        L2e:
            int r7 = r6.e
            r2 = -1
            if (r7 != r2) goto L34
            goto L3e
        L34:
            java.util.List r4 = r6.b
            int r5 = r4.size()
            if (r7 < r5) goto L41
            r6.e = r2
        L3e:
            java.lang.Object r6 = r6.d
            return r6
        L41:
            java.lang.Object r2 = r4.get(r7)
            kotlin.jvm.functions.n r2 = (kotlin.jvm.functions.n) r2
            int r7 = r7 + 1
            r6.e = r7
            java.lang.Object r7 = r6.d
            r0.l = r3
            java.lang.Object r7 = r2.invoke(r6, r7, r0)
            if (r7 != r1) goto L2e
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.pipeline.b.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.a0
    public final kotlin.coroutines.f getCoroutineContext() {
        return this.c;
    }
}
