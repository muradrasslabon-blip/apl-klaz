package com.algolia.client.model.search;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m2 implements kotlinx.serialization.internal.b0 {
    public static final m2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m2 m2Var = new m2();
        a = m2Var;
        kotlinx.serialization.internal.e0 e0Var = new kotlinx.serialization.internal.e0("com.algolia.client.model.search.InsideBoundingBox.StringValue", m2Var);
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
        return new o2(strW);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        String str = ((o2) obj).a;
        kotlinx.serialization.encoding.d dVarN = dVar.n(descriptor);
        if (dVarN == null) {
            return;
        }
        dVarN.F(str);
    }
}
