package com.oplus.systemui.plugins.r8;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class C9 extends InputConnectionWrapper {
    public final EditText a;
    public final C0730z8 b;

    public C9(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        C0730z8 c0730z8 = new C0730z8(4);
        super(inputConnection, false);
        this.a = editText;
        this.b = c0730z8;
        if (C0675x9.j != null) {
            C0675x9 c0675x9A = C0675x9.a();
            if (c0675x9A.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C0563t9 c0563t9 = c0675x9A.e;
            c0563t9.getClass();
            Bundle bundle = editorInfo.extras;
            Cg cg = (Cg) c0563t9.c.a;
            int iA = cg.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) cg.e).getInt(iA + cg.b) : 0);
            Bundle bundle2 = editorInfo.extras;
            c0563t9.a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return C0730z8.q(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return C0730z8.q(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
