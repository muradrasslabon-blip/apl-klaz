package org.prebid.mobile.rendering.interstitial.rewarded;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class RewardedClosingRules {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Action {
        private static final /* synthetic */ Action[] $VALUES;
        public static final Action AUTO_CLOSE;
        public static final Action CLOSE_BUTTON;

        static {
            Action action = new Action("AUTO_CLOSE", 0);
            AUTO_CLOSE = action;
            Action action2 = new Action("CLOSE_BUTTON", 1);
            CLOSE_BUTTON = action2;
            $VALUES = new Action[]{action, action2};
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }
    }
}
