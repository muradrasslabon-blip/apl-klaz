package androidx.appcompat.widget;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w1 extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ListPopupWindow listPopupWindow = (ListPopupWindow) obj;
                if (listPopupWindow.z.isShowing()) {
                    listPopupWindow.show();
                }
                break;
            case 1:
                d3 d3Var = (d3) obj;
                d3Var.a = true;
                d3Var.notifyDataSetChanged();
                break;
            case 2:
                ((ViewPager) obj).f();
                break;
            default:
                ((TabLayout) obj).k();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ListPopupWindow) obj).dismiss();
                break;
            case 1:
                d3 d3Var = (d3) obj;
                d3Var.a = false;
                d3Var.notifyDataSetInvalidated();
                break;
            case 2:
                ((ViewPager) obj).f();
                break;
            default:
                ((TabLayout) obj).k();
                break;
        }
    }
}
