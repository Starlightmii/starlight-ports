package com.platform.usercenter.account.ams;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.platform.usercenter.common.util.AcLogUtil;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AcOpenAccountConfig extends AcAccountConfig {
    private String brand;
    private String country;

    @Keep
    public enum Brand {
        BRAND_OPPO("oppo"),
        BRAND_REALME("realme"),
        BRAND_ONEPLUS("oneplus"),
        BRAND_HEYTAP("heytap"),
        BRAND_OTHER("other");

        private final String mBrand;

        Brand(String str) {
            this.mBrand = str;
        }

        public String getName() {
            return this.mBrand;
        }
    }

    @Keep
    public static class Builder {
        String appId;
        String appKey;
        long timeout = AcAccountConfig.DEFAULT_REQ_TIMEOUT;
        String openId = "";
        String country = "CN";
        String brand = Brand.BRAND_HEYTAP.getName();
        boolean isHost = false;

        public AcOpenAccountConfig create() {
            if (TextUtils.isEmpty(this.appId) || TextUtils.isEmpty(this.appKey) || TextUtils.isEmpty(this.brand) || TextUtils.isEmpty(this.country)) {
                return null;
            }
            return new AcOpenAccountConfig(this.timeout, this.appId, this.appKey, this.country, this.brand, this.isHost);
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setAppKey(String str) {
            this.appKey = str;
            return this;
        }

        public Builder setBrand(Brand brand) {
            this.brand = brand.getName();
            return this;
        }

        public Builder setCountry(String str) {
            this.country = str;
            return this;
        }

        public Builder setIsHost(boolean z10) {
            this.isHost = z10;
            AcLogUtil.i(AcAccountConfig.TAG, "setIsHost " + z10);
            return this;
        }

        public Builder setTimeout(long j2) {
            if (j2 < 0) {
                return this;
            }
            this.timeout = j2;
            return this;
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public String getCountry() {
        return this.country;
    }

    private AcOpenAccountConfig(long j2, String str, String str2, String str3, String str4, boolean z10) {
        super(j2, str, str2, false, z10);
        this.country = str3;
        this.brand = str4;
    }
}
