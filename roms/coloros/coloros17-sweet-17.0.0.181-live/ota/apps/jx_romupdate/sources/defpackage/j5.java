package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j5 {
    public static final Uri a = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");
    public static final boolean b;

    static {
        try {
            b = g8.j();
        } catch (Exception e) {
            nb.b("Const", "log failed:" + e);
            b = false;
        }
    }
}
