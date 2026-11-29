package i5;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f6380c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ COUISnackBar f6381e;

    public f(COUISnackBar cOUISnackBar, int i7, int i10, float f2, int i11) {
        this.f6381e = cOUISnackBar;
        this.f6378a = i7;
        this.f6379b = i10;
        this.f6380c = f2;
        this.d = i11;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int iB = i.b();
        int i7 = this.f6378a;
        COUISnackBar cOUISnackBar = this.f6381e;
        if (iB == 1) {
            new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), cOUISnackBar.f3932u ? view.getHeight() / 2.0f : i7);
            return;
        }
        int iB2 = i.b();
        int i10 = this.d;
        if (iB2 != 0) {
            if (cOUISnackBar.f3932u) {
                i7 = i10;
            }
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i7);
        } else if (cOUISnackBar.f3932u) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i10);
        } else {
            new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f6379b, this.f6380c);
        }
    }
}
