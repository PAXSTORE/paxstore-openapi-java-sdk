/*
 * *******************************************************************************
 * COPYRIGHT
 *               PAX TECHNOLOGY, Inc. PROPRIETARY INFORMATION
 *   This software is supplied under the terms of a license agreement or
 *   nondisclosure agreement with PAX  Technology, Inc. and may not be copied
 *   or disclosed except in accordance with the terms in that agreement.
 *
 *      Copyright (C) 2017 PAX Technology, Inc. All rights reserved.
 * *******************************************************************************
 */
package com.pax.market.api.sdk.java.api.terminal;


import com.google.gson.Gson;
import com.pax.market.api.sdk.java.api.BaseThirdPartySysApi;
import com.pax.market.api.sdk.java.api.base.dto.*;
import com.pax.market.api.sdk.java.api.base.request.SdkRequest;
import com.pax.market.api.sdk.java.api.base.request.SdkRequest.RequestMethod;
import com.pax.market.api.sdk.java.api.client.ThirdPartySysApiClient;
import com.pax.market.api.sdk.java.api.constant.Constants;
import com.pax.market.api.sdk.java.api.terminal.dto.*;
import com.pax.market.api.sdk.java.api.terminal.validator.TerminalCopyRequestValidator;
import com.pax.market.api.sdk.java.api.terminal.validator.TerminalGeoFenceRequestValidator;
import com.pax.market.api.sdk.java.api.terminal.validator.TerminalMessageRequestValidator;
import com.pax.market.api.sdk.java.api.terminal.validator.TerminalMoveRequestValidator;
import com.pax.market.api.sdk.java.api.terminal.validator.TerminalRequestValidator;
import com.pax.market.api.sdk.java.api.terminalGroup.dto.TerminalGroupRequest;
import com.pax.market.api.sdk.java.api.terminalGroup.dto.TerminalSnGroupRequest;
import com.pax.market.api.sdk.java.api.util.EnhancedJsonUtils;
import com.pax.market.api.sdk.java.api.validate.Validators;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * @author tanjie
 * @date 2018-07-02
 */
public class TerminalApi extends BaseThirdPartySysApi {
    private static final Logger logger = LoggerFactory.getLogger(TerminalApi.class.getSimpleName());
    protected static final String SEARCH_TERMINAL_URL = "/v1/3rdsys/terminals";

    protected static final String GET_TERMINAL_URL = "/v1/3rdsys/terminals/{terminalId}";

    protected static final String ACTIVE_TERMINAL_URL = "/v1/3rdsys/terminals/{terminalId}/active";

    protected static final String DISABLE_TERMINAL_URL = "/v1/3rdsys/terminals/{terminalId}/disable";

    protected static final String MOVE_TERMINAL_URL = "/v1/3rdsys/terminals/{terminalId}/move";

    protected static final String DELETE_TERMINAL_URL = "/v1/3rdsys/terminals/{terminalId}";

    protected static final String CREATE_TERMINAL_URL = "/v1/3rdsys/terminals";

    protected static final String UPDATE_TERMINAL_URL = "/v1/3rdsys/terminals/{terminalId}";

    protected static final String COPY_TERMINAL_URL = "/v1/3rdsys/terminals/copy";

    protected static final String ADD_TERMINAL_TO_GROUP_URL = "/v1/3rdsys/terminals/groups";

    protected static final String UPDATE_TERMINAL_REMOTE_CONFIG_URL = "/v1/3rdsys/terminals/{terminalId}/config";

    protected static final String GET_TERMINAL_REMOTE_CONFIG_URL = "/v1/3rdsys/terminals/{terminalId}/config";

    protected static final String GET_TERMINAL_PED_STATUS_URL = "/v1/3rdsys/terminals/{terminalId}/ped";

    protected static final String PUSH_TERMINAL_ACTION_URL = "/v1/3rdsys/terminals/{terminalId}/operation";

    protected static final String GET_TERMINAL_NETWORK_URL = "/v1/3rdsys/terminals/network";
//=====20240507新增
    protected static final String GET_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal";

    protected static final String ACTIVE_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal/active";

    protected static final String DISABLE_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal/disable";

    protected static final String MOVE_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal/move";

    protected static final String DELETE_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal";

    protected static final String UPDATE_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal";

    protected static final String COPY_TERMINAL_URL_BY_SN = "/v1/3rdsys/terminal/copy";

    protected static final String ADD_TERMINAL_TO_GROUP_URL_BY_SN = "/v1/3rdsys/terminal/groups";

    protected static final String UPDATE_TERMINAL_REMOTE_CONFIG_URL_BY_SN = "/v1/3rdsys/terminal/config";

    protected static final String GET_TERMINAL_REMOTE_CONFIG_URL_BY_SN = "/v1/3rdsys/terminal/config";

