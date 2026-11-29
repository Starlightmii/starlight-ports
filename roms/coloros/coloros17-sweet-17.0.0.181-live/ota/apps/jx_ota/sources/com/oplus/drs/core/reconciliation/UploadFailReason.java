package com.oplus.drs.core.reconciliation;

import com.allawn.cryptography.entity.ExceptionCode;
import com.allawn.cryptography.util.HttpUtil;
import com.heytap.msp.okipc.Constants;

/* JADX INFO: loaded from: classes.dex */
public enum UploadFailReason {
    NONE(0, "No Upload Failure"),
    NETWORK_ERROR(1, "Network Error"),
    MISSING_SECRET(2, "Missing Secret"),
    INPUT_JSON_ERROR(3, "Input JSON Serialization Error"),
    OUTPUT_JSON_ERROR(4, "Output JSON Deserialization Error"),
    NO_NETWORK(5, "No Network Connection"),
    SERVER_GATEWAY_ERROR(6, "Server Gateway Error"),
    SERVER_BUSINESS_ERROR(7, "Server Business Error"),
    SERVER_APP_ID_NOT_SUPPORTED(8, "Server App ID Not Supported"),
    HTTP_4XX(9, "HTTP 4xx Client Error"),
    HTTP_429(429, "HTTP 429 Rate Limit"),
    HTTP_5XX(10, "HTTP 5xx Server Error"),
    HTTP_400(400, "HTTP 400 Bad Request"),
    HTTP_403(403, "HTTP 403 Forbidden"),
    HTTP_404(HttpUtil.STATUS_NOT_FOUND, "HTTP 404 Not Found"),
    HTTP_405(405, "HTTP 405 Method Not Allowed"),
    HTTP_430(430, "HTTP 430 Not Enough URL Params"),
    HTTP_431(431, "HTTP 431 URL Timestamp Invalid"),
    HTTP_432(432, "HTTP 432 AppId Invalid"),
    HTTP_433(433, "HTTP 433 Request Expired"),
    HTTP_434(434, "HTTP 434 URL Sign Invalid"),
    HTTP_435(435, "HTTP 435 Invalid SDK Source Type"),
    HTTP_440(440, "HTTP 440 Decrypt Failed"),
    HTTP_441(441, "HTTP 441 Decompress Failed"),
    HTTP_442(442, "HTTP 442 Deserialize Failed"),
    HTTP_443(443, "HTTP 443 Invalid Protocol"),
    HTTP_444(444, "HTTP 444 Base64 Decode Failed"),
    HTTP_450(450, "HTTP 450 Parse JSON Failed"),
    HTTP_451(451, "HTTP 451 No Head Found"),
    HTTP_452(452, "HTTP 452 No Body Found"),
    HTTP_453(453, "HTTP 453 Body Invalid"),
    HTTP_454(454, "HTTP 454 HQueue Write Failed"),
    HTTP_455(455, "HTTP 455 No Decode Body Found"),
    HTTP_500(Constants.STATUS_INTER_ERROR, "HTTP 500 Internal Server Error"),
    HTTP_501(501, "HTTP 501 No Business Error"),
    HTTP_502(Constants.STATUS_ERROR_ROUTE, "HTTP 502 Bad Gateway"),
    HTTP_503(Constants.STATUS_ERROR_KIT_UNCAUGHT, "HTTP 503 Service Unavailable"),
    HTTP_504(Constants.STATUS_ERROR_TIMEOUT, "HTTP 504 Gateway Timeout"),
    HTTP_507(507, "HTTP 507 Service Fuse"),
    HTTP_509(Constants.STATUS_ERROR_REJECTED, "HTTP 509 Service Timeout"),
    HTTP_536(536, "HTTP 536 AppId Not Supported"),
    HTTP_537(537, "HTTP 537 No Suitable Sender"),
    HTTP_556(556, "HTTP 556 Kafka Push Failed"),
    HTTP_557(557, "HTTP 557 Kafka Push Timeout"),
    HTTP_558(558, "HTTP 558 Kafka Cluster Init Failed"),
    HTTP_5XX_BUSINESS(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, "HTTP 5xx Business Server Error"),
    HTTP_500_BUSINESS(10500, "HTTP 500 Business Server Error"),
    HTTP_501_BUSINESS(10501, "HTTP 501 Business Server Error"),
    HTTP_502_BUSINESS(10502, "HTTP 502 Business Server Error"),
    HTTP_503_BUSINESS(10503, "HTTP 503 Business Server Error"),
    HTTP_504_BUSINESS(10504, "HTTP 504 Business Server Error"),
    HTTP_507_BUSINESS(10507, "HTTP 507 Business Server Error"),
    HTTP_509_BUSINESS(10509, "HTTP 509 Business Server Error"),
    HTTP_556_BUSINESS(10556, "HTTP 556 Business Server Error"),
    HTTP_557_BUSINESS(10557, "HTTP 557 Business Server Error"),
    HTTP_558_BUSINESS(10558, "HTTP 558 Business Server Error"),
    SERVER_TIMEOUT(13, "Server Timeout or Fuse"),
    OTHER(99, "Other Upload Failure");

