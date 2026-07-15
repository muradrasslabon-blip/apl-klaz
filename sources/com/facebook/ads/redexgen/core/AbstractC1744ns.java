package com.facebook.ads.redexgen.core;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1744ns {
    public static final AbstractC1744ns A00 = new C0288Be();
    public static final AbstractC1744ns A02 = new C0286Bc(-1);
    public static final AbstractC1744ns A01 = new C0286Bc(1);

    public abstract int A05();

    public abstract AbstractC1744ns A06(int left, int right);

    public abstract AbstractC1744ns A07(long left, long right);

    public abstract <T> AbstractC1744ns A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator);

    public abstract AbstractC1744ns A09(boolean left, boolean right);

    public abstract AbstractC1744ns A0A(boolean left, boolean right);

    public AbstractC1744ns() {
    }

    public /* synthetic */ AbstractC1744ns(C0288Be c0288Be) {
        this();
    }

    public static AbstractC1744ns A01() {
        return A00;
    }
}
