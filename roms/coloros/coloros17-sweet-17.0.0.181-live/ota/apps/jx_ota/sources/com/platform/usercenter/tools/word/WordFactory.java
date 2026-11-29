package com.platform.usercenter.tools.word;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public class WordFactory implements IWordFactory {
    private static final int DEFAULT_VALUE = -1;
    private static WordFactory INSTANCE;
    private final SparseIntArray mWordSpa = new SparseIntArray();

    private WordFactory() {
    }

    public static WordFactory getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new WordFactory();
        }
        return INSTANCE;
    }

    @Override // com.platform.usercenter.tools.word.IWordFactory
    public IWordFactory addWord(int i9, int i10) {
        this.mWordSpa.append(i9, i10);
        return this;
    }

    @Override // com.platform.usercenter.tools.word.IWordFactory
    public int getResId(int i9) {
        return this.mWordSpa.get(i9, -1);
    }

    @Override // com.platform.usercenter.tools.word.IWordFactory
    public String getResString(Context context, int i9, String str) {
        int i10 = this.mWordSpa.get(i9, -1);
        if (i10 != -1) {
            return context.getString(i10) + "[" + i9 + "]";
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str + "[" + i9 + "]";
    }
}
