package f5;

import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.searchview.SearchBarBackgroundView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5689b;

    public /* synthetic */ n(int i7, Object obj) {
        this.f5688a = i7;
        this.f5689b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5688a) {
            case 0:
                AppCompatEditText appCompatEditText = ((SearchBarBackgroundView) this.f5689b).f3880q;
                if (appCompatEditText != null) {
                    appCompatEditText.setText((CharSequence) null);
                }
                break;
            case 1:
                COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) this.f5689b;
                COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.f3346f;
                if (cOUILockScreenPwdInputView.f3281c) {
                    cOUILockScreenPwdInputView.getMinInputCount();
                    cOUILockScreenPwdInputLayout.f3346f.getInputCount();
                }
                break;
            default:
                ((x4.j) this.f5689b).dismiss();
                break;
        }
    }
}
