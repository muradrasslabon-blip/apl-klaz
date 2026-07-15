package kotlin.sequences;

import androidx.appcompat.app.s;
import java.util.Iterator;
import kotlin.collections.k0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements h, c {
    public final /* synthetic */ int a;
    public final h b;
    public final int c;

    public b(h hVar, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = hVar;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                okhttp3.internal.f.o(s.q("count must be non-negative, but was ", i, '.'));
                throw null;
            default:
                hVar.getClass();
                this.b = hVar;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                okhttp3.internal.f.o(s.q("count must be non-negative, but was ", i, '.'));
                throw null;
        }
    }

    @Override // kotlin.sequences.c
    public final h a(int i) {
        int i2 = this.a;
        h hVar = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new b(this, i, 0) : new b(hVar, i4, 0);
            default:
                return i >= i3 ? d.a : new n(hVar, i, i3);
        }
    }

    @Override // kotlin.sequences.c
    public final h b(int i) {
        int i2 = this.a;
        h hVar = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new b(this, i, 1) : new n(hVar, i3, i4);
            default:
                return i >= i3 ? this : new b(hVar, i, 1);
        }
    }

    @Override // kotlin.sequences.h
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new k0(this);
            default:
                return new k0(this, (byte) 0);
        }
    }
}
