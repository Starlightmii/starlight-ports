package u4;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.graphics.OplusOutlineAdapter;
import ra.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ COUILockScreenPwdInputView f9644a;

    public c(COUILockScreenPwdInputView cOUILockScreenPwdInputView) {
        this.f9644a = cOUILockScreenPwdInputView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (i.b() != 1) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
            return;
        }
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = this.f9644a;
        if (cOUILockScreenPwdInputView.K == null) {
            cOUILockScreenPwdInputView.K = new OplusOutlineAdapter(outline, 1);
        }
        cOUILockScreenPwdInputView.E.set(0, 0, view.getWidth(), view.getHeight());
        cOUILockScreenPwdInputView.K.setSmoothRoundRect(cOUILockScreenPwdInputView.E, (view.getScaleY() * view.getHeight()) / 2.0f);
    }
}
