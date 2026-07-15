package de.kleinanzeigen.imagepicker.editor.composables;

import androidx.compose.runtime.b1;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import kotlin.text.z;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b extends k implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ b1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Function1 function1, b1 b1Var, int i) {
        super(0, m.class, "onDone", "EditTitleBottomSheet$onDone(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)V", 0);
        this.a = i;
        switch (i) {
            case 1:
                this.b = function1;
                this.c = b1Var;
                super(0, m.class, "onDone", "EditTitleBottomSheet$onDone(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            case 2:
                this.b = function1;
                this.c = b1Var;
                super(0, m.class, "onDone", "EditTitleBottomSheet$onDone(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.b = function1;
                this.c = b1Var;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(z.w0(120, (String) b1Var.getValue()));
                break;
            case 1:
                function1.invoke(z.w0(120, (String) b1Var.getValue()));
                break;
            default:
                function1.invoke(z.w0(120, (String) b1Var.getValue()));
                break;
        }
        return c0Var;
    }
}
