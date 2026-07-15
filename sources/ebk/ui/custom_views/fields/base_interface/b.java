package ebk.ui.custom_views.fields.base_interface;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseStringField b;

    public /* synthetic */ b(BaseStringField baseStringField, int i) {
        this.a = i;
        this.b = baseStringField;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        BaseStringField baseStringField = this.b;
        switch (i) {
            case 0:
                Handler handler = BaseStringField.n;
                baseStringField.a.getClass();
                break;
            default:
                super/*ebk.ui.custom_views.fields.base_interface.BaseField*/.b();
                break;
        }
    }
}
