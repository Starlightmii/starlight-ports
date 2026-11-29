package com.coui.appcompat.list;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.AbsListView;
import android.widget.ListView;
import v4.b;

/* JADX INFO: loaded from: classes.dex */
public class COUIListViewCompat extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f3386b;

    public COUIListViewCompat(Context context) {
        this(context, null);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f3385a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        setSelectorEnabled(true);
        getSelector();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable, v4.b] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        ?? bVar = drawable != null ? new b(drawable) : 0;
        this.f3386b = bVar;
        super.setSelector((Drawable) bVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
    }

    public void setSelectorEnabled(boolean z10) {
        b bVar = this.f3386b;
        if (bVar != null) {
            bVar.getClass();
        }
    }

    public COUIListViewCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIListViewCompat(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3385a = new Rect();
        try {
            AbsListView.class.getDeclaredField("mIsChildViewEnabled").setAccessible(true);
        } catch (NoSuchFieldException e10) {
            e10.printStackTrace();
        }
    }
}
