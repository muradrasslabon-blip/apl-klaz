package ebk.ui.flag.info.state;

import ebk.ui.flag.info.FlagInfoInitData;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean a;
    public final FlagInfoInitData b;

    public a(boolean z, FlagInfoInitData flagInfoInitData) {
        flagInfoInitData.getClass();
        this.a = z;
        this.b = flagInfoInitData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && n.d(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FlagInfoViewState(isMultiStepEnabled=" + this.a + ", initData=" + this.b + ")";
    }
}
