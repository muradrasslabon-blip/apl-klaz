package com.auth0.android.result;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {
    public final String a;
    public final List b;
    public final Map c;

    public c(Map map, List list, String str) {
        this.a = str;
        this.b = list;
        this.c = map;
    }
}
