package com.oplus.drs.statistics;

/* JADX INFO: loaded from: classes.dex */
public class OTrackConfig {
    public static final OTrackConfig DUMMY;
    public static final int ENV_DEBUG = 1;
    public static final int ENV_RELEASE = 0;
    public static final int HEADER_FLAG_GUID = 4;
    public static final int HEADER_FLAG_IMEI = 1;
    public static final int HEADER_FLAG_PCBA = 2;
    public int a;
    public int b;
    public String c;
    public String d;
    public String e;
    public int f;

    public static class Builder {
        public int b;
        public String c;
        public String d;
        public String e;
        public int a = 0;
        public int f = 10;

        public OTrackConfig build() {
            OTrackConfig oTrackConfig = new OTrackConfig();
            oTrackConfig.a = this.a;
            oTrackConfig.c = this.c;
            oTrackConfig.d = this.d;
            oTrackConfig.e = this.e;
            oTrackConfig.b = this.b;
            oTrackConfig.f = this.f;
            return oTrackConfig;
        }

        public Builder enableGuidHeader() {
            this.b |= 4;
            return this;
        }

        public Builder enableImeiHeader() {
            this.b |= 1;
            return this;
        }

        public Builder enablePcbaHeader() {
            this.b |= 2;
            return this;
        }

        public Builder setAppName(String str) {
            this.e = str;
            return this;
        }

        public Builder setEnv(int i) {
            this.a = i;
            return this;
        }

        public Builder setIpcIdleUnbindMinutes(int i) {
            if (i < 1) {
                i = 1;
            }
            this.f = i;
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
        oTrackConfig.e = "";
        oTrackConfig.f = 10;
        DUMMY = oTrackConfig;
    }

    public String getAppName() {
        return this.e;
    }

    public int getEnv() {
        return this.a;
    }

    public int getHeaderFlag() {
        return this.b;
    }

    public int getIpcIdleUnbindMinutes() {
        return this.f;
    }

    public String getPackageName() {
        return this.c;
    }

    public String getVersionName() {
        return this.d;
    }

    public void setAppName(String str) {
        this.e = str;
    }

    public void setPackageName(String str) {
        this.c = str;
    }

    public void setVersionName(String str) {
        this.d = str;
    }
}
