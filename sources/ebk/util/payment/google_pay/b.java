package ebk.util.payment.google_pay;

import com.amazon.device.ads.DtbDeviceDataRetriever;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {
    public static final b b = new b(0);
    public static final b c = new b(1);
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "cancelled";
            default:
                return DtbDeviceDataRetriever.ORIENTATION_UNKNOWN;
        }
    }
}
