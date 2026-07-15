package ebk.design.android.bottom_sheet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ebk.design.examples.xml.i;
import java.util.ArrayList;
import kotlin.jvm.internal.n;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<T extends i> extends c {
    public final r a = new r(new de.kleinanzeigen.liberty.compose.i(this, 27));
    public e b;

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return t().a;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        ViewPager2 viewPager2 = t().b;
        e eVar = this.b;
        if (eVar == null) {
            n.i("onPageChangeCallback");
            throw null;
        }
        ((ArrayList) viewPager2.c.b).remove(eVar);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ViewPager2 viewPager2 = t().b;
        e eVar = this.b;
        if (eVar != null) {
            ((ArrayList) viewPager2.c.b).add(eVar);
        } else {
            n.i("onPageChangeCallback");
            throw null;
        }
    }

    @Override // ebk.design.android.bottom_sheet.c, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View childAt;
        view.getClass();
        ViewPager2 viewPager2 = t().b;
        int i = 0;
        while (true) {
            if (i >= viewPager2.getChildCount()) {
                childAt = null;
                break;
            }
            int i2 = i + 1;
            childAt = viewPager2.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt instanceof RecyclerView) {
                break;
            } else {
                i = i2;
            }
        }
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        i iVarS = s();
        t().b.setAdapter(iVarS);
        this.b = new e(t().b, iVarS);
    }

    public abstract i s();

    public final ebk.design.android.databinding.c t() {
        return (ebk.design.android.databinding.c) this.a.getValue();
    }
}
