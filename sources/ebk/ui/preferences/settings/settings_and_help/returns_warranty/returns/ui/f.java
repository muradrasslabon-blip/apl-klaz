package ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.ui;

import androidx.activity.compose.r;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ r b;

    public /* synthetic */ f(r rVar, int i) {
        this.a = i;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        r rVar = this.b;
        switch (i) {
            case 0:
                rVar.a(new String[]{"application/pdf"});
                break;
            case 1:
                rVar.a(new String[]{"application/pdf"});
                break;
            case 2:
                rVar.a(new String[]{"image/*"});
                break;
            default:
                rVar.a(new String[]{"application/pdf"});
                break;
        }
        return c0Var;
    }
}
