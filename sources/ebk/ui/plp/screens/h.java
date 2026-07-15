package ebk.ui.plp.screens;

import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.internal.e1;
import androidx.compose.ui.focus.FocusRequester;
import ebk.ui.common.compose.q1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements KeyboardActionHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.collections.immutable.e b;

    public /* synthetic */ h(kotlinx.collections.immutable.e eVar, int i) {
        this.a = i;
        this.b = eVar;
    }

    @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
    public final void a(e1 e1Var) {
        FocusRequester focusRequester;
        FocusRequester focusRequester2;
        FocusRequester focusRequester3;
        FocusRequester focusRequester4;
        FocusRequester focusRequester5;
        FocusRequester focusRequester6;
        FocusRequester focusRequester7;
        int i = this.a;
        kotlinx.collections.immutable.e eVar = this.b;
        switch (i) {
            case 0:
                q1 q1Var = (q1) eVar.get(ebk.ui.plp.state.d.Street);
                if (q1Var != null && (focusRequester = q1Var.b) != null) {
                    FocusRequester.b(focusRequester);
                    break;
                }
                break;
            case 1:
                q1 q1Var2 = (q1) eVar.get(ebk.ui.plp.state.d.ZipCode);
                if (q1Var2 != null && (focusRequester2 = q1Var2.b) != null) {
                    FocusRequester.b(focusRequester2);
                    break;
                }
                break;
            case 2:
                q1 q1Var3 = (q1) eVar.get(ebk.ui.plp.state.d.City);
                if (q1Var3 != null && (focusRequester3 = q1Var3.b) != null) {
                    FocusRequester.b(focusRequester3);
                    break;
                }
                break;
            case 3:
                q1 q1Var4 = (q1) eVar.get(ebk.ui.plp.state.d.FirstName);
                if (q1Var4 != null && (focusRequester4 = q1Var4.b) != null) {
                    FocusRequester.b(focusRequester4);
                    break;
                }
                break;
            case 4:
                q1 q1Var5 = (q1) eVar.get(ebk.ui.plp.state.d.LastName);
                if (q1Var5 != null && (focusRequester5 = q1Var5.b) != null) {
                    FocusRequester.b(focusRequester5);
                    break;
                }
                break;
            case 5:
                q1 q1Var6 = (q1) eVar.get(ebk.ui.plp.state.d.PhoneNumber);
                if (q1Var6 != null && (focusRequester6 = q1Var6.b) != null) {
                    FocusRequester.b(focusRequester6);
                    break;
                }
                break;
            default:
                q1 q1Var7 = (q1) eVar.get(ebk.ui.plp.state.d.PhoneNumber);
                if (q1Var7 != null && (focusRequester7 = q1Var7.b) != null) {
                    FocusRequester.b(focusRequester7);
                    break;
                }
                break;
        }
    }
}
