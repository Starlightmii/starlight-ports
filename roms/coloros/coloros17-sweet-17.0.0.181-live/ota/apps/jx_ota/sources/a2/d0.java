package a2;

import android.widget.CompoundButton;
import androidx.preference.CheckBoxPreference;
import androidx.preference.SwitchPreference;
import androidx.preference.SwitchPreferenceCompat;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.coui.appcompat.preference.COUISwitchPreferenceCompat;
import com.oplus.otaui.enterprise.ui.PackageInfoActivity;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52b;

    public /* synthetic */ d0(Object obj, int i9) {
        this.f51a = i9;
        this.f52b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f51a) {
            case 0:
                COUIInputView cOUIInputView = (COUIInputView) this.f52b;
                if (!z10) {
                    int i9 = cOUIInputView.f3582e;
                    if (i9 == 1 || i9 == 2) {
                        cOUIInputView.f3583f.setInputType(18);
                    } else {
                        cOUIInputView.f3583f.setInputType(129);
                    }
                } else {
                    int i10 = cOUIInputView.f3582e;
                    if (i10 == 1 || i10 == 2) {
                        cOUIInputView.f3583f.setInputType(2);
                    } else {
                        cOUIInputView.f3583f.setInputType(145);
                    }
                }
                break;
            case 1:
                Boolean boolValueOf = Boolean.valueOf(z10);
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) this.f52b;
                if (!checkBoxPreference.f(boolValueOf)) {
                    compoundButton.setChecked(!z10);
                } else {
                    checkBoxPreference.G(z10);
                }
                break;
            case 2:
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                SwitchPreference switchPreference = (SwitchPreference) this.f52b;
                if (!switchPreference.f(boolValueOf2)) {
                    compoundButton.setChecked(!z10);
                } else {
                    switchPreference.G(z10);
                }
                break;
            case 3:
                Boolean boolValueOf3 = Boolean.valueOf(z10);
                SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) this.f52b;
                if (!switchPreferenceCompat.f(boolValueOf3)) {
                    compoundButton.setChecked(!z10);
                } else {
                    switchPreferenceCompat.G(z10);
                }
                break;
            case 4:
                Boolean boolValueOf4 = Boolean.valueOf(z10);
                COUISwitchLoadingPreference cOUISwitchLoadingPreference = (COUISwitchLoadingPreference) this.f52b;
                androidx.preference.m mVar = cOUISwitchLoadingPreference.f1888e;
                if (!(mVar == null ? true : mVar.d(cOUISwitchLoadingPreference, boolValueOf4))) {
                    compoundButton.setChecked(!z10);
                } else {
                    cOUISwitchLoadingPreference.G(z10);
                }
                break;
            case 5:
                COUISwitchPreference cOUISwitchPreference = (COUISwitchPreference) this.f52b;
                if (cOUISwitchPreference.T != z10) {
                    Boolean boolValueOf5 = Boolean.valueOf(z10);
                    androidx.preference.m mVar2 = cOUISwitchPreference.f1888e;
                    if (!(mVar2 == null ? true : mVar2.d(cOUISwitchPreference, boolValueOf5))) {
                        compoundButton.setChecked(!z10);
                    } else {
                        cOUISwitchPreference.G(z10);
                        u4.d.s(compoundButton, cOUISwitchPreference);
                    }
                    break;
                }
                break;
            case 6:
                COUISwitchPreferenceCompat cOUISwitchPreferenceCompat = (COUISwitchPreferenceCompat) this.f52b;
                if (cOUISwitchPreferenceCompat.T != z10) {
                    Boolean boolValueOf6 = Boolean.valueOf(z10);
                    androidx.preference.m mVar3 = cOUISwitchPreferenceCompat.f1888e;
                    if (!(mVar3 == null ? true : mVar3.d(cOUISwitchPreferenceCompat, boolValueOf6))) {
                        compoundButton.setChecked(!z10);
                    } else {
                        cOUISwitchPreferenceCompat.G(z10);
                        u4.d.s(compoundButton, cOUISwitchPreferenceCompat);
                    }
                    break;
                }
                break;
            default:
                ((PackageInfoActivity) this.f52b).M.setEnabled(z10);
                break;
        }
    }
}
