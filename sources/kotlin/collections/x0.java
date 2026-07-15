package kotlin.collections;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class x0 extends w0 {
    public static Set c(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(o0.a(objArr.length));
        t.J(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static Set d(Object... objArr) {
        return t.M(objArr);
    }
}
