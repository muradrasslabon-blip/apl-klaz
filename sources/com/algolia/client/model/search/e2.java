package com.algolia.client.model.search;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e2 implements kotlinx.serialization.internal.b0 {
    public static final e2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e2 e2Var = new e2();
        a = e2Var;
        kotlinx.serialization.internal.e0 e0Var = new kotlinx.serialization.internal.e0("com.algolia.client.model.search.IgnorePlurals.ListOfSupportedLanguageValue", e2Var);
        e0Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = e0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{g2.b[0].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        List list = (List) cVar.o(descriptor).y(new kotlinx.serialization.internal.d(r6.Companion.serializer(), 0));
        f2 f2Var = g2.Companion;
        list.getClass();
        return new g2(list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        List list = ((g2) obj).a;
        kotlinx.serialization.encoding.d dVarN = dVar.n(descriptor);
        if (dVarN == null) {
            return;
        }
        dVarN.o(new kotlinx.serialization.internal.d(r6.Companion.serializer(), 0), list);
    }
}
