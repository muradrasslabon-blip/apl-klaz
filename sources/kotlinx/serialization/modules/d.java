package kotlinx.serialization.modules;

import androidx.transition.l0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.n0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;
    public final boolean f;

    public d(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
        this.f = z;
    }

    public final void a(e eVar) {
        for (Map.Entry entry : this.a.entrySet()) {
            kotlin.jvm.internal.f fVar = (kotlin.jvm.internal.f) entry.getKey();
            c cVar = (c) entry.getValue();
            if (cVar instanceof a) {
                fVar.getClass();
                ebk.util.serializers.a aVar = ebk.util.serializers.a.a;
                eVar.e(fVar);
            } else {
                if (!(cVar instanceof b)) {
                    l0.r();
                    return;
                }
                eVar.d(fVar, ((b) cVar).a);
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            kotlin.jvm.internal.f fVar2 = (kotlin.jvm.internal.f) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                kotlin.jvm.internal.f fVar3 = (kotlin.jvm.internal.f) entry3.getKey();
                kotlinx.serialization.b bVar = (kotlinx.serialization.b) entry3.getValue();
                fVar2.getClass();
                fVar3.getClass();
                bVar.getClass();
                eVar.g(fVar2, fVar3, bVar);
            }
        }
        for (Map.Entry entry4 : this.c.entrySet()) {
            kotlin.jvm.internal.f fVar4 = (kotlin.jvm.internal.f) entry4.getKey();
            Function1 function1 = (Function1) entry4.getValue();
            fVar4.getClass();
            function1.getClass();
            n0.c(1, function1);
            eVar.a(fVar4, function1);
        }
        for (Map.Entry entry5 : this.e.entrySet()) {
            kotlin.jvm.internal.f fVar5 = (kotlin.jvm.internal.f) entry5.getKey();
            Function1 function12 = (Function1) entry5.getValue();
            fVar5.getClass();
            function12.getClass();
            n0.c(1, function12);
            eVar.c(fVar5, function12);
        }
    }

    public final kotlinx.serialization.b b(kotlin.jvm.internal.f fVar, List list) {
        list.getClass();
        c cVar = (c) this.a.get(fVar);
        kotlinx.serialization.b bVarA = cVar != null ? cVar.a(list) : null;
        if (bVarA instanceof kotlinx.serialization.b) {
            return bVarA;
        }
        return null;
    }

    public final kotlinx.serialization.b c(kotlin.jvm.internal.f fVar, Object obj) {
        fVar.getClass();
        obj.getClass();
        if (fVar.h(obj)) {
            Map map = (Map) this.b.get(fVar);
            kotlinx.serialization.b bVar = map != null ? (kotlinx.serialization.b) map.get(k0.a(obj.getClass())) : null;
            kotlinx.serialization.b bVar2 = bVar instanceof kotlinx.serialization.b ? bVar : null;
            if (bVar2 != null) {
                return bVar2;
            }
            Object obj2 = this.c.get(fVar);
            Function1 function1 = n0.d(1, obj2) ? (Function1) obj2 : null;
            if (function1 != null) {
                return (kotlinx.serialization.b) function1.invoke(obj);
            }
        }
        return null;
    }
}
