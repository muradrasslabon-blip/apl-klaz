package androidx.datastore.core.handlers;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.b;
import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b, OnSuccessListener {
    public final Function1 a;

    public /* synthetic */ a(Function1 function1) {
        this.a = function1;
    }

    @Override // androidx.datastore.core.b
    public Object k(CorruptionException corruptionException) {
        return this.a.invoke(corruptionException);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public /* synthetic */ void onSuccess(Object obj) {
        this.a.invoke(obj);
    }
}
