package kotlin.text;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final e a;

    static {
        e eVar = new e();
        if (!io.ktor.utils.io.core.b.b("  ") && !io.ktor.utils.io.core.b.b("") && !io.ktor.utils.io.core.b.b("")) {
            io.ktor.utils.io.core.b.b("");
        }
        a = eVar;
    }

    public final void a(String str, StringBuilder sb) {
        androidx.compose.material.c.w(sb, Api.BaseClientBuilder.API_PRIORITY_OTHER, str, "bytesPerLine = ", ",");
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append("  ");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        androidx.compose.material.c.A(sb, str, "bytePrefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append("");
        sb.append("\"");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BytesHexFormat(\n");
        a("    ", sb);
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
