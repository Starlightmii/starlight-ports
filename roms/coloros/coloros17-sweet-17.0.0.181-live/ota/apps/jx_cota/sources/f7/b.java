package f7;

import com.heytap.mcssdk.constant.MessageConstant;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f5691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f5692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f5693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f5694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f5695p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5696q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5697r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f5698s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f5699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f5700u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5701v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f5702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f5703x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f5704y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f5705z;

    @Override // f7.a
    public final int getType() {
        return MessageConstant.MessageType.MESSAGE_DATA;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataMessage{mMessageID='");
        sb.append(this.f5690k);
        sb.append("'mMessageType='");
        sb.append(this.f5701v);
        sb.append("'mAppPackage='");
        sb.append(this.f5691l);
        sb.append("', mTaskID='");
        sb.append(this.f5692m);
        sb.append("'mTitle='");
        sb.append(this.f5693n);
        sb.append("'mNotifyID='");
        sb.append(this.f5696q);
        sb.append("', mContent='");
        sb.append(this.f5694o);
        sb.append("', mGlobalId='");
        sb.append(this.E);
        sb.append("', mBalanceTime='");
        sb.append(this.f5702w);
        sb.append("', mStartDate='");
        sb.append(this.f5703x);
        sb.append("', mEndDate='");
        sb.append(this.f5704y);
        sb.append("', mTimeRanges='");
        sb.append(this.f5705z);
        sb.append("', mRule='");
        sb.append(this.A);
        sb.append("', mForcedDelivery='");
        sb.append(this.B);
        sb.append("', mDistinctContent='");
        sb.append(this.C);
        sb.append("', mAppId='");
        return a0.c.q(sb, this.D, "'}");
    }
}
