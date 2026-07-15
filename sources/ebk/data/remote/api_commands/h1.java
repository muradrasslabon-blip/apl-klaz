package ebk.data.remote.api_commands;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface h1 {
    @retrofit2.http.f("pudo/api/v1/locations")
    Object a(@retrofit2.http.t("latitude") double d, @retrofit2.http.t("longitude") double d2, @retrofit2.http.t("carrier") List<String> list, @retrofit2.http.t("radius") int i, @retrofit2.http.t("limit") int i2, Continuation<? super ebk.data.entities.models.payment.pudo.o> continuation);
}
