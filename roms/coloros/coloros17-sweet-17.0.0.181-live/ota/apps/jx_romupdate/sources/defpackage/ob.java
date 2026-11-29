package defpackage;

import android.view.View;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ob implements View.OnClickListener {
    public final /* synthetic */ int a;
    public /* synthetic */ PagerTabStrip b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ViewPager viewPager = this.b.a;
                viewPager.getClass();
                viewPager.k(false);
                break;
            default:
                ViewPager viewPager2 = this.b.a;
                viewPager2.getClass();
                viewPager2.k(false);
                break;
        }
    }
}
