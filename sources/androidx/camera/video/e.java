package androidx.camera.video;

import androidx.camera.core.impl.y0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final e c = new e(0, w.INACTIVE);
    public static final Set d = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));
    public static final y0 e = new y0(new e(0, w.ACTIVE));
    public final int a;
    public final w b;

    public e(int i, w wVar) {
        this.a = i;
        if (wVar != null) {
            this.b = wVar;
        } else {
            com.braze.models.r.c("Null streamState");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003)) * 1000003;
    }

    public final String toString() {
        return "StreamInfo{id=" + this.a + ", streamState=" + this.b + ", inProgressTransformationInfo=null}";
    }
}
