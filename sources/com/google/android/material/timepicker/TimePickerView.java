package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int u = 0;
    public final Chip q;
    public final Chip r;
    public final ClockHandView s;
    public final ClockFaceView t;

    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k kVar = new k();
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        this.t = (ClockFaceView) findViewById(R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        materialButtonToggleGroup.l.add(new j());
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.q = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.r = chip2;
        this.s = (ClockHandView) findViewById(R.id.material_clock_hand);
        m mVar = new m(new GestureDetector(getContext(), new l()));
        chip.setOnTouchListener(mVar);
        chip2.setOnTouchListener(mVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(kVar);
        chip2.setOnClickListener(kVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.r.sendAccessibilityEvent(8);
        }
    }

    public void setActiveSelection(int i) {
        boolean z = i == 12;
        Chip chip = this.q;
        chip.setChecked(z);
        chip.setAccessibilityLiveRegion(z ? 2 : 0);
        boolean z2 = i == 10;
        Chip chip2 = this.r;
        chip2.setChecked(z2);
        chip2.setAccessibilityLiveRegion(z2 ? 2 : 0);
    }

    public void setAnimateOnTouchUp(boolean z) {
        this.s.setAnimateOnTouchUp(z);
    }

    public void setHandRotation(float f) {
        this.s.setHandRotation(f);
    }

    public void setHourClickDelegate(androidx.core.view.b bVar) {
        ViewCompat.d0(this.q, bVar);
    }

    public void setMinuteHourDelegate(androidx.core.view.b bVar) {
        ViewCompat.d0(this.r, bVar);
    }

    public void setOnActionUpListener(f fVar) {
        this.s.setOnActionUpListener(fVar);
    }

    public void setValues(String[] strArr, int i) {
        this.t.setValues(strArr, i);
    }

    public void setHandRotation(float f, boolean z) {
        this.s.setHandRotation(f, z);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }
}
