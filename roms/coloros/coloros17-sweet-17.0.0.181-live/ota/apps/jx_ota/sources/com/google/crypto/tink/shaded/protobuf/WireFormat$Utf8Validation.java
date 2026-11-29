package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
enum WireFormat$Utf8Validation {
    LOOSE { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation.1
        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation
        public Object readString(r rVar) throws IOException {
            return rVar.v();
        }
    },
    STRICT { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation.2
        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation
        public Object readString(r rVar) throws IOException {
            return rVar.w();
        }
    },
    LAZY { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation.3
        @Override // com.google.crypto.tink.shaded.protobuf.WireFormat$Utf8Validation
        public Object readString(r rVar) throws IOException {
            return rVar.j();
        }
    };

    WireFormat$Utf8Validation(a2 a2Var) {
    }

    public abstract Object readString(r rVar) throws IOException;
}
