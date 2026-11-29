package q0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {
    public final /* synthetic */ int d;

    @Override // androidx.appcompat.app.b
    public final float d(Object obj) {
        switch (this.d) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getScaleX();
            case 2:
                return ((View) obj).getScaleY();
            case 3:
                return ((View) obj).getRotation();
            case 4:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }

    @Override // androidx.appcompat.app.b
    public final void n(Object obj, float f2) {
        switch (this.d) {
            case 0:
                ((View) obj).setAlpha(f2);
                break;
            case 1:
                ((View) obj).setScaleX(f2);
                break;
            case 2:
                ((View) obj).setScaleY(f2);
                break;
            case 3:
                ((View) obj).setRotation(f2);
                break;
            case 4:
                ((View) obj).setRotationX(f2);
                break;
            default:
                ((View) obj).setRotationY(f2);
                break;
        }
    }
}
