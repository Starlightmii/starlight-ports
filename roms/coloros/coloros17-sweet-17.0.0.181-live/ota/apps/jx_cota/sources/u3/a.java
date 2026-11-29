package u3;

import android.content.Context;
import android.graphics.BlendMode;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlendMode f9566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BlendMode f9567c;

    public a(float f2, BlendMode blendMode, BlendMode blendMode2) {
        ka.i.e(blendMode, "blendModeLayer1");
        ka.i.e(blendMode2, "blendModeLayer2");
        this.f9565a = f2;
        this.f9566b = blendMode;
        this.f9567c = blendMode2;
    }

    public abstract int a(Context context);

    public abstract int b(Context context);
}
