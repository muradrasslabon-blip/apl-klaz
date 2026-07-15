package ebk.ui.location2.picker;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LocationPickerCustomView b;

    public /* synthetic */ a(LocationPickerCustomView locationPickerCustomView, int i) {
        this.a = i;
        this.b = locationPickerCustomView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        LocationPickerCustomView locationPickerCustomView = this.b;
        switch (i) {
            case 0:
                break;
            case 1:
                LocationPickerCustomView.c(locationPickerCustomView);
                break;
            case 2:
                LocationPickerCustomView.b(locationPickerCustomView);
                break;
            default:
                LocationPickerCustomView.g(locationPickerCustomView);
                break;
        }
        return c0Var;
    }
}
