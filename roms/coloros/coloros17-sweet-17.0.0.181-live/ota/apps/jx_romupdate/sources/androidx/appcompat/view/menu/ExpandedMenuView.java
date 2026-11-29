package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import defpackage.aa;
import defpackage.ba;
import defpackage.cf;
import defpackage.da;
import defpackage.qa;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class ExpandedMenuView extends ListView implements aa, qa, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};
    public ba a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        cf cfVarE = cf.e(context, attributeSet, b, i);
        TypedArray typedArray = cfVarE.b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(cfVarE.b(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(cfVarE.b(1));
        }
        cfVarE.f();
    }

    @Override // defpackage.aa
    public final boolean a(da daVar) {
        return this.a.q(daVar, null, 0);
    }

    @Override // defpackage.qa
    public final void b(ba baVar) {
        this.a = baVar;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        a((da) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
