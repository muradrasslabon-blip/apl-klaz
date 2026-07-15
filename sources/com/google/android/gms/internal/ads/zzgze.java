package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgze {
    public static final FileOutputStream zza(File file, zzgwj zzgwjVar, zzgyv zzgyvVar) {
        return new FileOutputStream(file, zzgwjVar.contains(zzgzd.APPEND));
    }
}
