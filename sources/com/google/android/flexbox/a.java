package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    void b(View view, int i, int i2, b bVar);

    int c(int i, int i2, int i3);

    View d(int i);

    int e(int i, int i2, int i3);

    int f(View view);

    void g(b bVar);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    View h(int i);

    void i(int i, View view);

    int j(View view, int i, int i2);

    boolean k();

    void setFlexLines(List list);
}
