package nl.garvelink.iban;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final /* synthetic */ int a = 0;

    static {
        int i = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int i2 = 0;
        for (int i3 = 0; i3 < 111; i3++) {
            int i4 = b.b[i3] & 255;
            if (i4 > i2) {
                i2 = i4;
            }
            if (i4 < i) {
                i = i4;
            }
        }
    }
}
