package org.prebid.mobile.rendering.interstitial.rewarded;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class RewardedCompletionRules {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PlaybackEvent {
        private static final /* synthetic */ PlaybackEvent[] $VALUES;
        public static final PlaybackEvent COMPLETE;
        public static final PlaybackEvent FIRST_QUARTILE;
        public static final PlaybackEvent MIDPOINT;
        public static final PlaybackEvent START;
        public static final PlaybackEvent THIRD_QUARTILE;

        static {
            PlaybackEvent playbackEvent = new PlaybackEvent("START", 0);
            START = playbackEvent;
            PlaybackEvent playbackEvent2 = new PlaybackEvent("FIRST_QUARTILE", 1);
            FIRST_QUARTILE = playbackEvent2;
            PlaybackEvent playbackEvent3 = new PlaybackEvent("MIDPOINT", 2);
            MIDPOINT = playbackEvent3;
            PlaybackEvent playbackEvent4 = new PlaybackEvent("THIRD_QUARTILE", 3);
            THIRD_QUARTILE = playbackEvent4;
            PlaybackEvent playbackEvent5 = new PlaybackEvent("COMPLETE", 4);
            COMPLETE = playbackEvent5;
            $VALUES = new PlaybackEvent[]{playbackEvent, playbackEvent2, playbackEvent3, playbackEvent4, playbackEvent5};
        }

        public static PlaybackEvent valueOf(String str) {
            return (PlaybackEvent) Enum.valueOf(PlaybackEvent.class, str);
        }

        public static PlaybackEvent[] values() {
            return (PlaybackEvent[]) $VALUES.clone();
        }
    }
}
