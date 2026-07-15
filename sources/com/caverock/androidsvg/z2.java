package com.caverock.androidsvg;

import com.adjust.sdk.Constants;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z2 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(13);
        a = map;
        Integer numValueOf = Integer.valueOf(Constants.MINIMAL_ERROR_STATUS_CODE);
        map.put(Constants.NORMAL, numValueOf);
        map.put("bold", 700);
        com.adyen.checkout.components.core.internal.data.model.i.s(1, map, "bolder", -1, "lighter");
        com.adyen.checkout.components.core.internal.data.model.i.s(100, map, "100", TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, "200");
        map.put("300", 300);
        map.put("400", numValueOf);
        com.adyen.checkout.components.core.internal.data.model.i.s(500, map, "500", 600, "600");
        com.adyen.checkout.components.core.internal.data.model.i.D(map, "700", 700, 800, "800");
        map.put("900", 900);
    }
}
