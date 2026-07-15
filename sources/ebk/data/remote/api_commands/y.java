package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface y {
    @retrofit2.http.o("/api/features/insertion-fee")
    Object a(@retrofit2.http.a ebk.data.entities.models.insertion_fee.j jVar, Continuation<? super ebk.data.entities.models.insertion_fee.m> continuation);

    @retrofit2.http.f("/api/features/insertion-fee")
    Object b(@retrofit2.http.t("categoryId") String str, Continuation<? super ebk.data.entities.models.insertion_fee.m> continuation);
}
