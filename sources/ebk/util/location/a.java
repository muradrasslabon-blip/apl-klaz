package ebk.util.location;

import ebk.data.entities.models.location.EbkLocation;
import ebk.data.entities.models.location.SelectedLocation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final EbkLocation a;
    public static final SelectedLocation b;

    static {
        EbkLocation ebkLocation = new EbkLocation("0", "Deutschland", Double.valueOf(51.133335d), Double.valueOf(10.416667d), Double.valueOf(500.0d), 68);
        a = ebkLocation;
        b = new SelectedLocation(ebkLocation, 0, Boolean.TRUE);
    }
}
