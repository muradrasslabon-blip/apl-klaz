package org.prebid.mobile.rendering.video;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class VideoAdEvent$Event {
    private static final /* synthetic */ VideoAdEvent$Event[] $VALUES;
    public static final VideoAdEvent$Event AD_ACCEPTINVITATION;
    public static final VideoAdEvent$Event AD_ACCEPTINVITATIONLINEAR;
    public static final VideoAdEvent$Event AD_CLICK;
    public static final VideoAdEvent$Event AD_CLOSE;
    public static final VideoAdEvent$Event AD_CLOSELINEAR;
    public static final VideoAdEvent$Event AD_COLLAPSE;
    public static final VideoAdEvent$Event AD_COMPLETE;
    public static final VideoAdEvent$Event AD_CREATIVEVIEW;
    public static final VideoAdEvent$Event AD_ERROR;
    public static final VideoAdEvent$Event AD_EXITFULLSCREEN;
    public static final VideoAdEvent$Event AD_EXPAND;
    public static final VideoAdEvent$Event AD_FIRSTQUARTILE;
    public static final VideoAdEvent$Event AD_FULLSCREEN;
    public static final VideoAdEvent$Event AD_IMPRESSION;
    public static final VideoAdEvent$Event AD_MIDPOINT;
    public static final VideoAdEvent$Event AD_MUTE;
    public static final VideoAdEvent$Event AD_PAUSE;
    public static final VideoAdEvent$Event AD_RESUME;
    public static final VideoAdEvent$Event AD_REWIND;
    public static final VideoAdEvent$Event AD_SKIP;
    public static final VideoAdEvent$Event AD_START;
    public static final VideoAdEvent$Event AD_THIRDQUARTILE;
    public static final VideoAdEvent$Event AD_UNMUTE;

    static {
        VideoAdEvent$Event videoAdEvent$Event = new VideoAdEvent$Event("AD_CREATIVEVIEW", 0);
        AD_CREATIVEVIEW = videoAdEvent$Event;
        VideoAdEvent$Event videoAdEvent$Event2 = new VideoAdEvent$Event("AD_START", 1);
        AD_START = videoAdEvent$Event2;
        VideoAdEvent$Event videoAdEvent$Event3 = new VideoAdEvent$Event("AD_FIRSTQUARTILE", 2);
        AD_FIRSTQUARTILE = videoAdEvent$Event3;
        VideoAdEvent$Event videoAdEvent$Event4 = new VideoAdEvent$Event("AD_MIDPOINT", 3);
        AD_MIDPOINT = videoAdEvent$Event4;
        VideoAdEvent$Event videoAdEvent$Event5 = new VideoAdEvent$Event("AD_THIRDQUARTILE", 4);
        AD_THIRDQUARTILE = videoAdEvent$Event5;
        VideoAdEvent$Event videoAdEvent$Event6 = new VideoAdEvent$Event("AD_COMPLETE", 5);
        AD_COMPLETE = videoAdEvent$Event6;
        VideoAdEvent$Event videoAdEvent$Event7 = new VideoAdEvent$Event("AD_MUTE", 6);
        AD_MUTE = videoAdEvent$Event7;
        VideoAdEvent$Event videoAdEvent$Event8 = new VideoAdEvent$Event("AD_UNMUTE", 7);
        AD_UNMUTE = videoAdEvent$Event8;
        VideoAdEvent$Event videoAdEvent$Event9 = new VideoAdEvent$Event("AD_PAUSE", 8);
        AD_PAUSE = videoAdEvent$Event9;
        VideoAdEvent$Event videoAdEvent$Event10 = new VideoAdEvent$Event("AD_REWIND", 9);
        AD_REWIND = videoAdEvent$Event10;
        VideoAdEvent$Event videoAdEvent$Event11 = new VideoAdEvent$Event("AD_RESUME", 10);
        AD_RESUME = videoAdEvent$Event11;
        VideoAdEvent$Event videoAdEvent$Event12 = new VideoAdEvent$Event("AD_FULLSCREEN", 11);
        AD_FULLSCREEN = videoAdEvent$Event12;
        VideoAdEvent$Event videoAdEvent$Event13 = new VideoAdEvent$Event("AD_EXITFULLSCREEN", 12);
        AD_EXITFULLSCREEN = videoAdEvent$Event13;
        VideoAdEvent$Event videoAdEvent$Event14 = new VideoAdEvent$Event("AD_EXPAND", 13);
        AD_EXPAND = videoAdEvent$Event14;
        VideoAdEvent$Event videoAdEvent$Event15 = new VideoAdEvent$Event("AD_COLLAPSE", 14);
        AD_COLLAPSE = videoAdEvent$Event15;
        VideoAdEvent$Event videoAdEvent$Event16 = new VideoAdEvent$Event("AD_ACCEPTINVITATION", 15);
        AD_ACCEPTINVITATION = videoAdEvent$Event16;
        VideoAdEvent$Event videoAdEvent$Event17 = new VideoAdEvent$Event("AD_ACCEPTINVITATIONLINEAR", 16);
        AD_ACCEPTINVITATIONLINEAR = videoAdEvent$Event17;
        VideoAdEvent$Event videoAdEvent$Event18 = new VideoAdEvent$Event("AD_CLOSELINEAR", 17);
        AD_CLOSELINEAR = videoAdEvent$Event18;
        VideoAdEvent$Event videoAdEvent$Event19 = new VideoAdEvent$Event("AD_CLOSE", 18);
        AD_CLOSE = videoAdEvent$Event19;
        VideoAdEvent$Event videoAdEvent$Event20 = new VideoAdEvent$Event("AD_SKIP", 19);
        AD_SKIP = videoAdEvent$Event20;
        VideoAdEvent$Event videoAdEvent$Event21 = new VideoAdEvent$Event("AD_ERROR", 20);
        AD_ERROR = videoAdEvent$Event21;
        VideoAdEvent$Event videoAdEvent$Event22 = new VideoAdEvent$Event("AD_IMPRESSION", 21);
        AD_IMPRESSION = videoAdEvent$Event22;
        VideoAdEvent$Event videoAdEvent$Event23 = new VideoAdEvent$Event("AD_CLICK", 22);
        AD_CLICK = videoAdEvent$Event23;
        $VALUES = new VideoAdEvent$Event[]{videoAdEvent$Event, videoAdEvent$Event2, videoAdEvent$Event3, videoAdEvent$Event4, videoAdEvent$Event5, videoAdEvent$Event6, videoAdEvent$Event7, videoAdEvent$Event8, videoAdEvent$Event9, videoAdEvent$Event10, videoAdEvent$Event11, videoAdEvent$Event12, videoAdEvent$Event13, videoAdEvent$Event14, videoAdEvent$Event15, videoAdEvent$Event16, videoAdEvent$Event17, videoAdEvent$Event18, videoAdEvent$Event19, videoAdEvent$Event20, videoAdEvent$Event21, videoAdEvent$Event22, videoAdEvent$Event23};
    }

    public static VideoAdEvent$Event valueOf(String str) {
        return (VideoAdEvent$Event) Enum.valueOf(VideoAdEvent$Event.class, str);
    }

    public static VideoAdEvent$Event[] values() {
        return (VideoAdEvent$Event[]) $VALUES.clone();
    }
}
