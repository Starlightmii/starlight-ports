package k3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6496a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6497b;

    public b(n6.b bVar) {
        this.f6497b = bVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f6496a) {
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f6496a) {
            case 0:
                return new c(this);
            default:
                return (n6.b) this.f6497b;
        }
    }

    public b(h hVar) {
        this.f6497b = hVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f6496a) {
            case 0:
                return new c(this);
            default:
                return super.newDrawable(resources);
        }
    }
}
