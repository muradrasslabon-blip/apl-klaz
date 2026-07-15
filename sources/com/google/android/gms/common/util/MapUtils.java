package com.google.android.gms.common.util;

import androidx.compose.material.c;
import com.adyen.checkout.components.core.Address;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class MapUtils {
    public static void writeStringMapToJson(StringBuilder sb, HashMap<String, String> map) {
        sb.append("{");
        boolean z = true;
        for (String str : map.keySet()) {
            if (!z) {
                sb.append(",");
            }
            String str2 = map.get(str);
            c.z(sb, "\"", str, "\":");
            if (str2 == null) {
                sb.append(Address.ADDRESS_NULL_PLACEHOLDER);
            } else {
                c.z(sb, "\"", str2, "\"");
            }
            z = false;
        }
        sb.append("}");
    }
}
