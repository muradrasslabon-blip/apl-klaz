package ebk.data.remote.api_commands;

import ebk.data.entities.models.e3;
import ebk.data.entities.models.h3;
import ebk.data.entities.models.k3;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface n1 {
    @retrofit2.http.k({"X-Mobile-Client: de.ebay-kleinanzeigen.android.app"})
    @retrofit2.http.o("https://m.mobile.de/svc/track/")
    Object a(@retrofit2.http.a e3 e3Var, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.o("api/tracking/odin/seller-website-click ")
    Object b(@retrofit2.http.a h3 h3Var, Continuation<? super kotlin.c0> continuation);

    @retrofit2.http.o("api/tracking/odin/share-ad")
    Object c(@retrofit2.http.a k3 k3Var, Continuation<? super kotlin.c0> continuation);
}
