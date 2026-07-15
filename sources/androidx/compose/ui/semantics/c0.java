package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public final String a;
    public final Function2 b;
    public final boolean c;

    public c0(String str, Function2 function2) {
        this.a = str;
        this.b = function2;
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ c0(String str) {
        this(str, n.v);
    }

    public c0(String str, int i) {
        this(str);
        this.c = true;
    }

    public c0(String str, boolean z, Function2 function2) {
        this(str, function2);
        this.c = z;
    }
}
