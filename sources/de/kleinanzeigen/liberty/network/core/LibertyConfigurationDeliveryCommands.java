package de.kleinanzeigen.liberty.network.core;

import de.kleinanzeigen.liberty.liberty_configuration.g;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.f;
import retrofit2.http.t;
import retrofit2.http.u;
import retrofit2.l0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface LibertyConfigurationDeliveryCommands {
    static /* synthetic */ Object getAdConfigurationForSpecificGroup$default(LibertyConfigurationDeliveryCommands libertyConfigurationDeliveryCommands, String str, Map map, String str2, String str3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            UjDApXYJO.a.i("Super calls with default arguments not supported in this target, function: getAdConfigurationForSpecificGroup");
            return null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return libertyConfigurationDeliveryCommands.getAdConfigurationForSpecificGroup(str, map, str2, str3, continuation);
    }

    static /* synthetic */ Object getAdConfigurationForUUID$default(LibertyConfigurationDeliveryCommands libertyConfigurationDeliveryCommands, String str, Map map, String str2, String str3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            UjDApXYJO.a.i("Super calls with default arguments not supported in this target, function: getAdConfigurationForUUID");
            return null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return libertyConfigurationDeliveryCommands.getAdConfigurationForUUID(str, map, str2, str3, continuation);
    }

    @f("v1/settings")
    Object getAdConfigurationForSpecificGroup(@t("groupname") String str, @u Map<String, String> map, @t("enabledFeatures") String str2, @t("kaUserId") String str3, Continuation<? super l0<g>> continuation);

    @f("v1/settings")
    Object getAdConfigurationForUUID(@t("uuid") String str, @u Map<String, String> map, @t("enabledFeatures") String str2, @t("kaUserId") String str3, Continuation<? super l0<g>> continuation);
}
