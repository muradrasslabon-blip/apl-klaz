package androidx.compose.ui.text.platform;

import androidx.compose.runtime.y2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements y2 {
    public final boolean a;

    public j(boolean z) {
        this.a = z;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return Boolean.valueOf(this.a);
    }
}
