package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    @retrofit2.http.f("api/users/{userId}/pro/allowPostNewAd")
    Object a(@retrofit2.http.s("userId") String str, Continuation<? super ebk.data.entities.models.ad.capping.c> continuation);
}
