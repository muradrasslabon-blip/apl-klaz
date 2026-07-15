package com.ebay.kleinanzeigen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.MapView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import ebk.design.android.custom_views.form_controls.FormInputSingleLine;
import ebk.ui.custom_views.EbkSeekBar;
import ebk.ui.location2.picker.LocationPickerCustomView;
import ebk.ui.location2.picker.custom_views.search_location.LocationPickerSearchbar;
import ebk.ui.search2.srp.custom_views.range_editor.SRPSelectRangeCustomView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements androidx.viewbinding.a {
    public final /* synthetic */ int a;
    public final View b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;
    public final View g;
    public final Object h;

    public /* synthetic */ e0(ViewGroup viewGroup, View view, View view2, View view3, View view4, View view5, Object obj, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = view;
        this.d = view2;
        this.e = view3;
        this.f = view4;
        this.g = view5;
        this.h = obj;
    }

    public static e0 a(View view) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) ebk.ui.base.compose.e.v(R.id.icon, view);
        if (imageView != null) {
            i = R.id.separator;
            View viewV = ebk.ui.base.compose.e.v(R.id.separator, view);
            if (viewV != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.text_subtitle;
                TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.text_subtitle, view);
                if (textView != null) {
                    i = R.id.text_title;
                    TextView textView2 = (TextView) ebk.ui.base.compose.e.v(R.id.text_title, view);
                    if (textView2 != null) {
                        i = R.id.title_badge;
                        ComposeView composeView = (ComposeView) ebk.ui.base.compose.e.v(R.id.title_badge, view);
                        if (composeView != null) {
                            return new e0(constraintLayout, imageView, viewV, constraintLayout, textView, textView2, composeView, 3);
                        }
                    }
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static e0 b(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        layoutInflater.inflate(R.layout.ka_password_security_widget, frameLayout);
        int i = R.id.password_require_length;
        TextView textView = (TextView) ebk.ui.base.compose.e.v(R.id.password_require_length, frameLayout);
        if (textView != null) {
            i = R.id.password_require_lower_case_letter;
            TextView textView2 = (TextView) ebk.ui.base.compose.e.v(R.id.password_require_lower_case_letter, frameLayout);
            if (textView2 != null) {
                i = R.id.password_require_number;
                TextView textView3 = (TextView) ebk.ui.base.compose.e.v(R.id.password_require_number, frameLayout);
                if (textView3 != null) {
                    i = R.id.password_require_special_character;
                    TextView textView4 = (TextView) ebk.ui.base.compose.e.v(R.id.password_require_special_character, frameLayout);
                    if (textView4 != null) {
                        i = R.id.password_require_upper_case_letter;
                        TextView textView5 = (TextView) ebk.ui.base.compose.e.v(R.id.password_require_upper_case_letter, frameLayout);
                        if (textView5 != null) {
                            i = R.id.text_view_password_compromised;
                            TextView textView6 = (TextView) ebk.ui.base.compose.e.v(R.id.text_view_password_compromised, frameLayout);
                            if (textView6 != null) {
                                return new e0(frameLayout, (View) textView, (View) textView2, (View) textView3, (View) textView4, (View) textView5, textView6, 6);
                            }
                        }
                    }
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(frameLayout.getResources().getResourceName(i)));
        return null;
    }

    public static e0 c(LayoutInflater layoutInflater, LocationPickerCustomView locationPickerCustomView) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_custom_view_select_location, (ViewGroup) locationPickerCustomView, false);
        locationPickerCustomView.addView(viewInflate);
        int i = R.id.locate_me_button;
        FloatingActionButton floatingActionButton = (FloatingActionButton) ebk.ui.base.compose.e.v(R.id.locate_me_button, viewInflate);
        if (floatingActionButton != null) {
            i = R.id.location_searchbar;
            LocationPickerSearchbar locationPickerSearchbar = (LocationPickerSearchbar) ebk.ui.base.compose.e.v(R.id.location_searchbar, viewInflate);
            if (locationPickerSearchbar != null) {
                i = R.id.location_searchbar_container;
                FrameLayout frameLayout = (FrameLayout) ebk.ui.base.compose.e.v(R.id.location_searchbar_container, viewInflate);
                if (frameLayout != null) {
                    i = R.id.locations_suggestions_recycler_view;
                    RecyclerView recyclerView = (RecyclerView) ebk.ui.base.compose.e.v(R.id.locations_suggestions_recycler_view, viewInflate);
                    if (recyclerView != null) {
                        i = R.id.map_view;
                        MapView mapView = (MapView) ebk.ui.base.compose.e.v(R.id.map_view, viewInflate);
                        if (mapView != null) {
                            i = R.id.radius_seek_bar;
                            EbkSeekBar ebkSeekBar = (EbkSeekBar) ebk.ui.base.compose.e.v(R.id.radius_seek_bar, viewInflate);
                            if (ebkSeekBar != null) {
                                return new e0((ConstraintLayout) viewInflate, floatingActionButton, locationPickerSearchbar, frameLayout, recyclerView, mapView, ebkSeekBar, 0);
                            }
                        }
                    }
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    public static e0 d(LayoutInflater layoutInflater, SRPSelectRangeCustomView sRPSelectRangeCustomView) {
        View viewInflate = layoutInflater.inflate(R.layout.ka_custom_view_srp_select_range, (ViewGroup) sRPSelectRangeCustomView, false);
        sRPSelectRangeCustomView.addView(viewInflate);
        int i = R.id.from_container;
        if (((LinearLayout) ebk.ui.base.compose.e.v(R.id.from_container, viewInflate)) != null) {
            i = R.id.from_edit_text;
            FormInputSingleLine formInputSingleLine = (FormInputSingleLine) ebk.ui.base.compose.e.v(R.id.from_edit_text, viewInflate);
            if (formInputSingleLine != null) {
                i = R.id.from_number_picker;
                NumberPicker numberPicker = (NumberPicker) ebk.ui.base.compose.e.v(R.id.from_number_picker, viewInflate);
                if (numberPicker != null) {
                    i = R.id.from_number_picker_card;
                    CardView cardView = (CardView) ebk.ui.base.compose.e.v(R.id.from_number_picker_card, viewInflate);
                    if (cardView != null) {
                        i = R.id.to_container;
                        if (((LinearLayout) ebk.ui.base.compose.e.v(R.id.to_container, viewInflate)) != null) {
                            i = R.id.to_edit_text;
                            FormInputSingleLine formInputSingleLine2 = (FormInputSingleLine) ebk.ui.base.compose.e.v(R.id.to_edit_text, viewInflate);
                            if (formInputSingleLine2 != null) {
                                i = R.id.to_number_picker;
                                NumberPicker numberPicker2 = (NumberPicker) ebk.ui.base.compose.e.v(R.id.to_number_picker, viewInflate);
                                if (numberPicker2 != null) {
                                    i = R.id.to_number_picker_card;
                                    CardView cardView2 = (CardView) ebk.ui.base.compose.e.v(R.id.to_number_picker_card, viewInflate);
                                    if (cardView2 != null) {
                                        return new e0((LinearLayout) viewInflate, formInputSingleLine, numberPicker, cardView, formInputSingleLine2, numberPicker2, cardView2, 1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.braze.models.r.c("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i = this.a;
        View view = this.e;
        View view2 = this.b;
        switch (i) {
            case 0:
                return (ConstraintLayout) view2;
            case 1:
                return (LinearLayout) view2;
            case 2:
                return (ConstraintLayout) view2;
            case 3:
                return (ConstraintLayout) view2;
            case 4:
                return (FrameLayout) view;
            case 5:
                return (ConstraintLayout) view2;
            case 6:
                return (FrameLayout) view;
            default:
                return (ConstraintLayout) view2;
        }
    }

    public /* synthetic */ e0(FrameLayout frameLayout, View view, View view2, View view3, View view4, View view5, TextView textView, int i) {
        this.a = i;
        this.e = frameLayout;
        this.b = view;
        this.c = view2;
        this.d = view3;
        this.f = view4;
        this.g = view5;
        this.h = textView;
    }
}
