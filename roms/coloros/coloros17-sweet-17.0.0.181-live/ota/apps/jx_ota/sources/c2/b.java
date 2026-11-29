package c2;

import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.poplist.m;
import com.coui.appcompat.searchview.SearchBarBackgroundView;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.otaui.activity.ContributorsListActivity;
import kd.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2710b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f2709a = i9;
        this.f2710b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2710b;
        switch (this.f2709a) {
            case 0:
                COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) obj;
                COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.f3746f;
                if (cOUILockScreenPwdInputView.c) {
                    cOUILockScreenPwdInputView.getMinInputCount();
                    cOUILockScreenPwdInputLayout.f3746f.getInputCount();
                }
                break;
            case 1:
                ((m) obj).dismiss();
                break;
            case 2:
                int i9 = ContributorsListActivity.V;
                ((ContributorsListActivity) obj).finish();
                break;
            case 3:
                ((ContainerView) obj).feedbacka(view);
                break;
            case 4:
                ((o) obj).i().finish();
                break;
            default:
                AppCompatEditText appCompatEditText = ((SearchBarBackgroundView) obj).f4688v;
                if (appCompatEditText != null) {
                    appCompatEditText.setText((CharSequence) null);
                }
                break;
        }
    }
}
