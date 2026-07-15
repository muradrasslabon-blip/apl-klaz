package androidx.camera.core.impl;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    public static final g f = new g("camerax.core.captureConfig.rotation", Integer.TYPE, null);
    public static final g g = new g("camerax.core.captureConfig.jpegQuality", Integer.class, null);
    public static final g h = new g("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);
    public final ArrayList a;
    public final w1 b;
    public final int c;
    public final List d;
    public final u2 e;

    public u0(ArrayList arrayList, w1 w1Var, int i, ArrayList arrayList2, u2 u2Var) {
        this.a = arrayList;
        this.b = w1Var;
        this.c = i;
        this.d = Collections.unmodifiableList(arrayList2);
        this.e = u2Var;
    }

    public final Range a() {
        Range range = (Range) this.b.h(h, n.h);
        Objects.requireNonNull(range);
        return range;
    }
}
