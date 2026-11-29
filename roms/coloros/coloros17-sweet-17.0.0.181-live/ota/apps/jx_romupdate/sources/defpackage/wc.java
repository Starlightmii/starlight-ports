package defpackage;

import android.net.Uri;
import android.provider.BaseColumns;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface wc extends BaseColumns {
    public static final String a;
    public static final String b;

    static {
        Uri.parse("content://com.oplus.romupdate.provider.db/update_list");
        a = "vnd.oplus.cursor.dir/update_list";
        b = "vnd.oplus.cursor.item/update_list";
    }
}
