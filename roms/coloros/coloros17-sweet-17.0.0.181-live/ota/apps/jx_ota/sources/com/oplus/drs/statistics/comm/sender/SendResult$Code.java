package com.oplus.drs.statistics.comm.sender;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SendResult$Code {
    public static final SendResult$Code FLOW_CONTROLLED;
    public static final SendResult$Code INTERNAL_ERROR;
    public static final SendResult$Code OK;
    public static final SendResult$Code PROVIDER_VERSION_TOO_LOW;
    public static final SendResult$Code TRANSPORT_ERROR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SendResult$Code[] f7764a;

    static {
        SendResult$Code sendResult$Code = new SendResult$Code("OK", 0);
        OK = sendResult$Code;
        SendResult$Code sendResult$Code2 = new SendResult$Code("FLOW_CONTROLLED", 1);
        FLOW_CONTROLLED = sendResult$Code2;
        SendResult$Code sendResult$Code3 = new SendResult$Code("TRANSPORT_ERROR", 2);
        TRANSPORT_ERROR = sendResult$Code3;
        SendResult$Code sendResult$Code4 = new SendResult$Code("PROVIDER_VERSION_TOO_LOW", 3);
        PROVIDER_VERSION_TOO_LOW = sendResult$Code4;
        SendResult$Code sendResult$Code5 = new SendResult$Code("INTERNAL_ERROR", 4);
        INTERNAL_ERROR = sendResult$Code5;
        f7764a = new SendResult$Code[]{sendResult$Code, sendResult$Code2, sendResult$Code3, sendResult$Code4, sendResult$Code5};
    }

    public static SendResult$Code valueOf(String str) {
        return (SendResult$Code) Enum.valueOf(SendResult$Code.class, str);
    }

    public static SendResult$Code[] values() {
        return (SendResult$Code[]) f7764a.clone();
    }
}
