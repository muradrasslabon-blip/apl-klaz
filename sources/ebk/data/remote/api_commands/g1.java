package ebk.data.remote.api_commands;

import ebk.data.entities.models.l2;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface g1 {
    @retrofit2.http.f("/promotion/communication/{campaignName}/interstitial?textFormat=html&imageFormat=png")
    Object a(@retrofit2.http.s("campaignName") String str, @retrofit2.http.t("interstitialGroup") String str2, Continuation<? super ebk.data.entities.models.w1> continuation);

    @retrofit2.http.f("/promotion/communication?textFormat=html&imageFormat=png")
    Object b(@retrofit2.http.t("interstitialGroup") String str, Continuation<? super l2> continuation);
}
