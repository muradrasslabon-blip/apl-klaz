package androidx.appcompat.widget;

import android.os.Handler;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import ebk.ui.custom_views.fields.base_interface.BaseStringField;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t2 implements TextView.OnEditorActionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ t2(ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = viewGroup;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2 = this.a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                ((SearchView) viewGroup).q();
                return true;
            default:
                BaseStringField baseStringField = (BaseStringField) viewGroup;
                textView.getClass();
                if (i == 2 || i == 5 || i == 6) {
                    ebk.ui.custom_views.fields.base_interface.b bVar = baseStringField.l;
                    bVar.getClass();
                    Handler handler = BaseStringField.n;
                    handler.removeCallbacks(bVar);
                    handler.post(bVar);
                    ebk.ui.custom_views.fields.base_interface.b bVar2 = baseStringField.m;
                    bVar2.getClass();
                    Handler handler2 = BaseStringField.o;
                    handler2.removeCallbacks(bVar2);
                    handler2.post(bVar2);
                    ebk.util.platform.g gVar = baseStringField.k;
                    if (gVar != null) {
                        ((ebk.util.platform.b) gVar).b(textView, false);
                    }
                }
                return false;
        }
    }
}
