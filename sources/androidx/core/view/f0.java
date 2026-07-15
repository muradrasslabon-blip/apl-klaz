package androidx.core.view;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ f0(int i, View view) {
        this.a = i;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        View view = this.b;
        switch (i) {
            case 0:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 1:
                view.requestFocus();
                break;
            case 2:
                int i2 = BottomAppBar.B1;
                view.requestLayout();
                break;
            case 3:
                view.requestFocus();
                view.post(new f0(4, view));
                break;
            case 4:
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                break;
            case 5:
                BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(view);
                bottomSheetBehaviorC.M(view.getHeight());
                bottomSheetBehaviorC.N(3);
                break;
            default:
                BottomSheetBehavior bottomSheetBehaviorC2 = BottomSheetBehavior.C(view);
                bottomSheetBehaviorC2.M(view.getHeight());
                bottomSheetBehaviorC2.N(3);
                break;
        }
    }
}
