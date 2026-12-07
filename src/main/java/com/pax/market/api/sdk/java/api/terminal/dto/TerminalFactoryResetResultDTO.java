/*
 * *******************************************************************************
 * COPYRIGHT
 *               PAX TECHNOLOGY, Inc. PROPRIETARY INFORMATION
 *   This software is supplied under the terms of a license agreement or
 *   nondisclosure agreement with PAX  Technology, Inc. and may not be copied
 *   or disclosed except in accordance with the terms in that agreement.
 *
 *      Copyright (C) 2026 PAX Technology, Inc. All rights reserved.
 * *******************************************************************************
 */

package com.pax.market.api.sdk.java.api.terminal.dto;

import java.io.Serializable;

/**
 * The execution result of the latest factory reset task of a terminal.
 */
public class TerminalFactoryResetResultDTO implements Serializable {

    private static final long serialVersionUID = 7085441316786374821L;

    /**
     * Execution status of the latest factory reset task, values are the same as TerminalActionStatus:
     * 0 Not started (limited tasks are classified as not started), 1 Started, 2 Success,
     * 3 Failed (filtered and cancelled tasks are classified as failed), 4 Waiting.
     */
    private Integer status;

    /**
     * Failure reason reported by the terminal. Only returned when status is failed(3) and the
     * terminal has uploaded a reason; otherwise null.
     */
    private String remark;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "TerminalFactoryResetResultDTO{" +
                "status=" + status +
                ", remark='" + remark + '\'' +
                '}';
    }
}
