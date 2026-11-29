package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dh extends hh {
    public final WindowInsets b;
    public j8 c;

    public dh(@NonNull ih ihVar, @NonNull WindowInsets windowInsets) {
        super(ihVar);
        this.c = null;
        this.b = windowInsets;
    }

    @Override // defpackage.hh
    @NonNull
    public final j8 f() {
        if (this.c == null) {
            WindowInsets windowInsets = this.b;
            this.c = j8.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.c;
    }

    @Override // defpackage.hh
    public boolean i() {
        return this.b.isRound();
    }
}