    protected static final String GET_TERMINAL_PED_STATUS_URL_BY_SN = "/v1/3rdsys/terminal/ped";

    protected static final String PUSH_TERMINAL_ACTION_URL_BY_SN = "/v1/3rdsys/terminal/operation";
    protected static final String GET_TERMINAL_FACTORY_RESET_URL = "/v1/3rdsys/terminals/{terminalId}/factory-reset";
    protected static final String GET_TERMINAL_FACTORY_RESET_URL_BY_SN = "/v1/3rdsys/terminal/factory-reset";
    protected static final String PUSH_TERMINAL_MESSAGE = "/v1/3rdsys/terminals/{terminalId}/push/message";
    protected static final String PUSH_TERMINAL_MESSAGE_BY_SN = "/v1/3rdsys/terminal/push/message";
    protected static final String GET_TERMINAL_SYSTEM_USAGE_BY_ID = "/v1/3rdsys/terminals/{terminalId}/system/usage";
    protected static final String GET_TERMINAL_SYSTEM_USAGE_BY_SN = "/v1/3rdsys/terminal/system/usage";
    protected static final String COLLECT_TERMINAL_LOG = "/v1/3rdsys/terminals/{terminalId}/collect/log";
    protected static final String COLLECT_TERMINAL_LOG_BY_SN = "/v1/3rdsys/terminal/collect/log";
    protected static final String SEARCH_TERMINAL_LOG = "/v1/3rdsys/terminals/{terminalId}/logs";
    protected static final String SEARCH_TERMINAL_LOG_BY_SN = "/v1/3rdsys/terminal/logs";
    protected static final String GET_TERMINAL_LOG_DOWNLOAD_URL = "/v1/3rdsys/terminals/{terminalId}/logs/{terminalLogId}/download-task";
    protected static final String GET_TERMINAL_LOG_DOWNLOAD_URL_BY_SN = "/v1/3rdsys/terminal/logs/{terminalLogId}/download-task";

    protected static final String CHANGE_TERMINAL_MODEL_BY_ID = "/v1/3rdsys/terminals/{terminalId}/model";
    protected static final String CHANGE_TERMINAL_MODEL_BY_SN = "/v1/3rdsys/terminal/model";
    protected static final String PUSH_TERMINAL_SET_LAUNCHER_ACTION = "/v1/3rdsys/terminals/{terminalId}/launcher";
    protected static final String PUSH_TERMINAL_SET_LAUNCHER_ACTION_BY_SN = "/v1/3rdsys/terminal/launcher";
    protected static final String SEARCH_TERMINAL_TAMPER_URL = "/v1/3rdsys/terminals/tamper";

    protected static final String SET_TERMINAL_GEOFENCE_BY_ID = "/v1/3rdsys/terminals/{terminalId}/safe-range";
    protected static final String SET_TERMINAL_GEOFENCE_BY_SN = "/v1/3rdsys/terminal/safe-range";


    public TerminalApi(String baseUrl, String apiKey, String apiSecret) {
        super(baseUrl, apiKey, apiSecret);
    }

    public TerminalApi(String baseUrl, String apiKey, String apiSecret, Locale locale) {
        super(baseUrl, apiKey, apiSecret, locale);
    }

    public Result<TerminalDTO> searchTerminal(int pageNo, int pageSize, TerminalSearchOrderBy orderBy, TerminalStatus status, String snNameTID) {
        return searchTerminal(pageNo, pageSize, orderBy, status, snNameTID, false, false, false);
    }

    public Result<TerminalDTO> searchTerminal(int pageNo, int pageSize, TerminalSearchOrderBy orderBy, String resellerName, String merchantName, TerminalStatus status, String snNameTID) {
        return searchTerminal(pageNo, pageSize, orderBy, resellerName, merchantName, status, snNameTID, false, false, false);
    }

    public Result<TerminalDTO> searchTerminal(int pageNo, int pageSize, TerminalSearchOrderBy orderBy, TerminalStatus status, String snNameTID, boolean includeGeoLocation, boolean includeInstalledApks, boolean includeInstalledFirmware) {
        return searchTerminal(pageNo, pageSize, orderBy, null, null, status, snNameTID, includeGeoLocation, includeInstalledApks, includeInstalledFirmware);
    }

