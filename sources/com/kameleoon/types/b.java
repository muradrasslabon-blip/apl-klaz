package com.kameleoon.types;

import androidx.camera.camera2.adapter.b0;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final HashMap a;
    public final boolean b;
    public final ArrayList c;
    public final String d;

    public b(HashMap map, boolean z, ArrayList arrayList, String str) {
        this.a = map;
        this.b = z;
        this.c = arrayList;
        this.d = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureFlag(variations=");
        sb.append(this.a);
        sb.append(", environmentEnabled=");
        sb.append(this.b);
        sb.append(", rules=");
        sb.append(this.c);
        sb.append(", defaultVariationKey=");
        return b0.d(this.d, ")", sb);
    }
}
