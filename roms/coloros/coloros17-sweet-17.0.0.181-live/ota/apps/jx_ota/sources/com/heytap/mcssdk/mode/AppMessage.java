package com.heytap.mcssdk.mode;

import android.text.TextUtils;
import dc.a;

/* JADX INFO: loaded from: classes.dex */
public class AppMessage extends Message {
    private int mBalanceTime;
    private String mContent;
    private long mEndDate;
    private String mRule;
    private long mStartDate;
    private String mTitle;
    private String mTimeRanges = "08:00-22:00";
    private int mForcedDelivery = 0;
    private int mDistinctBycontent = 0;

    public int getBalanceTime() {
        return this.mBalanceTime;
    }

    public String getContent() {
        return this.mContent;
    }

    public int getDistinctBycontent() {
        return this.mDistinctBycontent;
    }

    public long getEndDate() {
        return this.mEndDate;
    }

    public int getForcedDelivery() {
        return this.mForcedDelivery;
    }

    public String getRule() {
        return this.mRule;
    }

    public long getStartDate() {
        return this.mStartDate;
    }

    public String getTimeRanges() {
        return this.mTimeRanges;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // com.heytap.mcssdk.mode.Message
    public int getType() {
        return Message.MESSAGE_APP;
    }

    public void setBalanceTime(int i9) {
        this.mBalanceTime = i9;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setDistinctBycontent(int i9) {
        this.mDistinctBycontent = i9;
    }

    public void setEndDate(long j2) {
        this.mEndDate = j2;
    }

    public void setForcedDelivery(int i9) {
        this.mForcedDelivery = i9;
    }

    public void setRule(String str) {
        this.mRule = str;
    }

    public void setStartDate(long j2) {
        this.mStartDate = j2;
    }

    public void setTimeRanges(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mTimeRanges = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AppMessage{mTitle='");
        sb2.append(this.mTitle);
        sb2.append("', mContent='");
        sb2.append(this.mContent);
        sb2.append("', mStartDate=");
        sb2.append(this.mStartDate);
        sb2.append(", mEndDate=");
        sb2.append(this.mEndDate);
        sb2.append(", mBalanceTime=");
        sb2.append(this.mBalanceTime);
        sb2.append(", mTimeRanges='");
        sb2.append(this.mTimeRanges);
        sb2.append("', mRule='");
        sb2.append(this.mRule);
        sb2.append("', mForcedDelivery=");
        sb2.append(this.mForcedDelivery);
        sb2.append(", mDistinctBycontent=");
        return a.g(sb2, this.mDistinctBycontent, '}');
    }
}
