package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements kotlin.jvm.internal.h {
    public final /* synthetic */ Function1 a;

    public w(Function1 function1) {
        this.a = function1;
    }

    @Override // kotlin.jvm.internal.h
    public final kotlin.e c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.a, ((kotlin.jvm.internal.h) obj).c());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
