package t1;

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
    public final Rect f13118a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OplusOutlineAdapter f13119b;
    public final /* synthetic */ COUISwitch c;

    public a(COUISwitch cOUISwitch) {
        this.c = cOUISwitch;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        this.f13119b = new OplusOutlineAdapter(outline, 1);
        COUISwitch cOUISwitch = this.c;
        RectF rectF = cOUISwitch.f3423c0;
        int i9 = (int) rectF.left;
        Rect rect = this.f13118a;
        rect.left = i9;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
        this.f13119b.setSmoothRoundRect(rect, (cOUISwitch.getScaleY() * rect.height()) / 2.0f);
    }
}
