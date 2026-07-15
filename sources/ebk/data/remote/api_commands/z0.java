package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface z0 {
    @retrofit2.http.o("postad/api/v2/generate-ad")
    Object a(@retrofit2.http.a ebk.data.entities.models.post_ad_ai.o oVar, Continuation<? super ebk.data.entities.models.post_ad_ai.r> continuation);
}
