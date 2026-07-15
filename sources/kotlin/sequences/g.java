package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements h {
    public final h a;
    public final Function1 b;
    public final Function1 c;

    public g(h hVar, Function1 function1, Function1 function12) {
        hVar.getClass();
        this.a = hVar;
        this.b = function1;
        this.c = function12;
    }

    @Override // kotlin.sequences.h
    public final Iterator iterator() {
        return new e(this);
    }
}
