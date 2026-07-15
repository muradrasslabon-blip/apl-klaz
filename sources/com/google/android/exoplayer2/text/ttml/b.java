package com.google.android.exoplayer2.text.ttml;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.common.collect.n0;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final Pattern d = Pattern.compile("\\s+");
    public static final n0 e = n0.k(2, "auto", DevicePublicKeyStringDef.NONE);
    public static final n0 f = n0.k(3, "dot", "sesame", "circle");
    public static final n0 g = n0.k(2, "filled", "open");
    public static final n0 h = n0.k(3, "after", "before", "outside");
    public final int a;
    public final int b;
    public final int c;

    public b(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
