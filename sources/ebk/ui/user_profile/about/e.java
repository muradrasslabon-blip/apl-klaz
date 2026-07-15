package ebk.ui.user_profile.about;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ g c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(g gVar, int i) {
        super(0);
        this.b = i;
        this.c = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.b;
        g gVar = this.c;
        switch (i) {
            case 0:
                return gVar.requireActivity().getViewModelStore();
            case 1:
                return gVar.requireActivity().getDefaultViewModelCreationExtras();
            default:
                return gVar;
        }
    }
}
