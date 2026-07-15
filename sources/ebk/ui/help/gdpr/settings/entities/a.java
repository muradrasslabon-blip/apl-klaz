package ebk.ui.help.gdpr.settings.entities;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends i {
    public final List b;

    public a(List list) {
        super(5);
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.b.equals(((a) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("Gdpr2AdapterFeaturesItem(features=", ")", this.b);
    }
}
