package ebk.ui.common.compose;

import java.util.Collection;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.collections.immutable.b b;

    public /* synthetic */ w0(int i, kotlinx.collections.immutable.b bVar) {
        this.a = i;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iB;
        int i = this.a;
        Collection collection = this.b;
        switch (i) {
            case 0:
                iB = ((kotlin.collections.a) collection).b();
                break;
            default:
                iB = ((kotlin.collections.a) collection).b();
                break;
        }
        return Integer.valueOf(iB);
    }
}
