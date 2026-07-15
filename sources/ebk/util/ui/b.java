package ebk.util.ui;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.v;
import com.google.android.material.snackbar.f;
import com.google.android.material.snackbar.h;
import ebk.core.navigator.g;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {
    public final ebk.core.navigator.utils.d a;
    public final ebk.data.services.user_account.c b;
    public final g c;

    public b(ebk.core.navigator.utils.d dVar, ebk.data.services.user_account.c cVar, g gVar) {
        this.a = dVar;
        this.b = cVar;
        this.c = gVar;
    }

    public final View e() {
        Object objPrevious;
        View viewFindViewById;
        Window window;
        AppCompatActivity appCompatActivityA = this.a.a();
        if (appCompatActivityA != null) {
            FragmentManager supportFragmentManager = appCompatActivityA.getSupportFragmentManager();
            supportFragmentManager.getClass();
            List listF = supportFragmentManager.c.f();
            listF.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof v) {
                    arrayList.add(obj);
                }
            }
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                v vVar = (v) objPrevious;
                Dialog dialog = vVar.getDialog();
                if (dialog != null && dialog.isShowing() && vVar.isVisible()) {
                    break;
                }
            }
            v vVar2 = (v) objPrevious;
            if (vVar2 != null) {
                Dialog dialog2 = vVar2.getDialog();
                View decorView = (dialog2 == null || (window = dialog2.getWindow()) == null) ? null : window.getDecorView();
                if (decorView != null) {
                    View viewFindViewById2 = decorView.findViewById(R.id.content);
                    return viewFindViewById2 == null ? decorView : viewFindViewById2;
                }
            }
            Window window2 = appCompatActivityA.getWindow();
            decorView = window2 != null ? window2.getDecorView() : null;
            if (decorView != null && (viewFindViewById = decorView.findViewById(R.id.content)) != null) {
                return viewFindViewById;
            }
        }
        return decorView;
    }

    public final void f(Context context, String str) {
        if (context == null) {
            context = this.a.a();
        }
        if (context == null || str == null) {
            return;
        }
        View viewE = e();
        if (viewE != null) {
            h.g(viewE, str, -1).h();
        } else {
            Toast.makeText(context, str, 0).show();
        }
    }

    public final void g(Context context, int i) {
        if (context == null) {
            context = this.a.a();
        }
        if (context != null) {
            View viewE = e();
            if (viewE != null) {
                i(viewE, i, null);
            } else {
                Toast.makeText(context, i, 1).show();
            }
        }
    }

    public final void h(Context context, String str) {
        if (context == null) {
            context = this.a.a();
        }
        if (context != null) {
            View viewE = e();
            if (viewE != null) {
                j(viewE, str);
            } else {
                Toast.makeText(context, str, 1).show();
            }
        }
    }

    public final void i(View view, int i, Integer num) {
        if (view != null) {
            int[] iArr = h.C;
            h hVarG = h.g(view, view.getResources().getText(i), 0);
            f fVar = hVarG.i;
            if (num != null) {
                int iIntValue = num.intValue();
                fVar.getClass();
                View viewFindViewById = fVar.findViewById(com.ebay.kleinanzeigen.R.id.snackbar_text);
                viewFindViewById.getClass();
                TextView textView = (TextView) viewFindViewById;
                textView.setCompoundDrawablesWithIntrinsicBounds(iIntValue, 0, 0, 0);
                textView.setCompoundDrawablePadding(textView.getResources().getDimensionPixelOffset(com.ebay.kleinanzeigen.R.dimen.spacing_x_small));
                textView.setGravity(16);
            }
            hVarG.h();
        }
    }

    public final void j(View view, String str) {
        androidx.versionedparcelable.a.k0(view, str, new ebk.ui.vip.compose.b(19));
    }
}
