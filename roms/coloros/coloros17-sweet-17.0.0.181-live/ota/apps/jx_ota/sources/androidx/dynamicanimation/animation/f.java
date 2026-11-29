package androidx.dynamicanimation.animation;

import android.util.FloatProperty;
import com.coui.appcompat.progressbar.COUILoadProgress;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1517a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1518b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, FloatProperty floatProperty) {
        super(str);
        this.f1518b = floatProperty;
    }

    @Override // androidx.dynamicanimation.animation.g
    public final float getValue(Object obj) {
        switch (this.f1517a) {
            case 0:
                return ((Float) ((FloatProperty) this.f1518b).get(obj)).floatValue();
            case 1:
                return 0.0f;
            default:
                return ((h) this.f1518b).f1519a;
        }
    }

    @Override // androidx.dynamicanimation.animation.g
    public final void setValue(Object obj, float f3) {
        switch (this.f1517a) {
            case 0:
                ((FloatProperty) this.f1518b).setValue(obj, f3);
                break;
            case 1:
                COUILoadProgress cOUILoadProgress = (COUILoadProgress) this.f1518b;
                cOUILoadProgress.f4431i = f3;
                cOUILoadProgress.invalidate();
                break;
            default:
                ((h) this.f1518b).f1519a = f3;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(COUILoadProgress cOUILoadProgress) {
        super("VisualProgressProperty");
        this.f1518b = cOUILoadProgress;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super("FloatValueHolder");
        this.f1518b = hVar;
    }
}
