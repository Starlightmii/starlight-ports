package a6;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;
import i6.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f155a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShapeableImageView f156b;

    public a(ShapeableImageView shapeableImageView) {
        this.f156b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.f156b;
        if (shapeableImageView.f5590r == null) {
            return;
        }
        if (shapeableImageView.f5589p == null) {
            shapeableImageView.f5589p = new h(shapeableImageView.f5590r);
        }
        RectF rectF = shapeableImageView.f5583e;
        Rect rect = this.f155a;
        rectF.round(rect);
        shapeableImageView.f5589p.setBounds(rect);
        shapeableImageView.f5589p.getOutline(outline);
    }
}
