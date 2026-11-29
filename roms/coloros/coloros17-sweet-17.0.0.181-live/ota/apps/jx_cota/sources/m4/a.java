package m4;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.graphics.OplusOutlineAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f7152a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OplusOutlineAdapter f7153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ COUISwitch f7154c;

    public a(COUISwitch cOUISwitch) {
        this.f7154c = cOUISwitch;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        this.f7153b = new OplusOutlineAdapter(outline, 1);
        COUISwitch cOUISwitch = this.f7154c;
        RectF rectF = cOUISwitch.T;
        int i7 = (int) rectF.left;
        Rect rect = this.f7152a;
        rect.left = i7;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
        this.f7153b.setSmoothRoundRect(rect, (cOUISwitch.getScaleY() * rect.height()) / 2.0f);
    }
}
