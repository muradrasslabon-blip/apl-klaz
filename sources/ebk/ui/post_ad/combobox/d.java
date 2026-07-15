package ebk.ui.post_ad.combobox;

import androidx.compose.runtime.b1;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Function0 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ j b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ FocusRequester e;
    public final /* synthetic */ b1 f;

    public d(Function1 function1, j jVar, Function1 function12, Function1 function13, FocusRequester focusRequester, b1 b1Var) {
        this.a = function1;
        this.b = jVar;
        this.c = function12;
        this.d = function13;
        this.e = focusRequester;
        this.f = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.a;
        j jVar = this.b;
        if (((Boolean) function1.invoke(jVar)).booleanValue()) {
            this.c.invoke(jVar);
            this.f.setValue(Boolean.FALSE);
        } else {
            Function1 function12 = this.d;
            if (function12 != null) {
                function12.invoke(jVar.a + " ");
            }
            FocusRequester.b(this.e);
        }
        return c0.a;
    }
}
