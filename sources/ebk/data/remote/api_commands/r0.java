package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface r0 {
    @retrofit2.http.f("/liberty/delivery/api/v1/experiments")
    Object a(@retrofit2.http.t("luckyNumber") String str, @retrofit2.http.t("appVersion") String str2, @retrofit2.http.t("kaUserId") String str3, @retrofit2.http.t("platform") String str4, Continuation<? super ebk.data.entities.models.minilabs.f> continuation);
}
