package com.algolia.client.model.search;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h6 implements kotlinx.serialization.internal.b0 {
    public static final h6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h6 h6Var = new h6();
        a = h6Var;
        kotlinx.serialization.internal.e0 e0Var = new kotlinx.serialization.internal.e0("com.algolia.client.model.search.SnippetResult.MapOfkotlinStringSnippetResultValue", h6Var);
        e0Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = e0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{j6.b[0].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Map map = (Map) cVar.o(descriptor).y(new kotlinx.serialization.internal.d0(kotlinx.serialization.internal.o1.a, new m(13), 1));
        i6 i6Var = j6.Companion;
        map.getClass();
        return new j6(map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Map map = ((j6) obj).a;
        kotlinx.serialization.encoding.d dVarN = dVar.n(descriptor);
        if (dVarN == null) {
            return;
        }
        dVarN.o(new kotlinx.serialization.internal.d0(kotlinx.serialization.internal.o1.a, new m(13), 1), map);
    }
}
