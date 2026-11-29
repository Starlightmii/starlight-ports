package com.heytap.mcssdk.mode;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class SubscribeResult {
    private String mContent;
    private String mSubscribeId;

    public String getContent() {
        return this.mContent;
    }

    public String getSubscribeId() {
        return this.mSubscribeId;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setSubscribeId(String str) {
        this.mSubscribeId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SubscribeResult{mSubscribeId='");
        sb2.append(this.mSubscribeId);
        sb2.append("', mContent='");
        return e.p(sb2, this.mContent, "'}");
    }
}
