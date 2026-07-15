package kotlinx.datetime.internal.format.parser;

import java.util.List;
import kotlin.collections.e0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    public final List a;
    public final List b;

    public o(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(e0.S(this.a, ", ", null, null, null, 62));
        sb.append('(');
        return androidx.appcompat.app.s.v(sb, e0.S(this.b, ";", null, null, null, 62), ')');
    }
}
