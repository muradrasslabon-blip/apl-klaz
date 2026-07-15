package androidx.compose.foundation.lazy;

import androidx.compose.runtime.y2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p extends kotlin.jvm.internal.z {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.b = i2;
    }

    @Override // kotlin.reflect.f
    public final Object get() {
        switch (this.b) {
            case 0:
                return ((y2) this.receiver).getValue();
            case 1:
                return ((y2) this.receiver).getValue();
            case 2:
                return ((y2) this.receiver).getValue();
            case 3:
                return ((y2) this.receiver).getValue();
            case 4:
                return ((y2) this.receiver).getValue();
            case 5:
                return ((y2) this.receiver).getValue();
            default:
                return this.receiver.getClass().getSimpleName();
        }
    }
}
