package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i2 {
    public static final i2 b = new i2(null, 63);
    public final Function1 a;

    public i2(Function1 function1, int i) {
        this.a = (i & 16) != 0 ? null : function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i2) && this.a == ((i2) obj).a;
    }

    public final int hashCode() {
        Function1 function1 = this.a;
        return (function1 != null ? function1.hashCode() : 0) * 31;
    }
}
