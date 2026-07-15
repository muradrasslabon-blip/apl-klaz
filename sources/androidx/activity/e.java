package androidx.activity;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.h1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComponentActivity b;

    public /* synthetic */ e(ComponentActivity componentActivity, int i) {
        this.a = i;
        this.b = componentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        ComponentActivity componentActivity = this.b;
        switch (i) {
            case 0:
                int i2 = ComponentActivity.a;
                componentActivity.reportFullyDrawn();
                return kotlin.c0.a;
            case 1:
                return ComponentActivity.d(componentActivity);
            case 2:
                int i3 = ComponentActivity.a;
                androidx.navigationevent.a aVar = new androidx.navigationevent.a();
                componentActivity.getNavigationEventDispatcher().b(aVar);
                return aVar;
            case 3:
                int i4 = ComponentActivity.a;
                return new h1(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
            default:
                int i5 = ComponentActivity.a;
                OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher(new c(componentActivity, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    int i6 = 0;
                    if (kotlin.jvm.internal.n.d(Looper.myLooper(), Looper.getMainLooper())) {
                        componentActivity.getLifecycle().a(new f(i6, onBackPressedDispatcher, componentActivity));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new d(i6, componentActivity, onBackPressedDispatcher));
                    }
                }
                return onBackPressedDispatcher;
        }
    }
}
