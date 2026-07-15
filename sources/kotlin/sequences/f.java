package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements h {
    public final h a;
    public final boolean b;
    public final Function1 c;

    public f(h hVar, boolean z, Function1 function1) {
        this.a = hVar;
        this.b = z;
        this.c = function1;
    }

    @Override // kotlin.sequences.h
    public final Iterator iterator() {
        return new e(this);
    }
}
