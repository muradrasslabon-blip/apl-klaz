package de.kleinanzeigen.liberty.ignite.model;

import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final h Companion = new h();
    public static final kotlin.h[] b = {j.e(k.PUBLICATION, new de.kleinanzeigen.liberty.dfp.b(29))};
    public final List a;

    public /* synthetic */ i(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            z0.j(i, 1, g.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && n.d(this.a, ((i) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("EcgNativeResponse(ads=", ")", this.a);
    }
}
