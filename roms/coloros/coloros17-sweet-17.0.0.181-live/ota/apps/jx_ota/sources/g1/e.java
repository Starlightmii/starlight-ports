package g1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.dynamicanimation.animation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9029a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(String str, int i9) {
        super(str);
        this.f9029a = i9;
    }

    @Override // androidx.dynamicanimation.animation.g
    public final float getValue(Object obj) {
        switch (this.f9029a) {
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

    @Override // androidx.dynamicanimation.animation.g
    public final void setValue(Object obj, float f3) {
        switch (this.f9029a) {
            case 0:
                ((View) obj).setAlpha(f3);
                break;
            case 1:
                ((View) obj).setScaleX(f3);
                break;
            case 2:
                ((View) obj).setScaleY(f3);
                break;
            case 3:
                ((View) obj).setRotation(f3);
                break;
            case 4:
                ((View) obj).setRotationX(f3);
                break;
            default:
                ((View) obj).setRotationY(f3);
                break;
        }
    }
}
