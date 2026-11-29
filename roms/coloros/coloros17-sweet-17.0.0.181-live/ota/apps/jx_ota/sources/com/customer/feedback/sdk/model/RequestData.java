package com.customer.feedback.sdk.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData;", "", "()V", "Brand", "Companion", "Contact", "Feedback", "Log", "Model", "OpenId", "Os", "Statistics", "Lcom/customer/feedback/sdk/model/RequestData$Brand;", "Lcom/customer/feedback/sdk/model/RequestData$Contact;", "Lcom/customer/feedback/sdk/model/RequestData$Feedback;", "Lcom/customer/feedback/sdk/model/RequestData$Log;", "Lcom/customer/feedback/sdk/model/RequestData$Model;", "Lcom/customer/feedback/sdk/model/RequestData$OpenId;", "Lcom/customer/feedback/sdk/model/RequestData$Os;", "Lcom/customer/feedback/sdk/model/RequestData$Statistics;", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class RequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TYPE_BRAND = "brand";
    public static final String TYPE_CONTACT = "contact";
    public static final String TYPE_FEEDBACK = "feedback";
    public static final String TYPE_LOG = "log";
    public static final String TYPE_MODEL = "model";
    public static final String TYPE_OPEN_ID = "openId";
    public static final String TYPE_OS = "os";
    public static final String TYPE_STATISTICS = "statistics";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Brand;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Brand extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Brand(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Companion;", "", "()V", "TYPE_BRAND", "", "TYPE_CONTACT", "TYPE_FEEDBACK", "TYPE_LOG", "TYPE_MODEL", "TYPE_OPEN_ID", "TYPE_OS", "TYPE_STATISTICS", "fromString", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "content", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final RequestData fromString(String des, String content) {
            j.g(des, "des");
            j.g(content, "content");
            switch (des.hashCode()) {
                case -1010580219:
                    if (des.equals(RequestData.TYPE_OPEN_ID)) {
                        return new OpenId(des, content);
                    }
                    return null;
                case -191501435:
                    if (des.equals(RequestData.TYPE_FEEDBACK)) {
                        return new Feedback(des, content);
                    }
                    return null;
                case -94588637:
                    if (des.equals(RequestData.TYPE_STATISTICS)) {
                        return new Statistics(des, content);
                    }
                    return null;
                case 3556:
                    if (des.equals(RequestData.TYPE_OS)) {
                        return new Os(des, content);
                    }
                    return null;
                case 107332:
                    if (des.equals(RequestData.TYPE_LOG)) {
                        return new Log(des, content);
                    }
                    return null;
                case 93997959:
                    if (des.equals(RequestData.TYPE_BRAND)) {
                        return new Brand(des, content);
                    }
                    return null;
                case 104069929:
                    if (des.equals("model")) {
                        return new Model(des, content);
                    }
                    return null;
                case 951526432:
                    if (des.equals(RequestData.TYPE_CONTACT)) {
                        return new Contact(des, content);
                    }
                    return null;
                default:
                    return null;
            }
        }

        public /* synthetic */ Companion(f fVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Contact;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Contact extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Contact(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Feedback;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Feedback extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Feedback(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Log;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Log extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Log(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Model;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Model extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Model(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$OpenId;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class OpenId extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenId(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Os;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Os extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Os(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Statistics;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Statistics extends RequestData {
        private final String content;
        private final String des;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Statistics(String des, String content) {
            super(null);
            j.g(des, "des");
            j.g(content, "content");
            this.des = des;
            this.content = content;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    private RequestData() {
    }

    public /* synthetic */ RequestData(f fVar) {
        this();
    }
}
