package de.kleinanzeigen.imagepicker.editor.composables;

import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ c(Function1 function1, int i) {
        this.a = i;
        this.b = function1;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object emit(Object obj, Continuation continuation) {
        int i = this.a;
        c0 c0Var = c0.a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(new Integer(((Number) obj).intValue()));
                break;
            case 1:
                function1.invoke((String) obj);
                break;
            case 2:
                function1.invoke(new Integer(((Number) obj).intValue()));
                break;
            default:
                function1.invoke(new Integer(((Number) obj).intValue()));
                break;
        }
        return c0Var;
    }
}
