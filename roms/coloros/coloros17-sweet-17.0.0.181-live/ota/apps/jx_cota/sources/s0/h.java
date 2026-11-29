package s0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.widget.g3;

/* JADX INFO: loaded from: classes.dex */
public final class h implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f8764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g3 f8765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8766c = true;

    public h(EditText editText) {
        this.f8764a = editText;
    }

    public static void a(EditText editText, int i7) {
        int length;
        if (i7 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
            if (editableText == null) {
                length = 0;
            } else {
                iVarA.getClass();
                length = editableText.length();
            }
            iVarA.e(editableText, 0, length);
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
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) throws Throwable {
        EditText editText = this.f8764a;
        if (editText.isInEditMode() || !this.f8766c || androidx.emoji2.text.i.f1383k == null || i10 > i11 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iB = androidx.emoji2.text.i.a().b();
        if (iB != 0) {
            if (iB == 1) {
                androidx.emoji2.text.i.a().e((Spannable) charSequence, i7, i11 + i7);
                return;
            } else if (iB != 3) {
                return;
            }
        }
        androidx.emoji2.text.i iVarA = androidx.emoji2.text.i.a();
        if (this.f8765b == null) {
            this.f8765b = new g3(editText);
        }
        iVarA.f(this.f8765b);
    }
}
