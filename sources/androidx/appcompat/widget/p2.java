package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewGroup;
import ebk.ui.custom_views.fields.StringField;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p2 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ p2(ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = viewGroup;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                SearchView searchView = (SearchView) viewGroup;
                View.OnFocusChangeListener onFocusChangeListener = searchView.L;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                }
                break;
            default:
                StringField stringField = (StringField) viewGroup;
                if (z) {
                    View.OnClickListener onClickListener = stringField.p;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View contentView = stringField.getContentView();
                    if (contentView != null) {
                        contentView.setOnFocusChangeListener(null);
                        contentView.clearFocus();
                        contentView.setOnFocusChangeListener(this);
                    }
                }
                break;
        }
    }
}
