package defpackage;

import android.content.Context;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f4 {
    public final Context a;
    public yd b;

    public f4(Context context) {
        this.a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof pe)) {
            return menuItem;
        }
        pe peVar = (pe) menuItem;
        if (this.b == null) {
            this.b = new yd();
        }
        MenuItem menuItem2 = (MenuItem) this.b.getOrDefault(menuItem, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ha haVar = new ha(this.a, peVar);
        this.b.put(peVar, haVar);
        return haVar;
    }
}
