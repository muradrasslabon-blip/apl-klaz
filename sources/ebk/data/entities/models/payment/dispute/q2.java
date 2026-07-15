package ebk.data.entities.models.payment.dispute;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q2 {
    public static String a(r2 r2Var) {
        r2Var.getClass();
        switch (p2.a[r2Var.ordinal()]) {
            case 1:
                return "DHL";
            case 2:
                return "Hermes";
            case 3:
                return "DPD";
            case 4:
                return "GLS";
            case 5:
                return "Deutsche Post";
            case 6:
                return "Sonstiges";
            case 7:
                return "";
            default:
                androidx.transition.l0.r();
                return null;
        }
    }

    public final kotlinx.serialization.b serializer() {
        return (kotlinx.serialization.b) r2.$cachedSerializer$delegate.getValue();
    }
}
