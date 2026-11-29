package x6;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupdesign.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements s6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemplateLayout f13569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListView f13570b;
    public InsetDrawable c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13572f;

    public c(TemplateLayout templateLayout, AttributeSet attributeSet, int i9) {
        this.f13569a = templateLayout;
        Context context = templateLayout.getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudListMixin, i9, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudListMixin_android_entries, 0);
        if (resourceId != 0) {
            v6.c cVar = new v6.c(context);
            XmlResourceParser xml = ((Resources) cVar.f2749b).getXml(resourceId);
            try {
                Object objL = cVar.l(xml);
                xml.close();
                if (objL != null) {
                    throw new ClassCastException();
                }
                new v6.b();
                throw null;
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudListMixin_sudDividerInset, -1);
        if (dimensionPixelSize != -1) {
            this.f13571e = dimensionPixelSize;
            this.f13572f = 0;
            b();
        } else {
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudListMixin_sudDividerInsetStart, 0);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudListMixin_sudDividerInsetEnd, 0);
            this.f13571e = dimensionPixelSize2;
            this.f13572f = dimensionPixelSize3;
            b();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final ListView a() {
        if (this.f13570b == null) {
            View viewB = this.f13569a.b(R.id.list);
            if (viewB instanceof ListView) {
                this.f13570b = (ListView) viewB;
            }
        }
        return this.f13570b;
    }

    public final void b() {
        ListView listViewA = a();
        if (listViewA == null) {
            return;
        }
        TemplateLayout templateLayout = this.f13569a;
        if (templateLayout.isLayoutDirectionResolved()) {
            if (this.d == null) {
                this.d = listViewA.getDivider();
            }
            Drawable drawable = this.d;
            int i9 = this.f13571e;
            int i10 = this.f13572f;
            InsetDrawable insetDrawable = templateLayout.getLayoutDirection() == 1 ? new InsetDrawable(drawable, i10, 0, i9, 0) : new InsetDrawable(drawable, i9, 0, i10, 0);
            this.c = insetDrawable;
            listViewA.setDivider(insetDrawable);
        }
    }
}
