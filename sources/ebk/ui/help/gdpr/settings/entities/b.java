package ebk.ui.help.gdpr.settings.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends i {
    public boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.b == ((b) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return com.adyen.checkout.components.core.internal.data.model.i.g("Gdpr2AdapterHeaderItem(isAllLegitimateInterestEnabled=", ")", this.b);
    }
}
