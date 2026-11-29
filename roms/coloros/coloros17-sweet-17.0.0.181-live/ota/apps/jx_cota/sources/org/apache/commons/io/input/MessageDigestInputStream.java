package org.apache.commons.io.input;

import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Objects;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class MessageDigestInputStream extends ObservableInputStream {
    private final MessageDigest messageDigest;

    public static class Builder extends AbstractStreamBuilder<MessageDigestInputStream, Builder> {
        private MessageDigest messageDigest;

        public Builder setMessageDigest(MessageDigest messageDigest) {
            this.messageDigest = messageDigest;
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public MessageDigestInputStream get() {
            return new MessageDigestInputStream(getInputStream(), this.messageDigest);
        }

        public Builder setMessageDigest(String str) {
            this.messageDigest = MessageDigest.getInstance(str);
            return this;
        }
    }

    public static class MessageDigestMaintainingObserver extends ObservableInputStream.Observer {
        private final MessageDigest messageDigest;

        public MessageDigestMaintainingObserver(MessageDigest messageDigest) {
            Objects.requireNonNull(messageDigest, "messageDigest");
            this.messageDigest = messageDigest;
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        public void data(byte[] bArr, int i7, int i10) {
            this.messageDigest.update(bArr, i7, i10);
        }

        @Override // org.apache.commons.io.input.ObservableInputStream.Observer
        public void data(int i7) {
            this.messageDigest.update((byte) i7);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public MessageDigest getMessageDigest() {
        return this.messageDigest;
    }

    private MessageDigestInputStream(InputStream inputStream, MessageDigest messageDigest) {
        super(inputStream, new MessageDigestMaintainingObserver(messageDigest));
        this.messageDigest = messageDigest;
    }
}
