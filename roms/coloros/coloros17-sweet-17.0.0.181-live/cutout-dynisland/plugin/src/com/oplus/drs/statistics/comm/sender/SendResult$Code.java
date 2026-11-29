package com.oplus.drs.statistics.comm.sender;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SendResult$Code {
    public static final SendResult$Code b;
    public static final SendResult$Code c;
    public static final SendResult$Code d;
    public static final SendResult$Code e;
    public static final /* synthetic */ SendResult$Code[] f;

    static {
        SendResult$Code sendResult$Code = new SendResult$Code("OK", 0);
        b = sendResult$Code;
        SendResult$Code sendResult$Code2 = new SendResult$Code("FLOW_CONTROLLED", 1);
        c = sendResult$Code2;
        SendResult$Code sendResult$Code3 = new SendResult$Code("TRANSPORT_ERROR", 2);
        d = sendResult$Code3;
        SendResult$Code sendResult$Code4 = new SendResult$Code("PROVIDER_VERSION_TOO_LOW", 3);
        SendResult$Code sendResult$Code5 = new SendResult$Code("INTERNAL_ERROR", 4);
        e = sendResult$Code5;
        f = new SendResult$Code[]{sendResult$Code, sendResult$Code2, sendResult$Code3, sendResult$Code4, sendResult$Code5};
    }

    public static SendResult$Code valueOf(String str) {
        return (SendResult$Code) Enum.valueOf(SendResult$Code.class, str);
    }

    public static SendResult$Code[] values() {
        return (SendResult$Code[]) f.clone();
    }
}
