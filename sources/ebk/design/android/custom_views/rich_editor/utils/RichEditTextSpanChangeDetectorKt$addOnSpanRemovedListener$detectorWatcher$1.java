package ebk.design.android.custom_views.rich_editor.utils;

import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class RichEditTextSpanChangeDetectorKt$addOnSpanRemovedListener$detectorWatcher$1 implements Function1 {
    final /* synthetic */ Function1 $onSpanRemoved;

    public RichEditTextSpanChangeDetectorKt$addOnSpanRemovedListener$detectorWatcher$1(Function1 function1) {
        this.$onSpanRemoved = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return c0.a;
    }

    public final void invoke(int i) {
        this.$onSpanRemoved.invoke(Integer.valueOf(i));
    }
}
