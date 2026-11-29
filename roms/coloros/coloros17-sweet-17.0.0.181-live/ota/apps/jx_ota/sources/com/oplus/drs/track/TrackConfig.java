package com.oplus.drs.track;

import android.text.TextUtils;
import com.heytap.mcssdk.mode.CommandMessage;
import java.util.Arrays;
import kb.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/oplus/drs/track/TrackConfig;", "", "Lcom/oplus/drs/track/TrackConfig$Builder;", "builder", "<init>", "(Lcom/oplus/drs/track/TrackConfig$Builder;)V", "Lorg/json/JSONObject;", "customHead", "Lorg/json/JSONObject;", "getCustomHead", "()Lorg/json/JSONObject;", "", "channel", "Ljava/lang/String;", "getChannel", "()Ljava/lang/String;", "Lkotlin/Pair;", "keyAndSecret", "Lkotlin/Pair;", "getKeyAndSecret", "()Lkotlin/Pair;", "", "maxCacheSize", "J", "getMaxCacheSize", "()J", "Companion", "Builder", "kb/c", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackConfig {
    public static final long CACHE_SIZE_MAX = 536870912;
    public static final long CACHE_SIZE_MIN = 16777216;
    public static final c Companion = new c();
    private final String channel;
    private final JSONObject customHead;
    private final Pair<String, String> keyAndSecret;
    private final long maxCacheSize;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/drs/track/TrackConfig$Builder;", "", "", CommandMessage.APP_KEY, CommandMessage.APP_SECRET, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "customHead", "setCustomHead", "(Lorg/json/JSONObject;)Lcom/oplus/drs/track/TrackConfig$Builder;", "channel", "setChannel", "(Ljava/lang/String;)Lcom/oplus/drs/track/TrackConfig$Builder;", "", "maxCacheSize", "setMaxCacheSize", "(J)Lcom/oplus/drs/track/TrackConfig$Builder;", "Lcom/oplus/drs/track/TrackConfig;", "build", "()Lcom/oplus/drs/track/TrackConfig;", "a", "Lorg/json/JSONObject;", "getCustomHead$obus_sdk_release", "()Lorg/json/JSONObject;", "setCustomHead$obus_sdk_release", "(Lorg/json/JSONObject;)V", "b", "Ljava/lang/String;", "getChannel$obus_sdk_release", "()Ljava/lang/String;", "setChannel$obus_sdk_release", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "c", "Lkotlin/Pair;", "getKeyAndSecret$obus_sdk_release", "()Lkotlin/Pair;", "setKeyAndSecret$obus_sdk_release", "(Lkotlin/Pair;)V", "keyAndSecret", "d", "J", "getMaxCacheSize$obus_sdk_release", "()J", "setMaxCacheSize$obus_sdk_release", "(J)V", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public JSONObject customHead;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public String channel;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public Pair keyAndSecret;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public long maxCacheSize;

        public Builder(String appKey, String appSecret) {
            j.g(appKey, "appKey");
            j.g(appSecret, "appSecret");
            this.customHead = new JSONObject();
            this.channel = "";
            this.keyAndSecret = new Pair("", "");
            this.maxCacheSize = 33554432L;
            if (TextUtils.isEmpty(appKey)) {
                throw new IllegalArgumentException(String.format("%s can't be empty", Arrays.copyOf(new Object[]{CommandMessage.APP_KEY}, 1)));
            }
            if (TextUtils.isEmpty(appSecret)) {
                throw new IllegalArgumentException(String.format("%s can't be empty", Arrays.copyOf(new Object[]{CommandMessage.APP_SECRET}, 1)));
            }
            this.keyAndSecret = new Pair(appKey, appSecret);
        }

        public final TrackConfig build() {
            return new TrackConfig(this, null);
        }

        /* JADX INFO: renamed from: getChannel$obus_sdk_release, reason: from getter */
        public final String getChannel() {
            return this.channel;
        }

        /* JADX INFO: renamed from: getCustomHead$obus_sdk_release, reason: from getter */
        public final JSONObject getCustomHead() {
            return this.customHead;
        }

        public final Pair<String, String> getKeyAndSecret$obus_sdk_release() {
            return this.keyAndSecret;
        }

        /* JADX INFO: renamed from: getMaxCacheSize$obus_sdk_release, reason: from getter */
        public final long getMaxCacheSize() {
            return this.maxCacheSize;
        }

        public final Builder setChannel(String channel) {
            j.g(channel, "channel");
            this.channel = channel;
            return this;
        }

        public final void setChannel$obus_sdk_release(String str) {
            j.g(str, "<set-?>");
            this.channel = str;
        }

        public final Builder setCustomHead(JSONObject customHead) {
            j.g(customHead, "customHead");
            this.customHead = customHead;
            return this;
        }

        public final void setCustomHead$obus_sdk_release(JSONObject jSONObject) {
            j.g(jSONObject, "<set-?>");
            this.customHead = jSONObject;
        }

        public final void setKeyAndSecret$obus_sdk_release(Pair<String, String> pair) {
            j.g(pair, "<set-?>");
            this.keyAndSecret = pair;
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0007 A[PHI: r0
          0x0007: PHI (r0v2 long) = (r0v0 long), (r0v1 long) binds: [B:3:0x0005, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        public final Builder setMaxCacheSize(long maxCacheSize) {
            long j2 = 16777216;
            if (maxCacheSize < 16777216) {
                maxCacheSize = j2;
            } else {
                j2 = 536870912;
                if (maxCacheSize > 536870912) {
                    maxCacheSize = j2;
                }
            }
            this.maxCacheSize = maxCacheSize;
            return this;
        }

        public final void setMaxCacheSize$obus_sdk_release(long j2) {
            this.maxCacheSize = j2;
        }
    }

    public /* synthetic */ TrackConfig(Builder builder, f fVar) {
        this(builder);
    }

    public final String getChannel() {
        return this.channel;
    }

    public final JSONObject getCustomHead() {
        return this.customHead;
    }

    public final Pair<String, String> getKeyAndSecret() {
        return this.keyAndSecret;
    }

    public final long getMaxCacheSize() {
        return this.maxCacheSize;
    }

    private TrackConfig(Builder builder) {
        this.customHead = builder.getCustomHead();
        this.channel = builder.getChannel();
        this.keyAndSecret = builder.getKeyAndSecret$obus_sdk_release();
        this.maxCacheSize = builder.getMaxCacheSize();
    }
}
