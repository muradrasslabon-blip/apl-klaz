package ebk.ui.location2.picker;

import ebk.data.entities.models.location.EbkLocation;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LocationPickerCustomView b;

    public /* synthetic */ b(LocationPickerCustomView locationPickerCustomView, int i) {
        this.a = i;
        this.b = locationPickerCustomView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        LocationPickerCustomView locationPickerCustomView = this.b;
        switch (i) {
            case 0:
                LocationPickerCustomView.k(locationPickerCustomView, (EbkLocation) obj);
                break;
            case 1:
                LocationPickerCustomView.d(locationPickerCustomView, ((Boolean) obj).booleanValue());
                break;
            case 2:
                LocationPickerCustomView.j(locationPickerCustomView, (String) obj);
                break;
            default:
                LocationPickerCustomView.e(locationPickerCustomView, ((Integer) obj).intValue());
                break;
        }
        return c0Var;
    }
}
