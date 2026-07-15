package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public int V;
    public int W;
    public int X;
    public int Y;
    public SeekBar Y0;
    public boolean Z;
    public TextView Z0;
    public final boolean a1;
    public final boolean b1;
    public final boolean c1;
    public final z d1;
    public final a0 e1;

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        this.d1 = new z(this);
        this.e1 = new a0(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y.k, i, 0);
        this.W = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i3 = this.W;
        i2 = i2 < i3 ? i3 : i2;
        if (i2 != this.X) {
            this.X = i2;
            h();
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i4 != this.Y) {
            this.Y = Math.min(this.X - this.W, Math.abs(i4));
            h();
        }
        this.a1 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.b1 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.c1 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void l(x xVar) {
        super.l(xVar);
        xVar.itemView.setOnKeyListener(this.e1);
        this.Y0 = (SeekBar) xVar.c(R.id.seekbar);
        TextView textView = (TextView) xVar.c(R.id.seekbar_value);
        this.Z0 = textView;
        if (this.b1) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.Z0 = null;
        }
        SeekBar seekBar = this.Y0;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.d1);
        this.Y0.setMax(this.X - this.W);
        int i = this.Y;
        SeekBar seekBar2 = this.Y0;
        if (i != 0) {
            seekBar2.setKeyProgressIncrement(i);
        } else {
            this.Y = seekBar2.getKeyProgressIncrement();
        }
        this.Y0.setProgress(this.V - this.W);
        int i2 = this.V;
        TextView textView2 = this.Z0;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i2));
        }
        this.Y0.setEnabled(g());
    }

    @Override // androidx.preference.Preference
    public final Object o(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public final void p(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.p(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.p(savedState.getSuperState());
        this.V = savedState.a;
        this.W = savedState.b;
        this.X = savedState.c;
        h();
    }

    @Override // androidx.preference.Preference
    public final Parcelable q() {
        super.q();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.r) {
            return absSavedState;
        }
        SavedState savedState = new SavedState();
        savedState.a = this.V;
        savedState.b = this.W;
        savedState.c = this.X;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void r(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (x()) {
            iIntValue = this.b.e().getInt(this.l, iIntValue);
        }
        y(iIntValue, true);
    }

    public final void y(int i, boolean z) {
        int i2 = this.W;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.X;
        if (i > i3) {
            i = i3;
        }
        if (i != this.V) {
            this.V = i;
            TextView textView = this.Z0;
            if (textView != null) {
                textView.setText(String.valueOf(i));
            }
            if (x()) {
                int i4 = ~i;
                boolean zX = x();
                String str = this.l;
                if (zX) {
                    i4 = this.b.e().getInt(str, i4);
                }
                if (i != i4) {
                    SharedPreferences.Editor editorD = this.b.d();
                    editorD.putInt(str, i);
                    if (!this.b.b) {
                        editorD.apply();
                    }
                }
            }
            if (z) {
                h();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b0();
        public int a;
        public int b;
        public int c;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
        }

        public SavedState() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarPreferenceStyle);
    }
}