    public Result<TerminalDTO> searchTerminal(int pageNo, int pageSize, TerminalSearchOrderBy orderBy, String resellerName, String merchantName, TerminalStatus status, String snNameTID, boolean includeGeoLocation, boolean includeInstalledApks, boolean includeInstalledFirmware) {
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        PageRequestDTO page = new PageRequestDTO();
        page.setPageNo(pageNo);
        page.setPageSize(pageSize);
        if (orderBy != null) {
            page.setOrderBy(orderBy.val);
        }
        List<String> validationErrs = Validators.validatePageRequest(page);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        SdkRequest request = getPageRequest(SEARCH_TERMINAL_URL, page);
        if (resellerName != null) {
            request.addRequestParam("resellerName", resellerName);
        }
        if (merchantName != null) {
            request.addRequestParam("merchantName", merchantName);
        }
        if (status != null) {
            request.addRequestParam("status", status.val);
        }
        if (snNameTID != null) {
            request.addRequestParam("snNameTID", snNameTID);
        }
		request.addRequestParam("includeGeoLocation", String.valueOf(includeGeoLocation));
		request.addRequestParam("includeInstalledFirmware", String.valueOf(includeInstalledFirmware));
		request.addRequestParam("includeInstalledApks", String.valueOf(includeInstalledApks));

        TerminalPageResponse terminalPageDTO = EnhancedJsonUtils.fromJson(client.execute(request), TerminalPageResponse.class);

        return new Result<>(terminalPageDTO);
    }


    public Result<TerminalDTO> getTerminal(Long terminalId) {
       return getTerminal(terminalId,false,false,false, false, false);
    }

    public Result<TerminalDTO> getTerminal(Long terminalId, boolean includeDetailInfoList) {
        return getTerminal(terminalId, includeDetailInfoList, false, false, false, false);
    }

    public Result<TerminalDTO> getTerminal(Long terminalId, boolean includeDetailInfoList, boolean includeInstalledApks) {
        return getTerminal(terminalId, includeDetailInfoList, includeInstalledApks, false, false, false);
    }

    public Result<TerminalDTO> getTerminal(Long terminalId, boolean includeDetailInfoList, boolean includeInstalledApks, boolean includeInstalledFirmware) {
        return getTerminal(terminalId, includeDetailInfoList, includeInstalledApks, includeInstalledFirmware, false, false);
    }

    public Result<TerminalDTO> getTerminal(Long terminalId,
                                           boolean includeDetailInfoList,
                                           boolean includeInstalledApks,
                                           boolean includeInstalledFirmware,
                                           boolean includeMasterTerminal) {
        return getTerminal(terminalId, includeDetailInfoList, includeInstalledApks, includeInstalledFirmware, includeMasterTerminal, false);
    }

