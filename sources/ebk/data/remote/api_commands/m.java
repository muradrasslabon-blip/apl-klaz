package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface m {
    @retrofit2.http.f("ux/ces/v2/eligibility")
    Object a(@retrofit2.http.t("categoryId") String str, @retrofit2.http.t("platform") String str2, @retrofit2.http.t("entrypoint") String str3, @retrofit2.http.t("userType") String str4, @retrofit2.http.i("Cookie") String str5, Continuation<? super retrofit2.l0<Boolean>> continuation);

    @retrofit2.http.o("ux/ces/v2/ces-comment")
    Object b(@retrofit2.http.i("Cookie") String str, @retrofit2.http.a ebk.data.entities.models.ces.c cVar, Continuation<? super retrofit2.l0<kotlin.c0>> continuation);
}
