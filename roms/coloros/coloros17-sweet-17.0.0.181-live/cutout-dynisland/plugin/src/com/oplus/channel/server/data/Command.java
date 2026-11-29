package com.oplus.channel.server.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Command {
    public static final Companion Companion = new Companion(null);
    public static final int DATA_ITEM_END = 100;
    public static final int DATA_TYPE_BYTE_ARRAY = 3;
    public static final int DATA_TYPE_INT = 1;
    public static final int DATA_TYPE_STRING = 2;
    public static final int DATA_VERSION_OF_TYPE = 1;
    private final Object businessTag;
    private final String callbackId;
    private final int methodType;
    private final byte[] params;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Method {
        public static final Method INSTANCE = new Method();
        public static final int OBSERVE = 2;
        public static final int REPLACE_OBSERVE = 3;
        public static final int REQUEST = 0;
        public static final int REQUEST_ONCE = 1;
        public static final int STOP_OBSERVE = 4;

        private Method() {
        }
    }

    public Command(int i, String callbackId, byte[] bArr, Object obj) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        this.methodType = i;
        this.callbackId = callbackId;
        this.params = bArr;
        this.businessTag = obj;
    }

    public final Object getBusinessTag() {
        return this.businessTag;
    }

    public final String getCallbackId() {
        return this.callbackId;
    }

    public final int getMethodType() {
        return this.methodType;
    }

    public final byte[] getParams() {
        return this.params;
    }

    public String toString() {
        return "Command(methodType=" + this.methodType + ", callbackId=" + this.callbackId + ", businessTag = " + this.businessTag + ')';
    }

    public /* synthetic */ Command(int i, String str, byte[] bArr, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : bArr, (i2 & 8) != 0 ? null : obj);
    }
}
