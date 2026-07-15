package androidx.activity;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ OnBackPressedDispatcher b;

    public /* synthetic */ e0(OnBackPressedDispatcher onBackPressedDispatcher, int i) {
        this.a = i;
        this.b = onBackPressedDispatcher;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        OnBackPressedDispatcher onBackPressedDispatcher = this.b;
        switch (i) {
            case 0:
                return new g0(onBackPressedDispatcher);
            default:
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                }
                return kotlin.c0.a;
        }
    }
}
