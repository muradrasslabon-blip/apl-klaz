package ebk.util.deeplink.extractor;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    public static final Pattern a = Pattern.compile("^((s-)?)sortierung:(preis|teuerste|entfernung|neuste|empfohlen)");
    public static final Pattern b = Pattern.compile("^((s-)?)anzeige:(angebote|gesuche)");
    public static final Pattern c = Pattern.compile("^((s-)?)anbieter:(privat|gewerblich)");
    public static final Pattern d = Pattern.compile("^((s-)?)preis:([0-9]+)?:([0-9]+)?");
    public static final Pattern e = Pattern.compile("^k0|^l[0-9]+|^c[0-9]+");
    public static final Pattern f = Pattern.compile("c([0-9]{1,})");
    public static final Pattern g = Pattern.compile("l([0-9]+)(r([0-9]{1,3}))?");
    public static final Pattern h = Pattern.compile("^k0");
    public static final Pattern i = Pattern.compile("^((s-)?)(.*)");
    public static final Pattern j = Pattern.compile("^((s-)?)lastvisiteddate:(.*)");
    public static final Pattern k = Pattern.compile("^((s-)?)paketdienst:(DHL|HERMES)", 2);
    public static final Pattern l = Pattern.compile("^((s-)?)direktkaufen:(aktiv)");
    public static final Pattern m = Pattern.compile("^((s-)?)versand:(ja|nein)");
}
