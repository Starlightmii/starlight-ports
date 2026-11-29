package a2;

import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.preference.Preference;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.preference.COUIButtonPreference;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.textfield.TextInputLayout;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.otaui.activity.AgreementActivity;
import com.oplus.otaui.activity.AppointmentActivity;
import com.oplus.otaui.activity.ContributorsListActivity;
import com.oplus.otaui.activity.DescriptionActivity;
import com.oplus.otaui.activity.OpexUpdateActivity;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import com.oplus.otaui.enterprise.ui.LegalActivity;
import com.oplus.otaui.enterprise.ui.VerificationCodeInput;
import com.oplus.otaui.questionnaire.QuestionnaireEntryActivity;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41b;

    public /* synthetic */ a0(Object obj, int i9) {
        this.f40a = i9;
        this.f41b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message messageObtain;
        Message message;
        Message message2;
        Message message3;
        Handler handler;
        switch (this.f40a) {
            case 0:
                COUIInputView cOUIInputView = (COUIInputView) this.f41b;
                cOUIInputView.f3583f.getTextDeleteListener();
                Editable text = cOUIInputView.f3583f.getText();
                text.delete(0, text.length());
                break;
            case 1:
                androidx.appcompat.app.h hVar = (androidx.appcompat.app.h) this.f41b;
                if (view == hVar.f458j && (message3 = hVar.f460l) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view != hVar.f461m || (message2 = hVar.f463o) == null) {
                    messageObtain = (view != hVar.f464p || (message = hVar.f466r) == null) ? null : Message.obtain(message);
                } else {
                    messageObtain = Message.obtain(message2);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                hVar.H.obtainMessage(1, hVar.f452b).sendToTarget();
                break;
            case 2:
                ((Preference) this.f41b).z(view);
                break;
            case 3:
                boolean zA = d1.a.a(view.getContext());
                com.oplus.ota.enterprise.download.b bVar = (com.oplus.ota.enterprise.download.b) this.f41b;
                if (!zA) {
                    float[] fArr = (float[]) bVar.d;
                    float f3 = fArr[0];
                    if (f3 != 0.0f || fArr[1] != 0.0f) {
                        ((ra.a) bVar.c).p(view, Math.round(f3), Math.round(((float[]) bVar.d)[1]));
                    }
                }
                ((ra.a) bVar.c).p(view, view.getWidth() / 2, view.getHeight() / 2);
                break;
            case 4:
                ((com.coui.appcompat.preference.d) this.f41b).f4310z0.dismiss();
                break;
            case 5:
                ((COUIButtonPreference) this.f41b).getClass();
                break;
            case 6:
                MenuItemImpl itemData = ((NavigationBarItemView) view).getItemData();
                NavigationBarMenuView navigationBarMenuView = (NavigationBarMenuView) this.f41b;
                if (!navigationBarMenuView.H.performItemAction(itemData, navigationBarMenuView.G, 0)) {
                    itemData.setChecked(true);
                }
                break;
            case 7:
                com.google.android.material.textfield.e eVar = (com.google.android.material.textfield.e) this.f41b;
                Editable text2 = eVar.f5845a.getEditText().getText();
                if (text2 != null) {
                    text2.clear();
                }
                TextInputLayout textInputLayout = eVar.f5845a;
                o9.e.X(textInputLayout, textInputLayout.f5789k0, textInputLayout.m0);
                break;
            case 8:
                com.google.android.material.textfield.m mVar = (com.google.android.material.textfield.m) this.f41b;
                com.google.android.material.textfield.m.d(mVar, (AutoCompleteTextView) mVar.f5845a.getEditText());
                break;
            case 9:
                com.google.android.material.textfield.q qVar = (com.google.android.material.textfield.q) this.f41b;
                EditText editText = qVar.f5845a.getEditText();
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    if (com.google.android.material.textfield.q.d(qVar)) {
                        editText.setTransformationMethod(null);
                    } else {
                        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        editText.setSelection(selectionEnd);
                    }
                    TextInputLayout textInputLayout2 = qVar.f5845a;
                    o9.e.X(textInputLayout2, textInputLayout2.f5789k0, textInputLayout2.m0);
                    break;
                }
                break;
            case 10:
                qd.f fVarD = qd.f.d();
                AgreementActivity agreementActivity = (AgreementActivity) this.f41b;
                fVarD.i(agreementActivity, agreementActivity.G);
                break;
            case 11:
                ((AppointmentActivity) this.f41b).finish();
                break;
            case 12:
                ((ContributorsListActivity) this.f41b).finish();
                break;
            case 13:
                ((DescriptionActivity) this.f41b).finish();
                break;
            case 14:
                n8.l.c("OpexUpdateActivity", "mToolbar onClick");
                ((OpexUpdateActivity) this.f41b).finish();
                break;
            case 15:
                ((EnterpriseDownloadActivity) this.f41b).finish();
                break;
            case 16:
                ((LegalActivity) this.f41b).finish();
                break;
            case 17:
                VerificationCodeInput verificationCodeInput = (VerificationCodeInput) this.f41b;
                verificationCodeInput.b();
                if (verificationCodeInput.f8292i && (handler = verificationCodeInput.f8289f) != null) {
                    handler.sendEmptyMessage(Const.STEP_CHECK_UPDATE_FAILED);
                    break;
                }
                break;
            case 18:
                ((AppCompatActivity) this.f41b).finish();
                break;
            default:
                QuestionnaireEntryActivity questionnaireEntryActivity = (QuestionnaireEntryActivity) this.f41b;
                questionnaireEntryActivity.finish();
                OplusTrack.getInstance("2002").onCommon(questionnaireEntryActivity.J, "ota_report", "reject_questionnaire", null);
                break;
        }
    }
}
