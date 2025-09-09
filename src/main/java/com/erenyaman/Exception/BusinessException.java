package com.erenyaman.Exception;

import com.erenyaman.Exception.ErrorCode;

public class BusinessException extends RuntimeException {
    private final int Errorcode;

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.Errorcode = errorCode.getCode();
    }

    public int getErrorcode() {
        return Errorcode;
    }
}
