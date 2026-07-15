package ebk.data.entities.models.gdpr2;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements kotlinx.serialization.b {
    public static final l a = new l();
    public static final kotlinx.serialization.descriptors.e b = io.ktor.utils.io.charsets.b.a(o1.a, kotlinx.serialization.internal.g.a).d;

    public static boolean b(String str, LinkedHashMap linkedHashMap) {
        Boolean bool = (Boolean) linkedHashMap.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        if (!(cVar instanceof kotlinx.serialization.json.l)) {
            com.google.gson.internal.b.n("Failed requirement.");
            return null;
        }
        kotlinx.serialization.json.n nVarI = ((kotlinx.serialization.json.l) cVar).i();
        nVarI.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((kotlinx.serialization.json.a0) nVarI).a.entrySet()) {
            String str = (String) entry.getKey();
            Boolean boolB = kotlinx.serialization.json.internal.j0.b(kotlinx.serialization.json.o.i((kotlinx.serialization.json.n) entry.getValue()).b());
            if (boolB != null) {
                linkedHashMap.put(str, boolB);
            }
        }
        return new k(b("googleAdvertisingFeaturesAllowed", linkedHashMap), b("firebaseAnalyticsAllowed", linkedHashMap), b("criteoAllowed", linkedHashMap), b("facebookAllowed", linkedHashMap), b("amazonAdvertisingAllowed", linkedHashMap), b("microsoftAdvertisingAllowed", linkedHashMap), b("microsoftClarityAllowed", linkedHashMap), b("theTradeDeskEUIDAllowed", linkedHashMap), b("platinumPersonalisationAllowed", linkedHashMap), b("brazeAllowed", linkedHashMap), b("zeotapAllowed", linkedHashMap), linkedHashMap);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        if (!(dVar instanceof kotlinx.serialization.json.r)) {
            com.google.gson.internal.b.n("Failed requirement.");
            return;
        }
        kotlin.collections.builders.f fVar = new kotlin.collections.builders.f();
        for (Map.Entry entry : kVar.l.entrySet()) {
            String str = (String) entry.getKey();
            Boolean bool = (Boolean) entry.getValue();
            bool.getClass();
            fVar.put(str, kotlinx.serialization.json.o.a(bool));
        }
        ((kotlinx.serialization.json.r) dVar).j(new kotlinx.serialization.json.a0(fVar.b()));
    }
}
