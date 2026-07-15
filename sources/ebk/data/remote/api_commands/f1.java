package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface f1 {
    @retrofit2.http.o("/api/users/{userId}/account/changecontactname")
    Object a(@retrofit2.http.s("userId") String str, @retrofit2.http.a ebk.data.entities.models.user_profile.s sVar, Continuation<? super kotlin.c0> continuation);
}