    public Result<TerminalDTO> getTerminal(Long terminalId,
                                           boolean includeDetailInfoList,
                                           boolean includeInstalledApks,
                                           boolean includeInstalledFirmware,
                                           boolean includeMasterTerminal,
                                           boolean includeGroupInfo) {
        logger.debug("terminalId = {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_URL.replace("{terminalId}", terminalId.toString()));
        request.addRequestParam("includeDetailInfoList", String.valueOf(includeDetailInfoList));
        request.addRequestParam("includeInstalledApks", String.valueOf(includeInstalledApks));
        request.addRequestParam("includeInstalledFirmware", String.valueOf(includeInstalledFirmware));
        request.addRequestParam("includeMasterTerminal", String.valueOf(includeMasterTerminal));
        request.addRequestParam("includeGroupInfo", String.valueOf(includeGroupInfo));
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }

    public Result<String> activateTerminal(Long terminalId) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid","terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(ACTIVE_TERMINAL_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<String> disableTerminal(Long terminalId) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(DISABLE_TERMINAL_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<String> moveTerminal(Long terminalId, String resellerName, String merchantName) {
        logger.debug("terminalId = {}", terminalId);
        List<String> validationErrs = TerminalMoveRequestValidator.validate(terminalId, resellerName, merchantName);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(MOVE_TERMINAL_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalMoveRequest terminalMoveRequest = new TerminalMoveRequest();
        terminalMoveRequest.setResellerName(resellerName);
        terminalMoveRequest.setMerchantName(merchantName);
        request.setRequestBody(new Gson().toJson(terminalMoveRequest, TerminalMoveRequest.class));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<String> deleteTerminal(Long terminalId) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid","terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(DELETE_TERMINAL_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.DELETE);
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<TerminalDTO> createTerminal(TerminalCreateRequest terminalCreateRequest) {
        List<String> validationErrs = TerminalRequestValidator.validate(terminalCreateRequest, "terminalCreateRequest");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(CREATE_TERMINAL_URL);
        request.setRequestMethod(RequestMethod.POST);
        request.setRequestBody(new Gson().toJson(terminalCreateRequest, TerminalCreateRequest.class));
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }

    public Result<TerminalDTO> updateTerminal(Long terminalId, TerminalUpdateRequest terminalUpdateRequest) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid","terminalId");
        validationErrs.addAll(TerminalRequestValidator.validate(terminalUpdateRequest, "terminalUpdateRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(UPDATE_TERMINAL_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(terminalUpdateRequest, TerminalUpdateRequest.class));
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }


    public Result<TerminalDTO> copyTerminal(TerminalCopyRequest terminalCopyRequest) {
        List<String> validationErrs = TerminalCopyRequestValidator.validate(terminalCopyRequest);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        logger.debug("terminalId= {}", terminalCopyRequest.getTerminalId());
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(COPY_TERMINAL_URL);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(terminalCopyRequest, TerminalCopyRequest.class));
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }

    public Result<String> batchAddTerminalToGroup(TerminalGroupRequest groupRequest){
        List<String> validationErrs = Validators.validateObject(groupRequest, "terminalGroupRequest");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(ADD_TERMINAL_TO_GROUP_URL);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(groupRequest, TerminalGroupRequest.class));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);

    }

    public Result<String> updateTerminalConfig(Long terminalId, TerminalConfigUpdateRequest terminalConfigUpdateRequest){
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId,"parameter.id.invalid", "terminalId");
        validationErrs.addAll(Validators.validateObject(terminalConfigUpdateRequest, "terminalRemoteConfigRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(UPDATE_TERMINAL_REMOTE_CONFIG_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        String requestBody;
        Gson gson = new Gson();
        if (terminalConfigUpdateRequest instanceof TerminalReplacementUpdateRequest) {
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalReplacementUpdateRequest.class);
        } else if(terminalConfigUpdateRequest instanceof TerminalTimeZoneUpdateRequest){
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalTimeZoneUpdateRequest.class);
        } else if(terminalConfigUpdateRequest instanceof TerminalApnUpdateRequest){
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalApnUpdateRequest.class);
        } else if(terminalConfigUpdateRequest instanceof TerminalWifiUpdateRequest){
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalWifiUpdateRequest.class);
        } else if(terminalConfigUpdateRequest instanceof TerminalWifiBlackListUpdateRequest){
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalWifiBlackListUpdateRequest.class);
        } else {
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalLanguageUpdateRequest.class);
        }
        request.setRequestBody(requestBody);
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }

    public Result<TerminalConfigDTO> getTerminalConfig(Long terminalId){
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_REMOTE_CONFIG_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalConfigResponse terminalConfigResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalConfigResponse.class);
        return new Result<>(terminalConfigResponse);
    }

    public Result<TerminalPedDTO> getTerminalPed(Long terminalId){
        logger.debug("terminalId = {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid","terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_PED_STATUS_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalPedResponse terminalPedResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalPedResponse.class);
        return  new Result<>(terminalPedResponse);
    }

    public Result<String> pushCmdToTerminal(Long terminalId, TerminalPushCmd command){
        return pushCmdToTerminal(terminalId, command, false);
    }

    /**
     * Push a command to the terminal, or cancel the pending task of the command.
     *
     * @param terminalId the terminal id
     * @param command    the command to push
     * @param cancel     true to cancel the pending task of the given command instead of pushing it;
     *                   false keeps the original push behavior. Cancelling is idempotent, the server
     *                   returns success even when there is nothing to cancel
     * @return the result
     */
    public Result<String> pushCmdToTerminal(Long terminalId, TerminalPushCmd command, boolean cancel){
        logger.debug("terminalId={}, cancel={}", terminalId, cancel);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        validationErrs.addAll(Validators.validateObject(command,"terminalPushCmdRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(PUSH_TERMINAL_ACTION_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("command", command.val());
        request.addRequestParam("cancel", String.valueOf(cancel));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }


    public Result<TerminalNetworkDTO> getTerminalNetwork(String serialNo, String tid){
        List<String> validationErrs = new ArrayList<>();
        if(StringUtils.isEmpty(serialNo) &&StringUtils.isEmpty(tid)) {
            validationErrs.add(getMessage("parameter.sn.tid.empty"));
        }
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_NETWORK_URL);
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        if (serialNo != null) {
            request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        }
        if (tid != null) {
            request.addRequestParam("tid", StringUtils.trim(tid));
        }
        TerminalNetworkResponse terminalNetworkResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalNetworkResponse.class);
        return  new Result<>(terminalNetworkResponse);
    }


    public Result<String> pushTerminalMessage(Long terminalId, TerminalMessageRequest terminalMessageRequest){
        logger.debug("terminalId={}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid","terminalId");
        validationErrs.addAll(TerminalMessageRequestValidator.validate(terminalMessageRequest, "terminalMessageRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(PUSH_TERMINAL_MESSAGE.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(terminalMessageRequest, TerminalMessageRequest.class));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }


    public Result<TerminalDTO> getTerminalBySn(String serialNo) {
        return getTerminalBySn(serialNo, false, false, false, false, false);
    }

    public Result<TerminalDTO> getTerminalBySn(String serialNo, boolean includeDetailInfoList) {
        return getTerminalBySn(serialNo, includeDetailInfoList, false, false, false, false);
    }

    public Result<TerminalDTO> getTerminalBySn(String serialNo, boolean includeDetailInfoList, boolean includeInstalledApks) {
        return getTerminalBySn(serialNo, includeDetailInfoList, includeInstalledApks, false, false, false);
    }

    public Result<TerminalDTO> getTerminalBySn(String serialNo, boolean includeDetailInfoList, boolean includeInstalledApks, boolean includeInstalledFirmware) {
        return getTerminalBySn(serialNo, includeDetailInfoList, includeInstalledApks, includeInstalledFirmware, false, false);
    }

    public Result<TerminalDTO> getTerminalBySn(String serialNo, boolean includeDetailInfoList, boolean includeInstalledApks, boolean includeInstalledFirmware, boolean includeMasterTerminal) {
        return getTerminalBySn(serialNo, includeDetailInfoList, includeInstalledApks, includeInstalledFirmware, includeMasterTerminal, false);
    }

    public Result<TerminalDTO> getTerminalBySn(String serialNo, boolean includeDetailInfoList, boolean includeInstalledApks, boolean includeInstalledFirmware, boolean includeMasterTerminal, boolean includeGroupInfo) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_URL_BY_SN);
        request.addRequestParam("includeDetailInfoList", String.valueOf(includeDetailInfoList));
        request.addRequestParam("includeInstalledApks", String.valueOf(includeInstalledApks));
        request.addRequestParam("includeInstalledFirmware", String.valueOf(includeInstalledFirmware));
        request.addRequestParam("includeMasterTerminal", String.valueOf(includeMasterTerminal));
        request.addRequestParam("includeGroupInfo", String.valueOf(includeGroupInfo));
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }

    public Result<String> activateTerminalBySn(String serialNo) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(ACTIVE_TERMINAL_URL_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<String> disableTerminalBySn(String serialNo) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(DISABLE_TERMINAL_URL_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<String> moveTerminalBySn(String serialNo, String resellerName, String merchantName) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(MOVE_TERMINAL_URL_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalMoveRequest terminalMoveRequest = new TerminalMoveRequest();
        terminalMoveRequest.setResellerName(resellerName);
        terminalMoveRequest.setMerchantName(merchantName);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.setRequestBody(new Gson().toJson(terminalMoveRequest, TerminalMoveRequest.class));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<String> deleteTerminalBySn(String serialNo) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(DELETE_TERMINAL_URL_BY_SN);
        request.setRequestMethod(RequestMethod.DELETE);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<TerminalDTO> updateTerminalBySn(String serialNo, TerminalUpdateRequest terminalUpdateRequest) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(TerminalRequestValidator.validate(terminalUpdateRequest, "terminalUpdateRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(UPDATE_TERMINAL_URL_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.setRequestBody(new Gson().toJson(terminalUpdateRequest, TerminalUpdateRequest.class));
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }


    public Result<TerminalDTO> copyTerminalBySn(TerminalSnCopyRequest terminalCopyRequest) {
        List<String> validationErrs = TerminalCopyRequestValidator.validateSerialNo(terminalCopyRequest);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        logger.debug("sourceSerialNo={},serialNo= {}", terminalCopyRequest.getSourceSerialNo(), terminalCopyRequest.getSerialNo());
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(COPY_TERMINAL_URL_BY_SN);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(terminalCopyRequest, TerminalSnCopyRequest.class));
        TerminalResponseDTO terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalResponseDTO.class);
        return new Result<>(terminalResponse);
    }

    public Result<String> batchAddTerminalToGroupBySn(TerminalSnGroupRequest groupRequest){
        List<String> validationErrs = Validators.validateObject(groupRequest, "terminalGroupRequest");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(ADD_TERMINAL_TO_GROUP_URL_BY_SN);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(groupRequest, TerminalSnGroupRequest.class));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);

    }

    public Result<String> updateTerminalConfigBySn(String serialNo, TerminalConfigUpdateRequest terminalConfigUpdateRequest){
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(Validators.validateObject(terminalConfigUpdateRequest, "terminalRemoteConfigRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(UPDATE_TERMINAL_REMOTE_CONFIG_URL_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        String requestBody;
        Gson gson = new Gson();
        if (terminalConfigUpdateRequest instanceof TerminalReplacementUpdateRequest) {
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalReplacementUpdateRequest.class);
        } else {
            requestBody = gson.toJson(terminalConfigUpdateRequest, TerminalTimeZoneUpdateRequest.class);
        }
        request.setRequestBody(requestBody);
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }

    public Result<TerminalConfigDTO> getTerminalConfigBySn(String serialNo){
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_REMOTE_CONFIG_URL_BY_SN);
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        TerminalConfigResponse terminalConfigResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalConfigResponse.class);
        return new Result<>(terminalConfigResponse);
    }

    public Result<TerminalPedDTO> getTerminalPedBySn(String serialNo){
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_PED_STATUS_URL_BY_SN);
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        TerminalPedResponse terminalPedResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalPedResponse.class);
        return  new Result<>(terminalPedResponse);
    }

    public Result<String> pushCmdToTerminalBySn(String serialNo, TerminalApi.TerminalPushCmd command){
        return pushCmdToTerminalBySn(serialNo, command, false);
    }

    /**
     * Push a command to the terminal, or cancel the pending task of the command.
     *
     * @param serialNo the terminal serial number
     * @param command  the command to push
     * @param cancel   true to cancel the pending task of the given command instead of pushing it;
     *                 false keeps the original push behavior. Cancelling is idempotent, the server
     *                 returns success even when there is nothing to cancel
     * @return the result
     */
    public Result<String> pushCmdToTerminalBySn(String serialNo, TerminalApi.TerminalPushCmd command, boolean cancel){
        logger.debug("serialNo={}, cancel={}", serialNo, cancel);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(Validators.validateObject(command,"terminalPushCmdRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(PUSH_TERMINAL_ACTION_URL_BY_SN);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.addRequestParam("command", command.val());
        request.addRequestParam("cancel", String.valueOf(cancel));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }


    /**
     * Get the execution result of the latest factory reset task of the terminal.
     * <p>
     * The returned status is 0(Not started, limited tasks are classified as not started),
     * 1(Started), 2(Success), 3(Failed, filtered and cancelled tasks are classified as failed)
     * or 4(Waiting); remark is only returned when the task failed and the terminal uploaded a
     * reason. If the terminal has no factory reset task record, business code 15103 is returned.
     *
     * @param terminalId the terminal id
     * @return the factory reset execution result
     */
    public Result<TerminalFactoryResetResultDTO> getTerminalFactoryResetResult(Long terminalId) {
        logger.debug("terminalId = {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_FACTORY_RESET_URL.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalFactoryResetResultResponse response = EnhancedJsonUtils.fromJson(client.execute(request), TerminalFactoryResetResultResponse.class);
        return new Result<>(response);
    }

    /**
     * Get the execution result of the latest factory reset task of the terminal by serialNo.
     * <p>
     * The returned status is 0(Not started, limited tasks are classified as not started),
     * 1(Started), 2(Success), 3(Failed, filtered and cancelled tasks are classified as failed)
     * or 4(Waiting); remark is only returned when the task failed and the terminal uploaded a
     * reason. If the terminal has no factory reset task record, business code 15103 is returned.
     *
     * @param serialNo the terminal serialNo
     * @return the factory reset execution result
     */
    public Result<TerminalFactoryResetResultDTO> getTerminalFactoryResetResultBySn(String serialNo) {
        logger.debug("serialNo = {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_FACTORY_RESET_URL_BY_SN);
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        TerminalFactoryResetResultResponse response = EnhancedJsonUtils.fromJson(client.execute(request), TerminalFactoryResetResultResponse.class);
        return new Result<>(response);
    }


    public Result<String> pushTerminalMessageBySn(String serialNo, TerminalMessageRequest terminalMessageRequest){
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(TerminalMessageRequestValidator.validate(terminalMessageRequest, "terminalMessageRequest"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(PUSH_TERMINAL_MESSAGE_BY_SN);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.setRequestBody(new Gson().toJson(terminalMessageRequest, TerminalMessageRequest.class));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }

    public Result<TerminalSystemUsageDTO> getTerminalSystemUsageById(Long terminalId) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateStr(String.valueOf(terminalId), "parameter.not.empty", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_SYSTEM_USAGE_BY_ID.replace("{terminalId}", StringUtils.trim(String.valueOf(terminalId))));

        TerminalSystemUsageResponse terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalSystemUsageResponse.class);
        return new Result<>(terminalResponse);
    }

    public Result<TerminalSystemUsageDTO> getTerminalSystemUsageBySn(String serialNo) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(GET_TERMINAL_SYSTEM_USAGE_BY_SN);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        TerminalSystemUsageResponse terminalResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalSystemUsageResponse.class);
        return new Result<>(terminalResponse);
    }

    public Result<String> collectTerminalLog(Long terminalId, TerminalLogRequest terminalLogRequest) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateStr(String.valueOf(terminalId), "parameter.not.empty", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(COLLECT_TERMINAL_LOG.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(terminalLogRequest, TerminalLogRequest.class));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }

    public Result<String> collectTerminalLogBySn(String serialNo, TerminalLogRequest terminalLogRequest) {
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(COLLECT_TERMINAL_LOG_BY_SN);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.setRequestBody(new Gson().toJson(terminalLogRequest, TerminalLogRequest.class));
        EmptyResponse emptyResponse =  EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return  new Result<>(emptyResponse);
    }

    public Result<TerminalLogDTO> searchTerminalLog(int pageNo, int pageSize, Long terminalId) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateStr(String.valueOf(terminalId), "parameter.not.empty", "terminalId");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        PageRequestDTO page = new PageRequestDTO();
        page.setPageNo(pageNo);
        page.setPageSize(pageSize);
        validationErrs = Validators.validatePageRequest(page);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = getPageRequest(SEARCH_TERMINAL_LOG.replace("{terminalId}", terminalId.toString()), page);
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        TerminalLogPageResponse terminalLogPageDTO = EnhancedJsonUtils.fromJson(client.execute(request), TerminalLogPageResponse.class);
        return new Result<>(terminalLogPageDTO);
    }

    public Result<TerminalLogDTO> searchTerminalLogBySn(int pageNo, int pageSize, String serialNo) {
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        PageRequestDTO page = new PageRequestDTO();
        page.setPageNo(pageNo);
        page.setPageSize(pageSize);
        validationErrs = Validators.validatePageRequest(page);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = getPageRequest(SEARCH_TERMINAL_LOG_BY_SN, page);
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        TerminalLogPageResponse terminalLogPageDTO = EnhancedJsonUtils.fromJson(client.execute(request), TerminalLogPageResponse.class);
        return new Result<>(terminalLogPageDTO);
    }

    public Result<DownloadTaskDTO> getTerminalLogDownloadTask(Long terminalId, Long terminalLogId) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateStr(String.valueOf(terminalId), "parameter.not.empty", "terminalId");
        validationErrs.addAll(Validators.validateStr(String.valueOf(terminalLogId), "parameter.not.empty", "terminalLogId"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());

        SdkRequest request = createSdkRequest(GET_TERMINAL_LOG_DOWNLOAD_URL.replace("{terminalId}", terminalId.toString()).replace("{terminalLogId}", terminalLogId.toString()));
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        DownloadTaskResponse downloadTaskDTO = EnhancedJsonUtils.fromJson(client.execute(request), DownloadTaskResponse.class);
        return new Result<>(downloadTaskDTO);
    }

    public Result<DownloadTaskDTO> getTerminalLogDownloadTaskBySn(String serialNo, Long terminalLogId) {
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(Validators.validateStr(String.valueOf(terminalLogId), "parameter.not.empty", "terminalLogId"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());

        SdkRequest request = createSdkRequest(GET_TERMINAL_LOG_DOWNLOAD_URL_BY_SN.replace("{terminalLogId}", terminalLogId.toString()));
        request.setRequestMethod(RequestMethod.GET);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        DownloadTaskResponse downloadTaskDTO = EnhancedJsonUtils.fromJson(client.execute(request), DownloadTaskResponse.class);
        return new Result<>(downloadTaskDTO);
    }

    public Result<EmptyResponse> changeModel(Long terminalId, String modelName) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateStr(String.valueOf(terminalId), "parameter.not.empty", "terminalId");
        validationErrs.addAll(Validators.validateStr(String.valueOf(modelName), "parameter.not.empty", "modelName"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());

        SdkRequest request = createSdkRequest(CHANGE_TERMINAL_MODEL_BY_ID.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("modelName", StringUtils.trim(modelName));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<EmptyResponse> changeModelBySN(String serialNo, String modelName) {
        logger.debug("serialNo={}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(Validators.validateStr(String.valueOf(modelName), "parameter.not.empty", "modelName"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());

        SdkRequest request = createSdkRequest(CHANGE_TERMINAL_MODEL_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.addRequestParam("modelName", StringUtils.trim(modelName));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<EmptyResponse> pushTerminalSetLauncherAction(Long terminalId, String packageName) {
        logger.debug("terminalId={}, packageName={}", terminalId, packageName);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        validationErrs.addAll(Validators.validateStr(String.valueOf(packageName), "parameter.not.empty", "packageName"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());

        SdkRequest request = createSdkRequest(PUSH_TERMINAL_SET_LAUNCHER_ACTION.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("packageName", StringUtils.trim(packageName));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }


    public Result<EmptyResponse> pushTerminalSetLauncherActionBySN(String serialNo, String packageName) {
        logger.debug("serialNo={}, packageName={}", serialNo, packageName);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(Validators.validateStr(String.valueOf(packageName), "parameter.not.empty", "packageName"));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());

        SdkRequest request = createSdkRequest(PUSH_TERMINAL_SET_LAUNCHER_ACTION_BY_SN);
        request.setRequestMethod(RequestMethod.PUT);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.addRequestParam("packageName", StringUtils.trim(packageName));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public Result<TerminalAlarmDTO> searchTamperedTerminal(int pageNo, int pageSize, String serialNo, String tid, String name) {
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        PageRequestDTO page = new PageRequestDTO();
        page.setPageNo(pageNo);
        page.setPageSize(pageSize);
        List<String> validationErrs = Validators.validatePageRequest(page);
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        SdkRequest request = getPageRequest(SEARCH_TERMINAL_TAMPER_URL, page);
        if (StringUtils.isNotEmpty(serialNo)) {
            request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        }
        if (StringUtils.isNotEmpty(tid)) {
            request.addRequestParam("tid", StringUtils.trim(tid));
        }
        if (StringUtils.isNotEmpty(name)) {
            request.addRequestParam("name", StringUtils.trim(name));
        }
        TerminalAlarmPageResponse terminalAlarmPageResponse = EnhancedJsonUtils.fromJson(client.execute(request), TerminalAlarmPageResponse.class);
        return new Result<>(terminalAlarmPageResponse);
    }


    /**
     * Set a geographic fence (safe-range) on a terminal(by terminal id).
     * Template mode: provide templateName + geofenceType (P/C/B) to reference an existing reseller geofence
     * template. Direct center-point mode: omit templateName and provide lat/lng/radius with geofenceType=P.
     *
     * @param terminalId the id of the terminal
     * @param terminalGeoFenceRequest the set geofence request object
     * @return Result&lt;String&gt; empty data means set geofence successfully
     */
    public Result<String> setTerminalGeoFence(Long terminalId, TerminalGeoFenceRequest terminalGeoFenceRequest) {
        logger.debug("terminalId= {}", terminalId);
        List<String> validationErrs = Validators.validateId(terminalId, "parameter.id.invalid", "terminalId");
        validationErrs.addAll(TerminalGeoFenceRequestValidator.validate(terminalGeoFenceRequest));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(SET_TERMINAL_GEOFENCE_BY_ID.replace("{terminalId}", terminalId.toString()));
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.setRequestBody(new Gson().toJson(terminalGeoFenceRequest, TerminalGeoFenceRequest.class));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    /**
     * Set a geographic fence (safe-range) on a terminal identified by serial number.
     * Template mode: provide templateName + geofenceType (P/C/B) to reference an existing reseller geofence
     * template. Direct center-point mode: omit templateName and provide lat/lng/radius with geofenceType=P.
     *
     * @param serialNo the serial number of the terminal
     * @param terminalGeoFenceRequest the set geofence request object
     * @return Result&lt;String&gt; empty data means set geofence successfully
     */
    public Result<String> setTerminalGeoFenceBySn(String serialNo, TerminalGeoFenceRequest terminalGeoFenceRequest) {
        logger.debug("serialNo= {}", serialNo);
        List<String> validationErrs = Validators.validateStr(serialNo, "parameter.not.empty", "serialNo");
        validationErrs.addAll(TerminalGeoFenceRequestValidator.validate(terminalGeoFenceRequest));
        if (!validationErrs.isEmpty()) {
            return new Result<>(validationErrs);
        }
        ThirdPartySysApiClient client = new ThirdPartySysApiClient(getBaseUrl(), getApiKey(), getApiSecret());
        SdkRequest request = createSdkRequest(SET_TERMINAL_GEOFENCE_BY_SN);
        request.setRequestMethod(RequestMethod.POST);
        request.addHeader(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON);
        request.addRequestParam("serialNo", StringUtils.trim(serialNo));
        request.setRequestBody(new Gson().toJson(terminalGeoFenceRequest, TerminalGeoFenceRequest.class));
        EmptyResponse emptyResponse = EnhancedJsonUtils.fromJson(client.execute(request), EmptyResponse.class);
        return new Result<>(emptyResponse);
    }

    public enum TerminalStatus {
        Active("A"),
        Inactive("P"),
        Suspend("S");
        private final String val;

        TerminalStatus(String status) {
            this.val = status;
        }

        public String val() {
            return this.val;
        }
    }

    public enum TerminalSearchOrderBy {
        Name("name"),
        Tid("tid"),
        SerialNo("serialNo");

        private final String val;

        TerminalSearchOrderBy(String orderBy) {
            this.val = orderBy;
        }

        public String val() {
            return this.val;
        }

    }

    public enum TerminalPushCmd {
        Restart("Restart"),
        Lock("Lock"),
        Unlock("Unlock"),
        /**
         * Remote factory reset the terminal. Only available when the marketplace has enabled the
         * remote factory reset API, and not supported by traditional terminals.
         * <p>
         * The data stored on the terminal will be cleared, including the installed applications,
         * firmware, settings, geolocation and so on. The terminal will perform the factory reset
         * after receiving the command.
         */
        FactoryReset("FactoryReset");


        private final String val;
        TerminalPushCmd(String type) {
            this.val = type;
        }
        public String val(){
            return this.val;
        }
    }

    /**
     * The geofence type used when setting a terminal security geofence(safe-range).
     * Template mode supports P/C/B; direct center-point mode only supports P.
     */
    public enum TerminalGeoFenceType {
        CenterPoint("P"),
        CustomizeCoordinatePoint("C"),
        BoundariesGeofencing("B");

        private final String val;

        TerminalGeoFenceType(String type) {
            this.val = type;
        }

        public String val() {
            return this.val;
        }
    }
}
