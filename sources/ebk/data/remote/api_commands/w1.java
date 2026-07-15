package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface w1 {
    @retrofit2.http.p("/api/users/{sendUserId}/ratings/{receiveUserId}/{adId}")
    Object a(@retrofit2.http.s("sendUserId") String str, @retrofit2.http.s("receiveUserId") String str2, @retrofit2.http.s("adId") String str3, @retrofit2.http.a ebk.data.entities.models.messagebox.c1 c1Var, Continuation<? super kotlin.c0> continuation);
}
