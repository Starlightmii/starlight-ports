package c1;

import android.view.View;
import kotlin.jvm.internal.j;
import z0.d;
import z0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2698b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, int i9) {
        super(str);
        this.f2698b = i9;
    }

    @Override // z0.h
    public final float b(Object obj) {
        switch (this.f2698b) {
            case 0:
                View target = (View) obj;
                j.g(target, "target");
                return target.getAlpha();
            case 1:
                View target2 = (View) obj;
                j.g(target2, "target");
                return target2.getX();
            case 2:
                View target3 = (View) obj;
                j.g(target3, "target");
                return target3.getY();
            case 3:
                View target4 = (View) obj;
                j.g(target4, "target");
                return target4.getRotation();
            case 4:
                View target5 = (View) obj;
                j.g(target5, "target");
                return target5.getScaleX();
            case 5:
                View target6 = (View) obj;
                j.g(target6, "target");
                return target6.getScaleY();
            case 6:
                View target7 = (View) obj;
                j.g(target7, "target");
                return target7.getScrollX();
            case 7:
                View target8 = (View) obj;
                j.g(target8, "target");
                return target8.getScrollY();
            case 8:
                View target9 = (View) obj;
                j.g(target9, "target");
                return target9.getTranslationX();
            case 9:
                View target10 = (View) obj;
                j.g(target10, "target");
                return target10.getTranslationY();
            default:
                d target11 = (d) obj;
                j.g(target11, "target");
                return target11.f13707a;
        }
    }

    @Override // z0.h
    public final void c(Object obj, float f3) {
        switch (this.f2698b) {
            case 0:
                View target = (View) obj;
                j.g(target, "target");
                target.setAlpha(f3);
                break;
            case 1:
                View target2 = (View) obj;
                j.g(target2, "target");
                target2.setX(f3);
                break;
            case 2:
                View target3 = (View) obj;
                j.g(target3, "target");
                target3.setY(f3);
                break;
            case 3:
                View target4 = (View) obj;
                j.g(target4, "target");
                target4.setRotation(f3);
                break;
            case 4:
                View target5 = (View) obj;
                j.g(target5, "target");
                target5.setScaleX(f3);
                break;
            case 5:
                View target6 = (View) obj;
                j.g(target6, "target");
                target6.setScaleY(f3);
                break;
            case 6:
                View target7 = (View) obj;
                j.g(target7, "target");
                target7.setScrollX((int) f3);
                break;
            case 7:
                View target8 = (View) obj;
                j.g(target8, "target");
                target8.setScrollY((int) f3);
                break;
            case 8:
                View target9 = (View) obj;
                j.g(target9, "target");
                target9.setTranslationX(f3);
                break;
            case 9:
                View target10 = (View) obj;
                j.g(target10, "target");
                target10.setTranslationY(f3);
                break;
            default:
                d target11 = (d) obj;
                j.g(target11, "target");
                target11.f13707a = f3;
                break;
        }
    }
}
