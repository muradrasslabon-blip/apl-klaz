package androidx.camera.featurecombinationquery;

import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements e {
    public final ArrayList a;

    public a(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // androidx.camera.featurecombinationquery.e
    public final d a(SessionConfiguration sessionConfiguration) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            d dVarA = ((e) it.next()).a(sessionConfiguration);
            if (dVarA.b != 0) {
                return dVarA;
            }
        }
        return new d(0, 0);
    }
}
