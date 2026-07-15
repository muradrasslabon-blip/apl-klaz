package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements q, kotlin.jvm.internal.h {
    public final /* synthetic */ Function0 a;

    public m0(Function0 function0) {
        this.a = function0;
    }

    @Override // androidx.compose.foundation.text.selection.q
    public final /* synthetic */ long a() {
        return ((androidx.compose.ui.geometry.b) this.a.invoke()).a;
    }

    @Override // kotlin.jvm.internal.h
    public final kotlin.e c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q) || !(obj instanceof kotlin.jvm.internal.h)) {
            return false;
        }
        return kotlin.jvm.internal.n.d(this.a, ((kotlin.jvm.internal.h) obj).c());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
