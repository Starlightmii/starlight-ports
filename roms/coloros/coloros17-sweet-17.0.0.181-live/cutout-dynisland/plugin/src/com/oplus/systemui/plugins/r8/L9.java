package com.oplus.systemui.plugins.r8;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class L9 implements TextWatcher {
    public final EditText b;
    public K9 c;
    public boolean d = true;

    public L9(EditText editText) {
        this.b = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0675x9 c0675x9A = C0675x9.a();
            if (editableText == null) {
                length = 0;
            } else {
                c0675x9A.getClass();
                length = editableText.length();
            }
            c0675x9A.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.b;
        if (editText.isInEditMode() || !this.d || C0675x9.j == null || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iB = C0675x9.a().b();
        if (iB != 0) {
            if (iB == 1) {
                C0675x9.a().e((Spannable) charSequence, i, i3 + i);
                return;
            } else if (iB != 3) {
                return;
            }
        }
        C0675x9 c0675x9A = C0675x9.a();
        if (this.c == null) {
            this.c = new K9(editText);
        }
        c0675x9A.f(this.c);
    }
}
