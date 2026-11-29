package z6;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends LayerDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f13787a;

    public static g a(Drawable drawable) {
        if (drawable instanceof g) {
            return (g) drawable;
        }
        g gVar = new g(new Drawable[]{drawable.mutate()});
        gVar.f13787a = null;
        return gVar;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        boolean z10;
        boolean state = super.setState(iArr);
        ColorStateList colorStateList = this.f13787a;
        if (colorStateList != null) {
            setColorFilter(colorStateList.getColorForState(getState(), 0), PorterDuff.Mode.SRC_IN);
            z10 = true;
        } else {
            z10 = false;
        }
        return state || z10;
    }
}
