package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface MenuProvider {
    boolean c(MenuItem menuItem);

    void d(Menu menu, MenuInflater menuInflater);

    default void a(Menu menu) {
    }

    default void b(Menu menu) {
    }
}
