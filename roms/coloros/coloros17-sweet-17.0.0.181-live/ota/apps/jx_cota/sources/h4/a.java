package h4;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.button.COUIButton;
import com.oplus.graphics.OplusOutlineAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUIButton f6185a;

    public a(COUIButton cOUIButton) {
        this.f6185a = cOUIButton;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
        COUIButton cOUIButton = this.f6185a;
        cOUIButton.Q = oplusOutlineAdapter;
        Rect rect = cOUIButton.R;
        RectF rectF = cOUIButton.I;
        rect.left = (int) rectF.left;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
        cOUIButton.Q.setSmoothRoundRect(rect, cOUIButton.getDrawableRadius());
    }
}
