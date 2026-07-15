package androidx.compose.material3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m3 implements PointerInputEventHandler {
    public static final m3 b = new m3(0);
    public static final m3 c = new m3(1);
    public final /* synthetic */ int a;

    public /* synthetic */ m3(int i) {
        this.a = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.w wVar, Continuation continuation) {
        int i = this.a;
        return kotlin.c0.a;
    }
}
