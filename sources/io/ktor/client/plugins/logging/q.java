package io.ktor.client.plugins.logging;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ io.ktor.utils.io.t b;

    public /* synthetic */ q(io.ktor.utils.io.t tVar, int i) {
        this.a = i;
        this.b = tVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        io.ktor.client.statement.b bVar = (io.ktor.client.statement.b) obj;
        switch (this.a) {
            case 0:
                bVar.getClass();
                break;
        }
        return this.b;
    }
}
