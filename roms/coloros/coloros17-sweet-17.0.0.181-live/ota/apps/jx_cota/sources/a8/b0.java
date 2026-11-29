package a8;

import android.content.Intent;
import android.os.Message;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.view.menu.MenuItemImpl;
import com.coui.appcompat.edittext.COUIInputView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.textfield.TextInputLayout;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.activity.StatementActivity;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f133b;

    public /* synthetic */ b0(int i7, Object obj) {
        this.f132a = i7;
        this.f133b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        Message messageObtain = null;
        Object obj = this.f133b;
        switch (this.f132a) {
            case 0:
                GuideActivity guideActivity = ((GuideActivity) obj).f5261z;
                int[] iArr = StatementActivity.f5263z;
                guideActivity.startActivity(new Intent(guideActivity, (Class<?>) StatementActivity.class));
                break;
            case 1:
                ((StatementActivity) obj).finish();
                break;
            case 2:
                androidx.appcompat.app.k kVar = (androidx.appcompat.app.k) obj;
                if (view == kVar.f362o && (message3 = kVar.f364q) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == kVar.f366s && (message2 = kVar.f368u) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == kVar.f370w && (message = kVar.f372y) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                kVar.P.obtainMessage(1, kVar.f351b).sendToTarget();
                break;
            case 3:
                com.google.android.material.datepicker.s sVar = (com.google.android.material.datepicker.s) obj;
                int i7 = sVar.f4475f;
                if (i7 == 2) {
                    sVar.l(1);
                } else if (i7 == 1) {
                    sVar.l(2);
                }
                break;
            case 4:
                MenuItemImpl itemData = ((NavigationBarItemView) view).getItemData();
                NavigationBarMenuView navigationBarMenuView = (NavigationBarMenuView) obj;
                if (!navigationBarMenuView.B.performItemAction(itemData, navigationBarMenuView.A, 0)) {
                    itemData.setChecked(true);
                }
                break;
            case 5:
                com.google.android.material.textfield.g gVar = (com.google.android.material.textfield.g) obj;
                Editable text = gVar.f4857a.getEditText().getText();
                if (text != null) {
                    text.clear();
                }
                TextInputLayout textInputLayout = gVar.f4857a;
                com.bumptech.glide.d.q(textInputLayout, textInputLayout.f4773e0, textInputLayout.f4777g0);
                break;
            case 6:
                com.google.android.material.textfield.o oVar = (com.google.android.material.textfield.o) obj;
                com.google.android.material.textfield.o.d(oVar, (AutoCompleteTextView) oVar.f4857a.getEditText());
                break;
            case 7:
                com.google.android.material.textfield.t tVar = (com.google.android.material.textfield.t) obj;
                EditText editText = tVar.f4857a.getEditText();
                if (editText != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    if (com.google.android.material.textfield.t.d(tVar)) {
                        editText.setTransformationMethod(null);
                    } else {
                        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        editText.setSelection(selectionEnd);
                    }
                    TextInputLayout textInputLayout2 = tVar.f4857a;
                    com.bumptech.glide.d.q(textInputLayout2, textInputLayout2.f4773e0, textInputLayout2.f4777g0);
                    break;
                }
                break;
            default:
                COUIInputView cOUIInputView = (COUIInputView) obj;
                cOUIInputView.f3283f.getTextDeleteListener();
                Editable text2 = cOUIInputView.f3283f.getText();
                text2.delete(0, text2.length());
                break;
        }
    }
}
