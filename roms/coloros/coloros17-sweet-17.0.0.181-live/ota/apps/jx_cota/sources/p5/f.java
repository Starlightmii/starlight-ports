package p5;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabView;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public COUITabLayout f8206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUITabView f8207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f8208c;
    public CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f8209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f8211g;

    public final boolean a() {
        COUITabLayout cOUITabLayout = this.f8206a;
        if (cOUITabLayout != null) {
            return cOUITabLayout.getSelectedTabPosition() == this.f8210f;
        }
        throw new IllegalArgumentException("Tab not attached to a COUITabLayout");
    }
}
