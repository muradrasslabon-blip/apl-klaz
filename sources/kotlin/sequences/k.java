package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements h {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterator b;

    public /* synthetic */ k(Iterator it, int i) {
        this.a = i;
        this.b = it;
    }

    @Override // kotlin.sequences.h
    public final Iterator iterator() {
        int i = this.a;
        return this.b;
    }
}
