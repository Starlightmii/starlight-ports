package androidx.appcompat.app;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup.MarginLayoutParams {
    public int gravity;

    public a(a aVar) {
        super((ViewGroup.MarginLayoutParams) aVar);
        this.gravity = 0;
        this.gravity = aVar.gravity;
    }

    public a(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.gravity = 0;
    }
}
