package io.ktor.http.cio;

import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements a0 {
    public final /* synthetic */ int a = 1;
    public final kotlin.coroutines.f b;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(kotlin.coroutines.f r18, io.ktor.utils.io.t r19, java.lang.String r20, java.lang.Long r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.a.<init>(kotlin.coroutines.f, io.ktor.utils.io.t, java.lang.String, java.lang.Long):void");
    }

    @Override // kotlinx.coroutines.a0
    public final kotlin.coroutines.f getCoroutineContext() {
        switch (this.a) {
        }
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "CoroutineScope(coroutineContext=" + this.b + ')';
            default:
                return super.toString();
        }
    }

    public a(kotlin.coroutines.f fVar) {
        this.b = fVar;
    }
}
