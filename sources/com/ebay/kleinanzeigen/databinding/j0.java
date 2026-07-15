package com.ebay.kleinanzeigen.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final TextView b;
    public final View c;
    public final TextView d;
    public final ViewGroup e;
    public final View f;
    public final View g;

    public j0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, View view, TextView textView2) {
        this.a = 1;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = imageView;
        this.b = textView;
        this.c = view;
        this.d = textView2;
    }

    public static j0 a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.icon;
        ImageView imageView = (ImageView) ebk.ui.base.compose.e.v(R.id.icon, view);
        if (imageView != null) {
            i = R.id.label;
            TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.label, view);
            if (textView != null) {
                i = R.id.separator;
                View viewV = ebk.ui.base.compose.e.v(R.id.separator, view);
                if (viewV != null) {
                    i = R.id.value;
                    TextView textView2 = (TextView) ebk.ui.base.compose.e.v(R.id.value, view);
                    if (textView2 != null) {
                        return new j0(constraintLayout, constraintLayout, imageView, textView, viewV, textView2);
                    }
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static j0 b(View view) {
        int i = R.id.barrier;
        if (((Barrier) ebk.ui.base.compose.e.v(R.id.barrier, view)) != null) {
            i = R.id.item_switch;
            SwitchCompat switchCompat = (SwitchCompat) ebk.ui.base.compose.e.v(R.id.item_switch, view);
            if (switchCompat != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.separator;
                View viewV = ebk.ui.base.compose.e.v(R.id.separator, view);
                if (viewV != null) {
                    i = R.id.spacing;
                    if (((Space) ebk.ui.base.compose.e.v(R.id.spacing, view)) != null) {
                        i = R.id.summary;
                        TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.summary, view);
                        if (textView != null) {
                            i = R.id.title;
                            TextView textView2 = (TextView) ebk.ui.base.compose.e.v(R.id.title, view);
                            if (textView2 != null) {
                                return new j0(constraintLayout, switchCompat, constraintLayout, viewV, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        ViewGroup viewGroup = this.e;
        switch (i) {
            case 0:
                return (ScrollView) viewGroup;
            case 1:
                return (ConstraintLayout) viewGroup;
            case 2:
                return (ConstraintLayout) viewGroup;
            case 3:
                return (LinearLayout) viewGroup;
            case 4:
                return (LinearLayout) viewGroup;
            default:
                return (ScrollView) viewGroup;
        }
    }

    public /* synthetic */ j0(LinearLayout linearLayout, MaterialButton materialButton, MaterialButton materialButton2, TextView textView, TextView textView2, MaterialButton materialButton3, int i) {
        this.a = i;
        this.e = linearLayout;
        this.f = materialButton;
        this.g = materialButton2;
        this.b = textView;
        this.d = textView2;
        this.c = materialButton3;
    }

    public j0(ConstraintLayout constraintLayout, SwitchCompat switchCompat, ConstraintLayout constraintLayout2, View view, TextView textView, TextView textView2) {
        this.a = 2;
        this.e = constraintLayout;
        this.f = switchCompat;
        this.g = constraintLayout2;
        this.c = view;
        this.b = textView;
        this.d = textView2;
    }

    public j0(ScrollView scrollView, MaterialButton materialButton, MaterialButton materialButton2, CheckBox checkBox, TextView textView, FrameLayout frameLayout) {
        this.a = 5;
        this.e = scrollView;
        this.f = materialButton;
        this.g = materialButton2;
        this.d = checkBox;
        this.b = textView;
        this.c = frameLayout;
    }

    public j0(ScrollView scrollView, TextView textView, MaterialButton materialButton, MaterialButton materialButton2, ProgressBar progressBar, TextView textView2, TextView textView3, ProgressBar progressBar2, TextView textView4, View view) {
        this.a = 0;
        this.e = scrollView;
        this.f = progressBar;
        this.b = textView2;
        this.g = progressBar2;
        this.d = textView4;
        this.c = view;
    }
}
