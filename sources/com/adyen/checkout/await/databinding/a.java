package com.adyen.checkout.await.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.await.internal.ui.view.AwaitView;
import com.adyen.checkout.ui.core.internal.ui.view.PaymentInProgressView;
import com.braze.models.r;
import com.ebay.kleinanzeigen.R;
import ebk.design.android.bottom_sheet.ActionSheetContentLayout;
import ebk.design.android.custom_views.form_controls.selection_box.SelectionBox;
import ebk.ui.base.compose.e;
import ebk.ui.category.category_picker.CategoryPickerCustomView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final Object e;

    public a(ActionSheetContentLayout actionSheetContentLayout, ImageView imageView, ProgressBar progressBar, TextView textView) {
        this.a = 11;
        this.b = actionSheetContentLayout;
        this.c = imageView;
        this.e = progressBar;
        this.d = textView;
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_list_item_location_picker_suggestion, viewGroup, false);
        int i = R.id.location_picker_item_location_divider;
        View viewV = e.v(R.id.location_picker_item_location_divider, viewInflate);
        if (viewV != null) {
            i = R.id.location_picker_suggestion_item_icon;
            ImageView imageView = (ImageView) e.v(R.id.location_picker_suggestion_item_icon, viewInflate);
            if (imageView != null) {
                i = R.id.location_picker_suggestion_name;
                TextView textView = (TextView) e.v(R.id.location_picker_suggestion_name, viewInflate);
                if (textView != null) {
                    return new a((ConstraintLayout) viewInflate, viewV, imageView, textView);
                }
            }
        }
        r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static a b(LayoutInflater layoutInflater, LinearLayout linearLayout) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_follow_user_button, (ViewGroup) linearLayout, false);
        linearLayout.addView(viewInflate);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        int i = R.id.follow_user_button;
        Button button = (Button) e.v(R.id.follow_user_button, viewInflate);
        if (button != null) {
            i = R.id.followed_user_button;
            Button button2 = (Button) e.v(R.id.followed_user_button, viewInflate);
            if (button2 != null) {
                return new a(frameLayout, frameLayout, button, button2, 6);
            }
        }
        r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static a c(LayoutInflater layoutInflater, ActionSheetContentLayout actionSheetContentLayout) {
        layoutInflater.inflate(R.layout.item_action_sheet, actionSheetContentLayout);
        int i = R.id.item_action_sheet_icon;
        ImageView imageView = (ImageView) e.v(R.id.item_action_sheet_icon, actionSheetContentLayout);
        if (imageView != null) {
            i = R.id.item_action_sheet_progress;
            ProgressBar progressBar = (ProgressBar) e.v(R.id.item_action_sheet_progress, actionSheetContentLayout);
            if (progressBar != null) {
                i = R.id.item_action_sheet_text;
                TextView textView = (TextView) e.v(R.id.item_action_sheet_text, actionSheetContentLayout);
                if (textView != null) {
                    return new a(actionSheetContentLayout, imageView, progressBar, textView);
                }
            }
        }
        r.c("Missing required view with ID: ".concat(actionSheetContentLayout.getResources().getResourceName(i)));
        return null;
    }

    public static a d(LayoutInflater layoutInflater, SelectionBox selectionBox) {
        layoutInflater.inflate(R.layout.selection_box, selectionBox);
        int i = R.id.selection_box_clickable;
        ConstraintLayout constraintLayout = (ConstraintLayout) e.v(R.id.selection_box_clickable, selectionBox);
        if (constraintLayout != null) {
            i = R.id.selection_box_image;
            AppCompatImageView appCompatImageView = (AppCompatImageView) e.v(R.id.selection_box_image, selectionBox);
            if (appCompatImageView != null) {
                i = R.id.selection_box_radio_button;
                RadioButton radioButton = (RadioButton) e.v(R.id.selection_box_radio_button, selectionBox);
                if (radioButton != null) {
                    return new a(selectionBox, constraintLayout, appCompatImageView, radioButton, 12);
                }
            }
        }
        r.c("Missing required view with ID: ".concat(selectionBox.getResources().getResourceName(i)));
        return null;
    }

    public static a e(LayoutInflater layoutInflater, CategoryPickerCustomView categoryPickerCustomView) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_custom_view_select_category, (ViewGroup) categoryPickerCustomView, false);
        categoryPickerCustomView.addView(viewInflate);
        int i = R.id.categories_recycler_view;
        RecyclerView recyclerView = (RecyclerView) e.v(R.id.categories_recycler_view, viewInflate);
        if (recyclerView != null) {
            FrameLayout frameLayout = (FrameLayout) viewInflate;
            i = R.id.compose_view_loader;
            ComposeView composeView = (ComposeView) e.v(R.id.compose_view_loader, viewInflate);
            if (composeView != null) {
                i = R.id.empty_view_text;
                if (((TextView) e.v(R.id.empty_view_text, viewInflate)) != null) {
                    return new a(frameLayout, recyclerView, frameLayout, composeView, 5);
                }
            }
        }
        r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        ViewGroup viewGroup = this.b;
        switch (i) {
            case 0:
                return (AwaitView) viewGroup;
            case 1:
                return (ConstraintLayout) viewGroup;
            case 2:
                return (PaymentInProgressView) viewGroup;
            case 3:
                return (LinearLayout) viewGroup;
            case 4:
                return (CoordinatorLayout) viewGroup;
            case 5:
                return (FrameLayout) viewGroup;
            case 6:
                return (FrameLayout) viewGroup;
            case 7:
                return (LinearLayout) viewGroup;
            case 8:
                return (LinearLayout) viewGroup;
            case 9:
                return (ConstraintLayout) viewGroup;
            case 10:
                return (LinearLayout) viewGroup;
            case 11:
                return (ActionSheetContentLayout) viewGroup;
            default:
                return (SelectionBox) viewGroup;
        }
    }

    public /* synthetic */ a(ViewGroup viewGroup, View view, View view2, Object obj, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
        this.e = obj;
    }

    public a(ConstraintLayout constraintLayout, View view, ImageView imageView, TextView textView) {
        this.a = 9;
        this.b = constraintLayout;
        this.e = view;
        this.c = imageView;
        this.d = textView;
    }

    public a(LinearLayout linearLayout, NumberPicker numberPicker, NumberPicker numberPicker2, TextView textView, NumberPicker numberPicker3) {
        this.a = 7;
        this.b = linearLayout;
        this.c = numberPicker;
        this.d = numberPicker2;
        this.e = numberPicker3;
    }
}
