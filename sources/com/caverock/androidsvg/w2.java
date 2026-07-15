package com.caverock.androidsvg;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w2 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(10);
        a = map;
        map.put(DevicePublicKeyStringDef.NONE, u.none);
        map.put("xMinYMin", u.xMinYMin);
        map.put("xMidYMin", u.xMidYMin);
        map.put("xMaxYMin", u.xMaxYMin);
        map.put("xMinYMid", u.xMinYMid);
        map.put("xMidYMid", u.xMidYMid);
        map.put("xMaxYMid", u.xMaxYMid);
        map.put("xMinYMax", u.xMinYMax);
        map.put("xMidYMax", u.xMidYMax);
        map.put("xMaxYMax", u.xMaxYMax);
    }
}
