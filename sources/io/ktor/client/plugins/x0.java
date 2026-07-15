package io.ktor.client.plugins;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 implements io.ktor.client.plugins.api.a {
    public static final x0 b = new x0(1);
    public static final x0 c = new x0(2);
    public static final x0 d = new x0(3);
    public final /* synthetic */ int a;

    public /* synthetic */ x0(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.a
    public void a(io.ktor.client.c cVar, kotlin.coroutines.jvm.internal.i iVar) {
        int i = 2;
        Continuation continuation = null;
        switch (this.a) {
            case 1:
                cVar.getClass();
                com.mikepenz.aboutlibraries.b bVar = new com.mikepenz.aboutlibraries.b("ObservableContent", i);
                io.ktor.client.request.f fVar = cVar.e;
                fVar.f(io.ktor.client.request.f.j, bVar);
                fVar.g(bVar, new a((kotlin.jvm.functions.n) iVar, continuation, 0));
                break;
            case 2:
                cVar.getClass();
                cVar.e.g(io.ktor.client.request.f.j, new a((kotlin.jvm.functions.n) iVar, continuation, 1));
                break;
            default:
                cVar.getClass();
                cVar.e.g(io.ktor.client.request.f.g, new w0((kotlin.jvm.functions.n) iVar, continuation, i));
                break;
        }
    }
}
