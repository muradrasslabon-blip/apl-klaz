package androidx.compose.foundation.text.contextmenu.internal;

import android.app.RemoteAction;
import android.view.MenuItem;
import ebk.ui.bottom_nav.BottomNavigationActivity;
import ebk.ui.post_ad.PostAdActivity;
import ebk.ui.post_ad.PostAdInitData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                v.a((RemoteAction) obj);
                break;
            default:
                int i2 = BottomNavigationActivity.v;
                menuItem.getClass();
                ebk.core.navigator.g gVar = ((BottomNavigationActivity) obj).D().i.f;
                ebk.core.tracking.meridian.constants.f fVar = ebk.core.tracking.meridian.constants.f.Homepage;
                fVar.getClass();
                gVar.j(PostAdActivity.class, new PostAdInitData((String) null, (String) null, (String) null, fVar, 23), false);
                break;
        }
        return true;
    }
}
