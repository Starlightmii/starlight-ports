package com.heytap.msp.okipc;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class Header {
    public final String name;
    public final String value;

    public Header(String str, String str2) {
        this.name = str;
        this.value = str2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[name:");
        sb2.append(this.name);
        sb2.append(", value:");
        return e.p(sb2, this.value, "]");
    }
}
