package ebk.data.entities.models.user_profile;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d0 implements kotlinx.serialization.internal.b0 {
    public static final d0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        kotlinx.serialization.internal.e0 e0Var = new kotlinx.serialization.internal.e0("ebk.data.entities.models.user_profile.Time", d0Var);
        e0Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = e0Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.encoding.c cVarO = cVar.o(descriptor);
        o1 o1Var = o1.a;
        cVarO.getClass();
        o1.b.getClass();
        return new Time((String) (cVarO.z() ? cVarO.y(o1Var) : null));
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        String str = ((Time) obj).a;
        kotlinx.serialization.encoding.d dVarN = dVar.n(descriptor);
        if (dVarN == null) {
            return;
        }
        dVarN.A(o1.a, str);
    }
}
