package ebk.ui.saved_searches.state;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final boolean a;

    public b(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a == ((b) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.ka_saved_searches_confirm_delete) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return i.g("SavedSearchesRemoveDialogViewState(isShowing=", ", title=2132021390)", this.a);
    }
}
