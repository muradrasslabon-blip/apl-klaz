package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface j1 {
    @retrofit2.http.f("api/users/{userId}/settings/chat-email")
    Object a(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.notifications.c> continuation);

    @retrofit2.http.p("api/users/{userId}/settings/marketing-opted-in")
    Object b(@retrofit2.http.s("userId") String str, @retrofit2.http.t("enabled") boolean z, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.f("api/users/{userId}/settings/marketing-opted-in")
    Object c(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.notifications.c> continuation);

    @retrofit2.http.p("api/users/{userId}/settings/chat-email")
    Object d(@retrofit2.http.s("userId") String str, @retrofit2.http.t("enabled") boolean z, Continuation<? super kotlin.c0> continuation);
}
