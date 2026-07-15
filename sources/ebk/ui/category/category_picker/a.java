package ebk.ui.category.category_picker;

import ebk.ui.search2.srp.custom_views.refine.SRPRefineCustomView;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CategoryPickerCustomView b;

    public /* synthetic */ a(CategoryPickerCustomView categoryPickerCustomView, int i) {
        this.a = i;
        this.b = categoryPickerCustomView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        CategoryPickerCustomView categoryPickerCustomView = this.b;
        switch (i) {
            case 0:
                CategoryPickerCustomView.a(categoryPickerCustomView);
                break;
            default:
                i[] iVarArr = SRPRefineCustomView.f;
                categoryPickerCustomView.d();
                break;
        }
        return c0Var;
    }
}
