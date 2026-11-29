package com.heytap.mcssdk.mode;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class SptDataMessage extends Message {
    private String mAppID;
    private String mContent;
    private String mDescription;
    private String mGlobalID;

    public String getAppID() {
        return this.mAppID;
    }

    public String getContent() {
        return this.mContent;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getGlobalID() {
        return this.mGlobalID;
    }

    @Override // com.heytap.mcssdk.mode.Message
    public int getType() {
        return Message.MESSAGE_SPT_DATA;
    }

    public void setAppID(String str) {
        this.mAppID = str;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setGlobalID(String str) {
        this.mGlobalID = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SptDataMessage{mGlobalID='");
        sb2.append(this.mGlobalID);
        sb2.append("', mContent='");
        sb2.append(this.mContent);
        sb2.append("', mDescription='");
        sb2.append(this.mDescription);
        sb2.append("', mAppID='");
        return e.p(sb2, this.mAppID, "'}");
    }
}
