package ebk.design.compose.components.chip;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FocusRequester b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ a(FocusRequester focusRequester, Function0 function0, int i) {
        this.a = i;
        this.b = focusRequester;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Function0 function0 = this.c;
        FocusRequester focusRequester = this.b;
        switch (i) {
            case 0:
                FocusRequester.b(focusRequester);
                function0.invoke();
                return Boolean.TRUE;
            default:
                FocusRequester.b(focusRequester);
                function0.invoke();
                return c0.a;
        }
    }
}
