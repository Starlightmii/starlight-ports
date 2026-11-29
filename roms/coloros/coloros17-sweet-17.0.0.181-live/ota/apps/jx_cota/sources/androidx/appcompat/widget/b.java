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
    public final /* synthetic */ int f657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f658b;

    public /* synthetic */ b(ListSelectedItemLayout listSelectedItemLayout, int i7) {
        this.f657a = i7;
        this.f658b = listSelectedItemLayout;
    }

    private final void a(int i7) {
    }

    private final void b(int i7) {
    }

    private final void c(int i7) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    private final void e(ColorFilter colorFilter) {
    }

    private final void f(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        ViewGroup viewGroup = this.f658b;
        switch (this.f657a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) viewGroup;
                if (actionBarContainer.f468h) {
                    Drawable drawable = actionBarContainer.f467g;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.f465e;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f466f;
                    if (drawable3 != null && actionBarContainer.f469i) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = COUICardListSelectedItemLayout.f3085w;
                COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = (COUICardListSelectedItemLayout) viewGroup;
                cOUICardListSelectedItemLayout.getClass();
                canvas.drawColor(cOUICardListSelectedItemLayout.f3098s);
                break;
            default:
                int i10 = COUIInputListSelectedItemLayout.f3326v;
                COUIInputListSelectedItemLayout cOUIInputListSelectedItemLayout = (COUIInputListSelectedItemLayout) viewGroup;
                cOUIInputListSelectedItemLayout.getClass();
                canvas.drawColor(cOUIInputListSelectedItemLayout.f3339s);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f657a) {
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        switch (this.f657a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f658b;
                if (!actionBarContainer.f468h) {
                    Drawable drawable = actionBarContainer.f465e;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else if (actionBarContainer.f467g != null) {
                    actionBarContainer.f465e.getOutline(outline);
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        int i10 = this.f657a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        int i7 = this.f657a;
    }

    public b(ActionBarContainer actionBarContainer) {
        this.f657a = 0;
        this.f658b = actionBarContainer;
    }
}
