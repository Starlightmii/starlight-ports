package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.oplus.systemui.plugins.r8.C0180fg;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.InterfaceC0041ag;
import com.oplus.systemui.plugins.r8.InterfaceC0654wg;
import com.oplus.systemui.plugins.r8.MenuC0069bg;

/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC0041ag, InterfaceC0654wg, AdapterView.OnItemClickListener {
    public static final int[] c = {R.attr.background, R.attr.divider};
    public MenuC0069bg b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0222h2 c0222h2L = C0222h2.l(context, attributeSet, c, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c0222h2L.g(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c0222h2L.g(1));
        }
        c0222h2L.n();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0041ag
    public final boolean b(C0180fg c0180fg) {
        return this.b.q(c0180fg, null, 0);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0654wg
    public final void c(MenuC0069bg menuC0069bg) {
        this.b = menuC0069bg;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        b((C0180fg) getAdapter().getItem(i));
    }
}
