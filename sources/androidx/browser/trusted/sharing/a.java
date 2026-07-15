package androidx.browser.trusted.sharing;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final List b;

    public a(String str, List list) {
        this.a = str;
        this.b = Collections.unmodifiableList(list);
    }
}
