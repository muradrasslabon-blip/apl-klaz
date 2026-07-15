package ebk.util.platform;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface g {
    static void a(g gVar) {
        View currentFocus;
        AppCompatActivity appCompatActivityA = ((b) gVar).b.a();
        if (appCompatActivityA == null || (currentFocus = appCompatActivityA.getCurrentFocus()) == null) {
            return;
        }
        Object systemService = appCompatActivityA.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }
}
