package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface s0 {
    @retrofit2.http.f("/mortgage/settings")
    Object a(@retrofit2.http.t("purchasePrice") int i, Continuation<? super ebk.data.entities.models.mortgage.o> continuation);

    @retrofit2.http.o("/mortgage/calculate-mortgage")
    Object b(@retrofit2.http.a ebk.data.entities.models.mortgage.i iVar, Continuation<? super ebk.data.entities.models.mortgage.l> continuation);
}
