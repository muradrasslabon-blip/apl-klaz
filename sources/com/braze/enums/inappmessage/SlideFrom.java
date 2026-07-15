package com.braze.enums.inappmessage;

import io.ktor.http.g0;
import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class SlideFrom {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SlideFrom[] $VALUES;
    public static final SlideFrom TOP = new SlideFrom("TOP", 0);
    public static final SlideFrom BOTTOM = new SlideFrom("BOTTOM", 1);

    private static final /* synthetic */ SlideFrom[] $values() {
        return new SlideFrom[]{TOP, BOTTOM};
    }

    static {
        SlideFrom[] slideFromArr$values = $values();
        $VALUES = slideFromArr$values;
        $ENTRIES = g0.d(slideFromArr$values);
    }

    private SlideFrom(String str, int i) {
    }

    public static SlideFrom valueOf(String str) {
        return (SlideFrom) Enum.valueOf(SlideFrom.class, str);
    }

    public static SlideFrom[] values() {
        return (SlideFrom[]) $VALUES.clone();
    }
}
