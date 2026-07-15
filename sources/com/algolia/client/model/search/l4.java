package com.algolia.client.model.search;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l4 implements kotlinx.serialization.internal.b0 {
    public static final l4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l4 l4Var = new l4();
        a = l4Var;
        kotlinx.serialization.internal.e0 e0Var = new kotlinx.serialization.internal.e0("com.algolia.client.model.search.ReRankingApplyFilter.StringValue", l4Var);
        e0Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = e0Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String strW = cVar.o(descriptor).w();
        strW.getClass();
        return new n4(strW);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        String str = ((n4) obj).a;
        kotlinx.serialization.encoding.d dVarN = dVar.n(descriptor);
        if (dVarN == null) {
            return;
        }
        dVarN.F(str);
    }
}
