package defpackage;

import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class eh extends dh {
    public j8 d;

    public eh(@NonNull ih ihVar, @NonNull WindowInsets windowInsets) {
        super(ihVar, windowInsets);
        this.d = null;
    }

    @Override // defpackage.hh
    @NonNull
    public ih b() {
        return ih.f(this.b.consumeStableInsets());
    }

    @Override // defpackage.hh
    @NonNull
    public ih c() {
        return ih.f(this.b.consumeSystemWindowInsets());
    }

    @Override // defpackage.hh
    @NonNull
    public final j8 e() {
        if (this.d == null) {
            WindowInsets windowInsets = this.b;
            this.d = j8.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.d;
    }

    @Override // defpackage.hh
    public boolean h() {
        return this.b.isConsumed();
    }
}
