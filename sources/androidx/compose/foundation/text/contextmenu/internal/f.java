package androidx.compose.foundation.text.contextmenu.internal;

import kotlin.c0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements androidx.compose.foundation.text.contextmenu.data.g {
    public final kotlinx.coroutines.channels.i a = kotlin.collections.builders.c.a(0, null, null, 7);

    @Override // androidx.compose.foundation.text.contextmenu.data.g
    public final void close() {
        this.a.c(c0.a);
    }
}
