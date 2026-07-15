package ebk.util.platform;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatDelegate;
import com.ebay.kleinanzeigen.R;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {
    public final Context a;
    public final ebk.core.navigator.utils.d b;
    public final r c = new r(new ebk.ui.user_targeting.ui.screens.d(this, 11));

    public b(Context context, ebk.core.navigator.utils.d dVar) {
        this.a = context;
        this.b = dVar;
    }

    public final void b(View view, boolean z) {
        InputMethodManager inputMethodManager;
        if (view == null || (inputMethodManager = (InputMethodManager) this.c.getValue()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), (z ? 0 : 1).intValue());
    }

    public final boolean c() {
        int iJ = AppCompatDelegate.j();
        return iJ != -100 ? iJ != -1 ? iJ != 1 && iJ == 2 : d() : d();
    }

    public final boolean d() {
        return (this.a.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final boolean e() {
        return !f();
    }

    public final boolean f() {
        return this.a.getResources().getConfiguration().orientation == 1;
    }

    public final boolean g() {
        return this.a.getResources().getBoolean(R.bool.ka_is_tablet);
    }
}
