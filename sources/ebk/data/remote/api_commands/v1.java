package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface v1 {
    @retrofit2.http.o("user-reputation-service/private/feedback/user-interactions")
    Object a(@retrofit2.http.a ebk.data.entities.models.messagebox.r1 r1Var, Continuation<? super kotlin.c0> continuation);
}
