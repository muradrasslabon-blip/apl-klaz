package com.microsoft.clarity.models.observers;

import android.graphics.Picture;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {
    public final Picture b;
    public final com.microsoft.clarity.models.viewhierarchy.a c;
    public final boolean d;
    public final boolean e;
    public final Function1 f;
    public final boolean g;
    public final f h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final ArrayList n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Picture picture, com.microsoft.clarity.models.viewhierarchy.a aVar, boolean z, boolean z2, Function1 function1, boolean z3, long j, f fVar, int i, int i2, int i3, int i4, float f, ArrayList arrayList) {
        super(j);
        fVar.getClass();
        this.b = picture;
        this.c = aVar;
        this.d = z;
        this.e = z2;
        this.f = function1;
        this.g = z3;
        this.h = fVar;
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = arrayList;
    }
}
