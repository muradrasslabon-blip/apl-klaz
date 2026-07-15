package com.behaviosec.android;

import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public interface IBehavioSecFieldCallback {
    public static final String MASKED_COLLECTION = "fm";
    public static final String NORMAL_COLLECTION = "f";

    String getFieldName(EditText editText);

    String getFieldType(EditText editText);

    Boolean shouldBeMonitored(EditText editText);
}
