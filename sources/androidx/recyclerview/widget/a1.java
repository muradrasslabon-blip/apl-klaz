package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {
    private final b1 mObservable = new b1();
    private boolean mHasStableIds = false;
    private z0 mStateRestorationPolicy = z0.ALLOW;

    public final void bindViewHolder(d2 d2Var, int i) {
        boolean z = d2Var.mBindingAdapter == null;
        if (z) {
            d2Var.mPosition = i;
            if (hasStableIds()) {
                d2Var.mItemId = getItemId(i);
            }
            d2Var.setFlags(1, 519);
            if (androidx.core.os.e.a()) {
                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(d2Var.mItemViewType)));
            }
        }
        d2Var.mBindingAdapter = this;
        if (RecyclerView.I1) {
            if (d2Var.itemView.getParent() == null && d2Var.itemView.isAttachedToWindow() != d2Var.isTmpDetached()) {
                throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + d2Var.isTmpDetached() + ", attached to window: " + d2Var.itemView.isAttachedToWindow() + ", holder: " + d2Var);
            }
            if (d2Var.itemView.getParent() == null && d2Var.itemView.isAttachedToWindow()) {
                com.google.firebase.datatransport.c.b(d2Var, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                return;
            }
        }
        onBindViewHolder(d2Var, i, d2Var.getUnmodifiedPayloads());
        if (z) {
            d2Var.clearPayload();
            ViewGroup.LayoutParams layoutParams = d2Var.itemView.getLayoutParams();
            if (layoutParams instanceof RecyclerView.LayoutParams) {
                ((RecyclerView.LayoutParams) layoutParams).c = true;
            }
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int iOrdinal = this.mStateRestorationPolicy.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
        } else if (getItemCount() <= 0) {
            return false;
        }
        return true;
    }

    public final d2 createViewHolder(ViewGroup viewGroup, int i) {
        try {
            if (androidx.core.os.e.a()) {
                Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i)));
            }
            d2 d2VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (d2VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            d2VarOnCreateViewHolder.mItemViewType = i;
            return d2VarOnCreateViewHolder;
        } finally {
            Trace.endSection();
        }
    }

    public int findRelativeAdapterPositionIn(a1 a1Var, d2 d2Var, int i) {
        if (a1Var == this) {
            return i;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i) {
        return -1L;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i) {
        this.mObservable.d(i, 1, null);
    }

    public final void notifyItemMoved(int i, int i2) {
        this.mObservable.c(i, i2);
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        this.mObservable.d(i, i2, null);
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        this.mObservable.e(i, i2);
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        this.mObservable.f(i, i2);
    }

    public final void notifyItemRemoved(int i) {
        this.mObservable.f(i, 1);
    }

    public abstract void onBindViewHolder(d2 d2Var, int i);

    public void onBindViewHolder(d2 d2Var, int i, List<Object> list) {
        onBindViewHolder(d2Var, i);
    }

    public abstract d2 onCreateViewHolder(ViewGroup viewGroup, int i);

    public boolean onFailedToRecycleView(d2 d2Var) {
        return false;
    }

    public void registerAdapterDataObserver(c1 c1Var) {
        this.mObservable.registerObserver(c1Var);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            com.braze.l1.a("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.mHasStableIds = z;
        }
    }

    public void unregisterAdapterDataObserver(c1 c1Var) {
        this.mObservable.unregisterObserver(c1Var);
    }

    public final void notifyItemRangeChanged(int i, int i2, Object obj) {
        this.mObservable.d(i, i2, obj);
    }

    public final void notifyItemChanged(int i, Object obj) {
        this.mObservable.d(i, 1, obj);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public void onViewAttachedToWindow(d2 d2Var) {
    }

    public void onViewDetachedFromWindow(d2 d2Var) {
    }

    public void onViewRecycled(d2 d2Var) {
    }
}
