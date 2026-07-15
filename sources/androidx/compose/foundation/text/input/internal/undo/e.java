package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final int a;
    public final SnapshotStateList b;
    public final SnapshotStateList c;

    public e(List list, List list2, int i) {
        this.a = i;
        if (!(i >= 0)) {
            androidx.compose.foundation.internal.a.a("Capacity must be a positive integer");
        }
        if (!(list.size() + list2.size() <= i)) {
            androidx.compose.foundation.internal.a.a("Initial list of undo and redo operations have a size greater than the given capacity.");
        }
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(list);
        this.b = snapshotStateList;
        SnapshotStateList snapshotStateList2 = new SnapshotStateList();
        snapshotStateList2.addAll(list2);
        this.c = snapshotStateList2;
    }
}
