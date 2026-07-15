package androidx.compose.ui.tooling.data;

import androidx.compose.ui.unit.k;
import java.util.Collection;
import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final Object a;
    public final String b;
    public final i c;
    public final Object d;
    public final k e;
    public final Collection f;
    public final Collection g;

    public d(Object obj, String str, i iVar, Object obj2, k kVar, Collection collection, Collection collection2) {
        this.a = obj;
        this.b = str;
        this.c = iVar;
        this.d = obj2;
        this.e = kVar;
        this.f = collection;
        this.g = collection2;
    }

    public List a() {
        return g0.a;
    }
}
