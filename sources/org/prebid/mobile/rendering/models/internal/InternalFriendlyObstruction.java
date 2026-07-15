package org.prebid.mobile.rendering.models.internal;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class InternalFriendlyObstruction {
    public final WeakReference a;
    public final Purpose b;
    public final String c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Purpose {
        private static final /* synthetic */ Purpose[] $VALUES;
        public static final Purpose CLOSE_AD;
        public static final Purpose OTHER;
        public static final Purpose VIDEO_CONTROLS;

        static {
            Purpose purpose = new Purpose("CLOSE_AD", 0);
            CLOSE_AD = purpose;
            Purpose purpose2 = new Purpose("OTHER", 1);
            OTHER = purpose2;
            Purpose purpose3 = new Purpose("VIDEO_CONTROLS", 2);
            VIDEO_CONTROLS = purpose3;
            $VALUES = new Purpose[]{purpose, purpose2, purpose3};
        }

        public static Purpose valueOf(String str) {
            return (Purpose) Enum.valueOf(Purpose.class, str);
        }

        public static Purpose[] values() {
            return (Purpose[]) $VALUES.clone();
        }
    }

    public InternalFriendlyObstruction(View view, Purpose purpose, String str) {
        this.a = new WeakReference(view);
        this.b = purpose;
        this.c = str;
    }
}
