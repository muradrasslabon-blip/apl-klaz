package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController$RecycleListView a;
    public final /* synthetic */ i b;
    public final /* synthetic */ f c;

    public e(f fVar, AlertController$RecycleListView alertController$RecycleListView, i iVar) {
        this.c = fVar;
        this.a = alertController$RecycleListView;
        this.b = iVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        f fVar = this.c;
        boolean[] zArr = fVar.s;
        AlertController$RecycleListView alertController$RecycleListView = this.a;
        if (zArr != null) {
            zArr[i] = alertController$RecycleListView.isItemChecked(i);
        }
        fVar.w.onClick(this.b.b, i, alertController$RecycleListView.isItemChecked(i));
    }
}