    private final int code;
    private final String description;

    UploadFailReason(int i9, String str) {
        this.code = i9;
        this.description = str;
    }

    public static UploadFailReason fromCode(int i9) {
        for (UploadFailReason uploadFailReason : values()) {
            if (uploadFailReason.getCode() == i9) {
                return uploadFailReason;
            }
        }
        return OTHER;
    }

    public static UploadFailReason fromUploadStateCode(int i9) {
        return fromUploadStateCode(i9, false);
    }

    public int getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }

    public static UploadFailReason fromUploadStateCode(int i9, boolean z10) {
        switch (i9) {
            case 1:
                return MISSING_SECRET;
            case 2:
                return INPUT_JSON_ERROR;
            case 3:
                return OUTPUT_JSON_ERROR;
            case 4:
                return NETWORK_ERROR;
            case 5:
                return NO_NETWORK;
            case 6:
                return SERVER_GATEWAY_ERROR;
            case 7:
                return SERVER_BUSINESS_ERROR;
            default:
                if (i9 >= 400 && i9 < 500) {
                    if (i9 == 400) {
                        return HTTP_400;
                    }
                    switch (i9) {
                        case 403:
                            return HTTP_403;
                        case HttpUtil.STATUS_NOT_FOUND /* 404 */:
                            return HTTP_404;
                        case 405:
                            return HTTP_405;
                        default:
                            switch (i9) {
                                case 429:
                                    return HTTP_429;
                                case 430:
                                    return HTTP_430;
                                case 431:
                                    return HTTP_431;
                                case 432:
                                    return HTTP_432;
                                case 433:
                                    return HTTP_433;
                                case 434:
                                    return HTTP_434;
                                case 435:
                                    return HTTP_435;
                                default:
                                    switch (i9) {
                                        case 440:
                                            return HTTP_440;
                                        case 441:
                                            return HTTP_441;
                                        case 442:
                                            return HTTP_442;
                                        case 443:
                                            return HTTP_443;
                                        case 444:
                                            return HTTP_444;
                                        default:
                                            switch (i9) {
                                                case 450:
                                                    return HTTP_450;
                                                case 451:
                                                    return HTTP_451;
                                                case 452:
                                                    return HTTP_452;
                                                case 453:
                                                    return HTTP_453;
                                                case 454:
                                                    return HTTP_454;
                                                case 455:
                                                    return HTTP_455;
                                                default:
                                                    return HTTP_4XX;
                                            }
                                    }
                            }
                    }
                }
                if (i9 < 500 || i9 >= 600) {
                    return i9 == 536 ? HTTP_536 : OTHER;
                }
                if (i9 == 536) {
                    return HTTP_536;
                }
                if (i9 == 537) {
                    return HTTP_537;
                }
                if (z10) {
                    if (i9 == 507) {
                        return HTTP_507_BUSINESS;
                    }
                    if (i9 == 509) {
                        return HTTP_509_BUSINESS;
                    }
                    switch (i9) {
                        case Constants.STATUS_INTER_ERROR /* 500 */:
                            return HTTP_500_BUSINESS;
                        case 501:
                            return HTTP_501_BUSINESS;
                        case Constants.STATUS_ERROR_ROUTE /* 502 */:
                            return HTTP_502_BUSINESS;
                        case Constants.STATUS_ERROR_KIT_UNCAUGHT /* 503 */:
                            return HTTP_503_BUSINESS;
                        case Constants.STATUS_ERROR_TIMEOUT /* 504 */:
                            return HTTP_504_BUSINESS;
                        default:
                            switch (i9) {
                                case 556:
                                    return HTTP_556_BUSINESS;
                                case 557:
                                    return HTTP_557_BUSINESS;
                                case 558:
                                    return HTTP_558_BUSINESS;
                                default:
                                    return HTTP_5XX_BUSINESS;
                            }
                    }
                }
                if (i9 == 507) {
                    return HTTP_507;
                }
                if (i9 == 509) {
                    return HTTP_509;
                }
                if (i9 == 536) {
                    return HTTP_536;
                }
                if (i9 == 537) {
                    return HTTP_537;
                }
                switch (i9) {
                    case Constants.STATUS_INTER_ERROR /* 500 */:
                        return HTTP_500;
                    case 501:
                        return HTTP_501;
                    case Constants.STATUS_ERROR_ROUTE /* 502 */:
                        return HTTP_502;
                    case Constants.STATUS_ERROR_KIT_UNCAUGHT /* 503 */:
                        return HTTP_503;
                    case Constants.STATUS_ERROR_TIMEOUT /* 504 */:
                        return HTTP_504;
                    default:
                        switch (i9) {
                            case 556:
                                return HTTP_556;
                            case 557:
                                return HTTP_557;
                            case 558:
                                return HTTP_558;
                            default:
                                return HTTP_5XX;
                        }
                }
        }
    }
}
