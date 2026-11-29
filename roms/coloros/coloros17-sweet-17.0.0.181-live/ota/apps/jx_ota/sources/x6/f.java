package x6;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.view.HeaderRecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class f implements s6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemplateLayout f13576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f13577b;
    public final View c;
    public u6.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f13578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f13579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13581h;

    public f(TemplateLayout templateLayout, RecyclerView recyclerView) {
        this.f13576a = templateLayout;
        Context context = templateLayout.getContext();
        u6.b bVar = new u6.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$styleable.SudDividerItemDecoration);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SudDividerItemDecoration_android_listDivider);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudDividerItemDecoration_android_dividerHeight, 0);
        int i9 = typedArrayObtainStyledAttributes.getInt(R$styleable.SudDividerItemDecoration_sudDividerCondition, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable != null) {
            bVar.c = drawable.getIntrinsicHeight();
        } else {
            bVar.c = 0;
        }
        bVar.f13280a = drawable;
        bVar.f13281b = dimensionPixelSize;
        bVar.d = i9;
        this.d = bVar;
        this.f13577b = recyclerView;
        templateLayout.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        if (recyclerView instanceof HeaderRecyclerView) {
            this.c = ((HeaderRecyclerView) recyclerView).getHeader();
        }
        recyclerView.addItemDecoration(this.d);
    }

    public final void a(AttributeSet attributeSet, int i9) {
        TemplateLayout templateLayout = this.f13576a;
        Context context = templateLayout.getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudRecyclerMixin, i9, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SudRecyclerMixin_android_entries, 0);
        if (resourceId != 0) {
            v6.c cVar = new v6.c(context);
            XmlResourceParser xml = ((Resources) cVar.f2749b).getXml(resourceId);
            try {
                Object objL = cVar.l(xml);
                xml.close();
                if (objL != null) {
                    throw new ClassCastException();
                }
                new v6.g(templateLayout instanceof GlifLayout ? ((GlifLayout) templateLayout).f5963i : false);
                throw null;
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudRecyclerMixin_sudDividerInset, -1);
        if (dimensionPixelSize != -1) {
            this.f13580g = dimensionPixelSize;
            this.f13581h = 0;
            b();
        } else {
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudRecyclerMixin_sudDividerInsetStart, 0);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.SudRecyclerMixin_sudDividerInsetEnd, 0);
            this.f13580g = dimensionPixelSize2;
            this.f13581h = dimensionPixelSize3;
            b();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void b() {
        TemplateLayout templateLayout = this.f13576a;
        if (templateLayout.isLayoutDirectionResolved()) {
            if (this.f13578e == null) {
                this.f13578e = this.d.f13280a;
            }
            Drawable drawable = this.f13578e;
            int i9 = this.f13580g;
            int i10 = this.f13581h;
            InsetDrawable insetDrawable = templateLayout.getLayoutDirection() == 1 ? new InsetDrawable(drawable, i10, 0, i9, 0) : new InsetDrawable(drawable, i9, 0, i10, 0);
            this.f13579f = insetDrawable;
            u6.b bVar = this.d;
            bVar.getClass();
            bVar.c = insetDrawable.getIntrinsicHeight();
            bVar.f13280a = insetDrawable;
        }
    }
}
