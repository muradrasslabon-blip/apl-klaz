package androidx.camera.core.processing;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import org.prebid.mobile.rendering.mraid.methods.MraidResize;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m(int i, int i2, ContentCardAdapter contentCardAdapter) {
        this.a = 1;
        this.b = i;
        this.c = i2;
        this.d = contentCardAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        boolean z = false;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (i) {
            case 0:
                o oVar = (o) obj;
                boolean z2 = true;
                if (oVar.i != i3) {
                    oVar.i = i3;
                    z = true;
                }
                if (oVar.h != i2) {
                    oVar.h = i2;
                } else {
                    z2 = z;
                }
                if (z2) {
                    oVar.f();
                }
                break;
            case 1:
                ContentCardAdapter.markOnScreenCardsAsRead$lambda$6(i3, i2, (ContentCardAdapter) obj);
                break;
            default:
                MraidResize mraidResize = (MraidResize) obj;
                ViewGroup.LayoutParams layoutParams = mraidResize.f.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).setMargins(0, i3, i2, 0);
                    mraidResize.f.setLayoutParams(layoutParams);
                }
                break;
        }
    }

    public /* synthetic */ m(int i, int i2, int i3, Object obj) {
        this.a = i3;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
