package ebk.design.android.custom_views.rich_editor.utils;

import ebk.design.android.custom_views.rich_editor.utils.RichEditTextSpanChangeDetector;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zOnSpanAdded$lambda$0;
        int i = this.a;
        int i2 = this.b;
        RichEditTextSpanChangeDetector.SpanChange spanChange = (RichEditTextSpanChangeDetector.SpanChange) obj;
        switch (i) {
            case 0:
                zOnSpanAdded$lambda$0 = RichEditTextSpanChangeDetector.onSpanAdded$lambda$0(i2, spanChange);
                break;
            default:
                zOnSpanAdded$lambda$0 = RichEditTextSpanChangeDetector.onSpanRemoved$lambda$0(i2, spanChange);
                break;
        }
        return Boolean.valueOf(zOnSpanAdded$lambda$0);
    }
}
