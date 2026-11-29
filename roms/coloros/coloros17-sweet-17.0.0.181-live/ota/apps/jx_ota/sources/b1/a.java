package b1;

import android.view.View;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import kotlin.jvm.internal.j;
import z0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2574b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, int i9) {
        super(str);
        this.f2574b = i9;
    }

    @Override // z0.h
    public final float b(Object obj) {
        return 0.0f;
    }

    @Override // z0.h
    public final void c(Object obj, float f3) {
        switch (this.f2574b) {
            case 0:
                View target = (View) obj;
                j.g(target, "target");
                OplusAsyncAnimatorUtils.setAlpha(target, f3);
                break;
            case 1:
                View target2 = (View) obj;
                j.g(target2, "target");
                OplusAsyncAnimatorUtils.setRotation(target2, f3);
                break;
            case 2:
                View target3 = (View) obj;
                j.g(target3, "target");
                OplusAsyncAnimatorUtils.setScaleX(target3, f3);
                break;
            case 3:
                View target4 = (View) obj;
                j.g(target4, "target");
                OplusAsyncAnimatorUtils.setScaleY(target4, f3);
                break;
            case 4:
                View target5 = (View) obj;
                j.g(target5, "target");
                OplusAsyncAnimatorUtils.setTranslationX(target5, f3);
                break;
            default:
                View target6 = (View) obj;
                j.g(target6, "target");
                OplusAsyncAnimatorUtils.setTranslationY(target6, f3);
                break;
        }
    }
}
