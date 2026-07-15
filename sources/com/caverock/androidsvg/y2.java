package com.caverock.androidsvg;

import com.adjust.sdk.Constants;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y2 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap(9);
        a = map;
        f2 f2Var = f2.pt;
        map.put("xx-small", new l0(0.694f, f2Var));
        map.put("x-small", new l0(0.833f, f2Var));
        map.put(Constants.SMALL, new l0(10.0f, f2Var));
        map.put(Constants.MEDIUM, new l0(12.0f, f2Var));
        map.put(Constants.LARGE, new l0(14.4f, f2Var));
        map.put("x-large", new l0(17.3f, f2Var));
        map.put("xx-large", new l0(20.7f, f2Var));
        f2 f2Var2 = f2.percent;
        map.put("smaller", new l0(83.33f, f2Var2));
        map.put("larger", new l0(120.0f, f2Var2));
    }
}
