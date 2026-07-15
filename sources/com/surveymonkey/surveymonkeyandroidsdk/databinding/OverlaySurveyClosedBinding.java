package com.surveymonkey.surveymonkeyandroidsdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.a;
import com.braze.models.r;
import com.surveymonkey.surveymonkeyandroidsdk.R;

/* JADX INFO: loaded from: classes4.dex */
public final class OverlaySurveyClosedBinding implements a {
    private final RelativeLayout rootView;
    public final RelativeLayout smFeedbackSurveyClosed;

    public OverlaySurveyClosedBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.smFeedbackSurveyClosed = relativeLayout2;
    }

    public static OverlaySurveyClosedBinding bind(View view) {
        if (view != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            return new OverlaySurveyClosedBinding(relativeLayout, relativeLayout);
        }
        r.c("rootView");
        return null;
    }

    public static OverlaySurveyClosedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.overlay_survey_closed, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.a
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static OverlaySurveyClosedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }
}
