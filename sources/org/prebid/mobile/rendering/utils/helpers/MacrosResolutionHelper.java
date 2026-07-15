package org.prebid.mobile.rendering.utils.helpers;

import java.util.HashMap;
import java.util.Map;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.models.internal.MacrosModel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MacrosResolutionHelper {
    public static String a(HashMap map, String str) {
        if (map.isEmpty()) {
            LogUtil.c("MacrosResolutionHelper", "resolveAuctionMacros: Failed. Macros map is null or empty.");
            return str;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = ((MacrosModel) entry.getValue()).a;
            if (str3 == null) {
                str3 = "\\\\\"\\\\\"";
            }
            str = (str == null || str.isEmpty()) ? "" : str.replaceAll(str2, str3);
        }
        return str;
    }
}
