package com.platform.usercenter.tools.word;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class WordManager {
    private static WordManager INSTANCE;

    private WordManager() {
    }

    public static WordManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new WordManager();
        }
        return INSTANCE;
    }

    public IWordFactory addWord(int i9, int i10) {
        return WordFactory.getInstance().addWord(i9, i10);
    }

    public int getResId(int i9) {
        return WordFactory.getInstance().getResId(i9);
    }

    public String getString(Context context, int i9, String str) {
        return WordFactory.getInstance().getResString(context, i9, str);
    }
}
