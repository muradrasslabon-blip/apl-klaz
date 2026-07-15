package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends b implements Iterable {
    @Override // androidx.constraintlayout.core.parser.b, androidx.constraintlayout.core.parser.c
    public final Object clone() {
        return (g) super.clone();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        f fVar = new f();
        fVar.b = 0;
        fVar.a = this;
        return fVar;
    }

    @Override // androidx.constraintlayout.core.parser.b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final g clone() {
        return (g) super.clone();
    }
}
