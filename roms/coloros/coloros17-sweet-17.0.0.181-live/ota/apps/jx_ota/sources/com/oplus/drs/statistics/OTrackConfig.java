package com.oplus.drs.statistics;

/* JADX INFO: loaded from: classes.dex */
public class OTrackConfig {
    public static final OTrackConfig DUMMY;
    public static final int ENV_DEBUG = 1;
    public static final int ENV_RELEASE = 0;
    public static final int HEADER_FLAG_GUID = 4;
    public static final int HEADER_FLAG_IMEI = 1;
    public static final int HEADER_FLAG_PCBA = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7742b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7744f;

    public static class Builder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7746b;
        public String c;
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f7747e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7745a = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f7748f = 10;

        public OTrackConfig build() {
            OTrackConfig oTrackConfig = new OTrackConfig();
            oTrackConfig.f7741a = this.f7745a;
            oTrackConfig.c = this.c;
            oTrackConfig.d = this.d;
            oTrackConfig.f7743e = this.f7747e;
            oTrackConfig.f7742b = this.f7746b;
            oTrackConfig.f7744f = this.f7748f;
            return oTrackConfig;
        }

        public Builder enableGuidHeader() {
            this.f7746b |= 4;
            return this;
        }

        public Builder enableImeiHeader() {
            this.f7746b |= 1;
            return this;
        }

        public Builder enablePcbaHeader() {
            this.f7746b |= 2;
            return this;
        }

        public Builder setAppName(String str) {
            this.f7747e = str;
            return this;
        }

        public Builder setEnv(int i9) {
            this.f7745a = i9;
            return this;
        }

        public Builder setIpcIdleUnbindMinutes(int i9) {
            if (i9 < 1) {
                i9 = 1;
            }
            this.f7748f = i9;
            return this;
        }

        public Builder setPackageName(String str) {
            this.c = str;
            return this;
        }

        public Builder setVersionName(String str) {
            this.d = str;
            return this;
        }
    }

    static {
        OTrackConfig oTrackConfig = new OTrackConfig();
        oTrackConfig.c = "";
        oTrackConfig.d = "";
        oTrackConfig.f7743e = "";
        oTrackConfig.f7744f = 10;
        DUMMY = oTrackConfig;
    }

    public String getAppName() {
        return this.f7743e;
    }

    public int getEnv() {
        return this.f7741a;
    }

    public int getHeaderFlag() {
        return this.f7742b;
    }

    public int getIpcIdleUnbindMinutes() {
        return this.f7744f;
    }

    public String getPackageName() {
        return this.c;
    }

    public String getVersionName() {
        return this.d;
    }

    public void setAppName(String str) {
        this.f7743e = str;
    }

    public void setPackageName(String str) {
        this.c = str;
    }

    public void setVersionName(String str) {
        this.d = str;
    }
}
