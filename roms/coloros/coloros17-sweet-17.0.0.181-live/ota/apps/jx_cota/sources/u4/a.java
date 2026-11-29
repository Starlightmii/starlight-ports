package u4;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.oplus.graphics.OplusOutlineAdapter;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUILockScreenPwdInputLayout f9643a;

    public a(COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout) {
        this.f9643a = cOUILockScreenPwdInputLayout;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        if (i.b() != 1) {
            outline.setRoundRect(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()), (view.getScaleY() * view.getHeight()) / 2.0f);
            outline2 = outline;
        } else {
            COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.f9643a;
            if (cOUILockScreenPwdInputLayout.f3350k == null) {
                outline2 = outline;
                cOUILockScreenPwdInputLayout.f3350k = new OplusOutlineAdapter(outline2, 1);
            } else {
                outline2 = outline;
            }
            cOUILockScreenPwdInputLayout.d.set(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()));
            cOUILockScreenPwdInputLayout.f3350k.setSmoothRoundRect(cOUILockScreenPwdInputLayout.d, (view.getScaleY() * view.getHeight()) / 2.0f);
        }
        outline2.setRoundRect(0, 0, (int) (view.getScaleX() * view.getWidth()), (int) (view.getScaleY() * view.getHeight()), (view.getScaleY() * view.getHeight()) / 2.0f);
    }
}
