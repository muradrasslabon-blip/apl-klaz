package com.microsoft.clarity.models.repositories;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public final com.microsoft.clarity.models.b a;
    public final String b;
    public final String c;

    public b(com.microsoft.clarity.models.b bVar, String str, String str2) {
        bVar.getClass();
        this.a = bVar;
        this.b = str;
        this.c = str2;
    }

    public void a(OutputStream outputStream) throws IOException {
        outputStream.getClass();
        Files.copy(Paths.get(this.c, new String[0]), outputStream);
    }
}
