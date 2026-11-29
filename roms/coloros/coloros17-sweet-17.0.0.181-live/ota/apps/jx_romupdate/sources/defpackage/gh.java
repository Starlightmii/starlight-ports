package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class gh extends fh {
    public gh(@NonNull ih ihVar, @NonNull WindowInsets windowInsets) {
        super(ihVar, windowInsets);
    }

    @Override // defpackage.hh
    @NonNull
    public ih g(int i, int i2, int i3, int i4) {
        return ih.f(this.b.inset(i, i2, i3, i4));
    }
}
