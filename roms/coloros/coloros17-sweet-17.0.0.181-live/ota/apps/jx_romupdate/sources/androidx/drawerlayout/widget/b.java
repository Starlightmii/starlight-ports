package androidx.drawerlayout.widget;

import android.view.View;
import defpackage.g8;
import defpackage.pg;
import defpackage.w3;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class b extends g8 {
    public final int c;
    public pg d;
    public final w3 e;
    public final /* synthetic */ DrawerLayout f;

    public b(DrawerLayout drawerLayout, int i) {
        this.f = drawerLayout;
        w3 w3Var = new w3(1);
        w3Var.b = this;
        VarHandle.storeStoreFence();
        this.e = w3Var;
        this.c = i;
    }

    public final int N(View view, int i) {
        DrawerLayout drawerLayout = this.f;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    public final void O(View view, int i) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f;
        float width2 = (drawerLayout.a(view, 3) ? i + width : drawerLayout.getWidth() - i) / width;
        DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) view.getLayoutParams();
        if (width2 != layoutParams.b) {
            layoutParams.b = width2;
        }
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }
}
