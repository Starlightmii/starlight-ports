package i5;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.snackbar.COUINotificationSnackBar;
import com.google.android.material.imageview.ShapeableImageView;
import com.oplus.graphics.OplusOutline;
import com.support.appcompat.R$attr;
import w6.h;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f6371c;

    public b(COUINotificationSnackBar cOUINotificationSnackBar, Context context) {
        this.f6369a = 0;
        this.f6371c = cOUINotificationSnackBar;
        this.f6370b = context;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f6369a) {
            case 0:
                boolean z10 = ((COUINotificationSnackBar) this.f6371c).R;
                Context context = (Context) this.f6370b;
                if (!z10) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), j.f(context, R$attr.couiRoundCornerL));
                } else {
                    new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), j.f(context, R$attr.couiRoundCornerLRadius), j.g(context, R$attr.couiRoundCornerLWeight));
                }
                break;
            default:
                ShapeableImageView shapeableImageView = (ShapeableImageView) this.f6371c;
                if (shapeableImageView.f4553l != null) {
                    if (shapeableImageView.f4552k == null) {
                        shapeableImageView.f4552k = new h(shapeableImageView.f4553l);
                    }
                    RectF rectF = shapeableImageView.f4547e;
                    Rect rect = (Rect) this.f6370b;
                    rectF.round(rect);
                    shapeableImageView.f4552k.setBounds(rect);
                    shapeableImageView.f4552k.getOutline(outline);
                    break;
                }
                break;
        }
    }

    public b(ShapeableImageView shapeableImageView) {
        this.f6369a = 1;
        this.f6371c = shapeableImageView;
        this.f6370b = new Rect();
    }
}
