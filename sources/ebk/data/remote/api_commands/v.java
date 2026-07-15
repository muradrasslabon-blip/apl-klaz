package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface v {
    @retrofit2.http.k({"Accept: application/ebayk.v2+json", "application: ebayk-app.v2"})
    @retrofit2.http.o("api/users/current/gdpr-consent/archive")
    Object a(@retrofit2.http.a ebk.data.entities.models.gdpr2.c cVar, Continuation<? super kotlin.c0> continuation);
}
