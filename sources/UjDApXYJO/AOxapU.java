package UjDApXYJO;

import UjDApXYJO.BfzgOr;
import UjDApXYJO.UvnNqk;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public interface AOxapU extends ViewGroup.OnHierarchyChangeListener, View.OnFocusChangeListener {
    void addTargetEvent(long j, BfzgOr.WHCdUr wHCdUr, int i, double d);

    void addTargetEvent(UvnNqk.KAvOsh kAvOsh, BfzgOr.WHCdUr wHCdUr, int i);

    UvnNqk.KAvOsh getDownEvent();

    int getDownEventCount();

    UvnNqk.KAvOsh peekDownEvent();
}
