package ebk.ui.bottom_nav.favorites;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements androidx.navigation.g {
    public final FavoritesTab a;

    public d(FavoritesTab favoritesTab) {
        favoritesTab.getClass();
        this.a = favoritesTab;
    }

    public static final d fromBundle(Bundle bundle) {
        FavoritesTab favoritesTab;
        bundle.getClass();
        bundle.setClassLoader(d.class.getClassLoader());
        if (!bundle.containsKey("tab")) {
            favoritesTab = FavoritesTab.WATCHLIST;
        } else {
            if (!Parcelable.class.isAssignableFrom(FavoritesTab.class) && !Serializable.class.isAssignableFrom(FavoritesTab.class)) {
                UjDApXYJO.a.i(FavoritesTab.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            favoritesTab = (FavoritesTab) bundle.get("tab");
            if (favoritesTab == null) {
                com.google.gson.internal.b.n("Argument \"tab\" is marked as non-null but was passed a null value.");
                return null;
            }
        }
        return new d(favoritesTab);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.a == ((d) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BottomNavFavoritesFragmentArgs(tab=" + this.a + ")";
    }
}
