package com.oplus.utrace.hlog;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public enum UploadFlag {
    NEED_PROXY(1),
    CAN_UPLOAD(2),
    NO_UPLOAD(3);

    public static final Companion Companion = new Companion(null);
    private final int value;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UploadFlag from(int i) {
            for (UploadFlag uploadFlag : UploadFlag.values()) {
                if (uploadFlag.getValue() == i) {
                    return uploadFlag;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    UploadFlag(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
