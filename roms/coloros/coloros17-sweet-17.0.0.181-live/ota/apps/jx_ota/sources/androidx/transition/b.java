package androidx.transition;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.widget.ImageView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2285a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2286b;

    public /* synthetic */ b(Class cls, String str) {
        super(cls, str);
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f2285a) {
            case 0:
                Rect rect = (Rect) this.f2286b;
                ((Drawable) obj).copyBounds(rect);
                return new PointF(rect.left, rect.top);
            case 1:
                Matrix matrix = (Matrix) this.f2286b;
                matrix.set(((ImageView) obj).getImageMatrix());
                return matrix;
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                return Float.valueOf(n5.a.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.L.getColorForState(extendedFloatingActionButton.getDrawableState(), ((z5.a) this.f2286b).f13718b.L.getDefaultColor()))));
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f2285a) {
            case 0:
                Drawable drawable = (Drawable) obj;
                PointF pointF = (PointF) obj2;
                Rect rect = (Rect) this.f2286b;
                drawable.copyBounds(rect);
                rect.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                drawable.setBounds(rect);
                break;
            case 1:
                ((ImageView) obj).setImageMatrix((Matrix) obj2);
                break;
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                Float f3 = (Float) obj2;
                int colorForState = extendedFloatingActionButton.L.getColorForState(extendedFloatingActionButton.getDrawableState(), ((z5.a) this.f2286b).f13718b.L.getDefaultColor());
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (n5.a.a(0.0f, Color.alpha(colorForState) / 255.0f, f3.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
                if (f3.floatValue() != 1.0f) {
                    extendedFloatingActionButton.g(colorStateListValueOf);
                } else {
                    extendedFloatingActionButton.g(extendedFloatingActionButton.L);
                }
                break;
        }
    }

    public b() {
        super(Matrix.class, "imageMatrixProperty");
        this.f2286b = new Matrix();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(z5.a aVar) {
        super(Float.class, "LABEL_OPACITY_PROPERTY");
        this.f2286b = aVar;
    }
}
