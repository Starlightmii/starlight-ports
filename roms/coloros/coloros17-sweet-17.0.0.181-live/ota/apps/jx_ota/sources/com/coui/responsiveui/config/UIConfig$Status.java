package com.coui.responsiveui.config;

/* JADX INFO: loaded from: classes.dex */
public enum UIConfig$Status {
    FOLD("fd"),
    UNFOLDING("fding"),
    UNFOLD("ufd"),
    UNKNOWN("unknown");

    private String mName;

    UIConfig$Status(String str) {
        this.mName = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mName;
    }
}
