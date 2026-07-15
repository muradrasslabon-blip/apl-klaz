package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$WriteException extends Exception {
    public final boolean a;
    public final Format b;

    public AudioSink$WriteException(int i, Format format, boolean z) {
        StringBuilder sb = new StringBuilder(36);
        sb.append("AudioTrack write failed: ");
        sb.append(i);
        super(sb.toString());
        this.a = z;
        this.b = format;
    }
}
