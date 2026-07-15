package kotlin.collections;

import androidx.collection.d1;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements kotlin.sequences.h {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ s(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kotlin.sequences.h
    public final Iterator iterator() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return new d1((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new kotlin.io.l(this);
            case 3:
                return io.ktor.utils.io.charsets.b.e((Function2) obj);
            case 4:
                return new kotlin.sequences.l((ebk.usecases.messagebox.x) obj);
            default:
                return new kotlin.text.h((String) obj);
        }
    }
}
