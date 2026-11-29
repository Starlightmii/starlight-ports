package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ArrayAdapter f1866e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Spinner f1867f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f1868g0;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R$attr.dropdownPreferenceStyle);
        this.f1868g0 = new b(this, 0);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_dropdown_item);
        this.f1866e0 = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.Z;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void n() {
        super.n();
        ArrayAdapter arrayAdapter = this.f1866e0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        int length;
        CharSequence[] charSequenceArr;
        Spinner spinner = (Spinner) c0Var.itemView.findViewById(R$id.spinner);
        this.f1867f0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f1866e0);
        this.f1867f0.setOnItemSelectedListener(this.f1868g0);
        Spinner spinner2 = this.f1867f0;
        String str = this.f1873b0;
        if (str == null || (charSequenceArr = this.f1872a0) == null) {
            length = -1;
        } else {
            length = charSequenceArr.length - 1;
            while (length >= 0) {
                if (!charSequenceArr[length].equals(str)) {
                    length--;
                }
            }
            length = -1;
        }
        spinner2.setSelection(length);
        super.r(c0Var);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public final void s() {
        this.f1867f0.performClick();
    }
}
