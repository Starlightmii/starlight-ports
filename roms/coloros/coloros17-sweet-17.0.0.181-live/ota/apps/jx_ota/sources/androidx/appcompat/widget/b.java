package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.input.COUIInputListSelectedItemLayout;
import com.coui.appcompat.preference.ListSelectedItemLayout;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f697b;

    public /* synthetic */ b(ListSelectedItemLayout listSelectedItemLayout, int i9) {
        this.f696a = i9;
        this.f697b = listSelectedItemLayout;
    }

    private final void a(int i9) {
    }

    private final void b(int i9) {
    }

    private final void c(int i9) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    private final void e(ColorFilter colorFilter) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ViewGroup viewGroup = this.f697b;
        switch (this.f696a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) viewGroup;
                if (actionBarContainer.f548h) {
                    Drawable drawable = actionBarContainer.f547g;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.f545e;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f546f;
                    if (drawable3 != null && actionBarContainer.f549i) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
            case 1:
                int i9 = COUIInputListSelectedItemLayout.B;
                COUIInputListSelectedItemLayout cOUIInputListSelectedItemLayout = (COUIInputListSelectedItemLayout) viewGroup;
                cOUIInputListSelectedItemLayout.getClass();
                canvas.drawColor(cOUIInputListSelectedItemLayout.f3741y);
                break;
            default:
                int i10 = COUICardListSelectedItemLayout.C;
                COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) viewGroup;
                cOUICardListSelectedItemLayout.getClass();
                canvas.drawColor(cOUICardListSelectedItemLayout.f3399y);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f696a) {
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        switch (this.f696a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f697b;
                if (!actionBarContainer.f548h) {
                    Drawable drawable = actionBarContainer.f545e;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else if (actionBarContainer.f547g != null) {
                    actionBarContainer.f545e.getOutline(outline);
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        int i10 = this.f696a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        int i9 = this.f696a;
    }

    public b(ActionBarContainer actionBarContainer) {
        this.f696a = 0;
        this.f697b = actionBarContainer;
    }
}
