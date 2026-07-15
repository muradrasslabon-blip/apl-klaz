package de.kleinanzeigen.liberty.unified_auction.serializers;

import java.util.Locale;
import kotlin.collections.t;
import kotlin.text.x;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.encoding.c;
import kotlinx.serialization.encoding.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements kotlinx.serialization.b {
    public static final a a = new a();
    public static final f b;

    static {
        e[] eVarArr = new e[0];
        if (x.K("AmazonFormat")) {
            com.google.gson.internal.b.n("Blank serial names are prohibited");
        } else {
            kotlinx.serialization.descriptors.a aVar = new kotlinx.serialization.descriptors.a("AmazonFormat");
            b = new f("AmazonFormat", j.b, aVar.c.size(), t.L(eVarArr), aVar);
        }
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(c cVar) {
        String upperCase = cVar.w().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        try {
            return de.kleinanzeigen.liberty.unified_auction.amazon.f.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            return de.kleinanzeigen.liberty.unified_auction.amazon.f.BANNER;
        }
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        de.kleinanzeigen.liberty.unified_auction.amazon.f fVar = (de.kleinanzeigen.liberty.unified_auction.amazon.f) obj;
        fVar.getClass();
        dVar.F(fVar.name());
    }
}
