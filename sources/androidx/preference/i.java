package androidx.preference;

import android.content.DialogInterface;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements DialogInterface.OnMultiChoiceClickListener {
    public final /* synthetic */ j a;

    public i(j jVar) {
        this.a = jVar;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        j jVar = this.a;
        HashSet hashSet = jVar.i;
        boolean z2 = jVar.j;
        if (z) {
            jVar.j = hashSet.add(jVar.l[i].toString()) | z2;
        } else {
            jVar.j = hashSet.remove(jVar.l[i].toString()) | z2;
        }
    }
}
