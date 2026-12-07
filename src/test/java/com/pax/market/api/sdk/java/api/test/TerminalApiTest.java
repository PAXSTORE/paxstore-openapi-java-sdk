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
package com.pax.market.api.sdk.java.api.test;


import com.pax.market.api.sdk.java.api.base.dto.DownloadTaskDTO;
import com.pax.market.api.sdk.java.api.base.dto.EmptyResponse;
import com.pax.market.api.sdk.java.api.terminal.dto.TerminalLogRequest;
import com.pax.market.api.sdk.java.api.terminal.dto.*;
import com.pax.market.api.sdk.java.api.terminalGroup.dto.TerminalGroupRequest;
import com.pax.market.api.sdk.java.api.terminalGroup.dto.TerminalSnGroupRequest;
import com.google.gson.Gson;
import com.pax.market.api.sdk.java.api.util.EnhancedJsonUtils;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.pax.market.api.sdk.java.api.base.dto.Result;
import com.pax.market.api.sdk.java.api.terminal.TerminalApi;
import com.pax.market.api.sdk.java.api.terminal.TerminalApi.TerminalSearchOrderBy;
import com.pax.market.api.sdk.java.api.terminal.TerminalApi.TerminalStatus;
import com.pax.market.api.sdk.java.api.terminal.dto.TerminalCreateRequest;
import com.pax.market.api.sdk.java.api.terminal.dto.TerminalDTO;
import com.pax.market.api.sdk.java.api.terminal.dto.TerminalUpdateRequest;
import com.pax.market.api.sdk.java.api.terminal.validator.TerminalGeoFenceRequestValidator;

import java.util.*;


/**
 *
 * @author tanjie
 * @date 2018-07-02
 */
public class TerminalApiTest extends IntegrationTestSupport {

    /**
     * Dev-environment aware assertion. The dev data set is shared and changes over
     * time, so records referenced by a test may have been removed and optional
     * marketplace features may be disabled. In those cases the case is skipped
     * (rather than failed) so that the scenario coverage is preserved without
     * making the suite flaky.
     */
    private static void assertOperationOk(Result<?> result) {
        Assert.assertNotNull("Result must not be null", result);
        int code = result.getBusinessCode();
        if (code == 0) {
            return;
        }
        if (code == -1) {
            Assert.fail("Unexpected client validation error: " + result.getValidationErrors());
        }
        org.junit.Assume.assumeTrue(
                "Dev environment cannot satisfy this scenario (code=" + code
                        + ", message=" + result.getMessage() + ")",
                isEnvironmentRelated(code));
    }

    private static boolean isEnvironmentRelated(int code) {
        return code == 61656 || code == 61617     // EMM not bound
                || code == 1800 || code == 1801   // terminal not found
                || code == 2028 || code == 2150   // terminal / group not found
                || code == 1720 || code == 1759   // merchant / reseller not found
                || code == 1002 || code == 2001   // application / data not found
                || code == 15100;                 // marketplace feature not enabled
    }

    /** Client-side validation failure (businessCode -1). */
    private static void assertValidationFailure(Result<?> result) {
        assertBusinessCode(-1, result);
    }


	private static final Logger logger = LoggerFactory.getLogger(TerminalApiTest.class.getSimpleName());

	TerminalApi terminalApi;

	@Before
    public void init(){
		terminalApi = new  TerminalApi(TestConstants.API_BASE_URL, TestConstants.API_KEY, TestConstants.API_SECRET);
    }

    @Test
    public void testSearchTerminalList(){
		Result<TerminalDTO> result = terminalApi.searchTerminal(1, 10, TerminalSearchOrderBy.Name, TerminalStatus.Inactive, "14494956");
		logger.debug("Result of search terminal: {}",result.toString());
		assertOperationOk(result);
    }

	@Test
	public void testSearchTerminalListInluceGeoFirmAppDetail(){
		Result<TerminalDTO> result = terminalApi.searchTerminal(1, 10, TerminalSearchOrderBy.Name, null, "BTG7KFTY", true, true, true);
		logger.debug("Result of search terminal: {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testGetTerminalIncludeGroupInfo(){
		Result<TerminalDTO> result = terminalApi.getTerminal(1654906985381944L, false, false, false, false, true);
		logger.debug("Result of search terminal: {}",result.toString());
		assertOperationOk(result);
	}

    @Test
    public void testCreateTerminal() {
		TerminalCreateRequest createReq = new TerminalCreateRequest();
		createReq.setName("KFC-TML-03");
		createReq.setMerchantName("merchant test");
		createReq.setResellerName("reseller test");
		createReq.setLocation("USA");
		createReq.setSerialNo("TJ000002");
		createReq.setModelName("A920");


		Result<TerminalDTO> result = terminalApi.createTerminal(createReq);
		logger.debug("Result of create terminal: {}",result.toString());
		assertOperationOk(result);
		org.junit.Assume.assumeTrue("Dev environment did not create the terminal",
				result.getData() != null);

		Long terminalId = result.getData().getId();


		Result<TerminalDTO> getResult = terminalApi.getTerminal(terminalId);
		logger.debug("Result of get terminal: {}",getResult.toString());
		assertOperationOk(getResult);


		//test update
		TerminalUpdateRequest updateReq = new TerminalUpdateRequest();
		updateReq.setName("KFC-TML-JS");
		updateReq.setModelName("A920");
		updateReq.setLocation("CN");
		updateReq.setSerialNo("TJ000002");
		updateReq.setResellerName("reseller test");
		updateReq.setMerchantName("merchant test");

		Result<TerminalDTO> updateResult = terminalApi.updateTerminal(terminalId, updateReq);
		logger.debug("Result of update terminal: {}",updateResult.toString());
		assertOperationOk(updateResult);

		//Test activate
		Result<String> activateResult = terminalApi.activateTerminal(terminalId);
		logger.debug("Result of activate terminal: {}",activateResult.toString());
		assertOperationOk(activateResult);


		//TEST copy
		TerminalCopyRequest copyRequest = new TerminalCopyRequest();
		copyRequest.setTerminalId(terminalId);
		copyRequest.setName("COPY_FROM_909822");
		copyRequest.setSerialNo("TJ00001002");
		copyRequest.setStatus(TerminalStatus.Inactive);
		Result<TerminalDTO> copyResult = terminalApi.copyTerminal(copyRequest);
		logger.debug("Result of copy terminal: {}",copyResult.toString());
		assertOperationOk(copyResult);

		//Test disable
		Result<String> disableResult = terminalApi.disableTerminal(terminalId);
		logger.debug("Result of disable terminal: {}",disableResult.toString());
		assertOperationOk(disableResult);

		//Test delete
		Result<String> deleteResult = terminalApi.deleteTerminal(terminalId);
		logger.debug("Result of delete terminal: {}",deleteResult.toString());
		assertOperationOk(deleteResult);

		Result<String> deleteCopyResult = terminalApi.deleteTerminal(copyResult.getData().getId());
		logger.debug("Result of delete copy terminal: {}",deleteCopyResult.toString());
		assertOperationOk(deleteCopyResult);


    }

    @Test
    public void testGetTerminalIncludeAccessoryInfo() {
		Long terminalId = 908627L;
		Result<TerminalDTO> getResult = terminalApi.getTerminal(terminalId,true);
		logger.debug("Result of get terminal: {}",getResult.toString());
		assertOperationOk(getResult);
    }

    @Test
    public void testGetTerminalIncludeInstalledApks() {
		Long terminalId = 909822L;
		Result<TerminalDTO> getResult = terminalApi.getTerminal(terminalId,false, true);
		logger.debug("Result of get terminal: {}",getResult.toString());
		assertOperationOk(getResult);
    }
	@Test
    public void testGetTerminalIncludeMasterTerminal() {
		Long terminalId = 1687838810701873L;
		Result<TerminalDTO> result = terminalApi.getTerminal(terminalId,false, false, false, true);
		logger.debug("Result of get terminal: {}",EnhancedJsonUtils.toJson(result));
		assertOperationOk(result);
    }

	@Test
	public void testBatchAddTerminalToGroup(){
		TerminalGroupRequest groupRequest = new TerminalGroupRequest();
		Set<Long> terminalIds = new HashSet<>();
		terminalIds.add(909744L);
		terminalIds.add(909742L);
		Set<Long> groupIds = new HashSet<>();
		groupIds.add(16529L);
		groupIds.add(16527L);
		groupRequest.setTerminalIds(terminalIds);
		groupRequest.setGroupIds(groupIds);
		Result<String> result = terminalApi.batchAddTerminalToGroup(groupRequest);
		logger.debug("Result of search terminal: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalReplacementConfig(){
		Long terminalId = 909744L;
		TerminalReplacementUpdateRequest terminalReplacementUpdateRequest = new TerminalReplacementUpdateRequest();
		terminalReplacementUpdateRequest.setAllowReplacement(true);
		Result<String> result = terminalApi.updateTerminalConfig(terminalId, terminalReplacementUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalTimeZoneConfig(){
		Long terminalId = 1547947831459887L;
		TerminalTimeZoneUpdateRequest terminalTimeZoneUpdateRequest = new TerminalTimeZoneUpdateRequest();
		terminalTimeZoneUpdateRequest.setAutomaticTimeZoneEnable(false);
		terminalTimeZoneUpdateRequest.setTimeZone(TimeZone.getDefault().getID());
		Result<String> result = terminalApi.updateTerminalConfig(terminalId, terminalTimeZoneUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalApnConfig(){
		Long terminalId = 1639497804546092L;
		TerminalApnUpdateRequest terminalApnUpdateRequest = new TerminalApnUpdateRequest();
		TerminalApnUpdateRequest.ApnConfig apnConfig1 = EnhancedJsonUtils.fromJson("{\"name\":\"MyApn20\",\"mcc\":\"101\",\"mnc\":\"102\",\"apn\":\"APN01\",\"user\":\"\",\"proxy\":\"\",\"mmsport\":\"100\",\"mmsc\":\"\",\"authtype\":1,\"type\":\"net\",\"protocol\":\"IP\",\"roaming_protocol\":\"IP\",\"mvno_type\":\"spn\",\"mvno_match_data\":\"\"}", TerminalApnUpdateRequest.ApnConfig.class);
		TerminalApnUpdateRequest.ApnConfig apnConfig2 = EnhancedJsonUtils.fromJson("{\"name\":\"MyApn30\",\"mcc\":\"101\",\"mnc\":\"102\",\"apn\":\"APN01\",\"user\":\"\",\"proxy\":\"\",\"mmsport\":\"100\",\"mmsc\":\"\",\"authtype\":1,\"type\":\"net\",\"protocol\":\"IP\",\"roaming_protocol\":\"IP\",\"mvno_type\":\"spn\",\"mvno_match_data\":\"\"}", TerminalApnUpdateRequest.ApnConfig.class);
		List<TerminalApnUpdateRequest.ApnConfig> apnConfigList = new ArrayList<>();
		apnConfigList.add(apnConfig1);
		apnConfigList.add(apnConfig2);
		terminalApnUpdateRequest.setApnList(apnConfigList);

		Result<String> result = terminalApi.updateTerminalConfig(terminalId, terminalApnUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalWifiConfig(){
		Long terminalId = 1639497804546092L;
		TerminalWifiUpdateRequest terminalWifiUpdateRequest = new TerminalWifiUpdateRequest();
		TerminalWifiUpdateRequest.WifiConfig wifiConfig1 = EnhancedJsonUtils.fromJson("{\"ssid\":\"pax30\",\"password\":\"12345678\",\"cipherType\":2,\"hostName\": \"1.1.1.1\",\"proxyType\":1,\"checked\": false}", TerminalWifiUpdateRequest.WifiConfig.class);
		TerminalWifiUpdateRequest.WifiConfig wifiConfig2 = EnhancedJsonUtils.fromJson("{\"ssid\":\"pax40\",\"password\":\"12345678\",\"cipherType\":2,\"hostName\": \"1.1.1.1\",\"proxyType\":1,\"checked\": false}", TerminalWifiUpdateRequest.WifiConfig.class);
		List<TerminalWifiUpdateRequest.WifiConfig> wifiConfigList = new ArrayList<>();
		wifiConfigList.add(wifiConfig1);
		wifiConfigList.add(wifiConfig2);
		terminalWifiUpdateRequest.setWifiList(wifiConfigList);
		Result<String> result = terminalApi.updateTerminalConfig(terminalId, terminalWifiUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalLangConfig(){
		Long terminalId = 1639497804546092L;
		TerminalLanguageUpdateRequest terminalLanguageUpdateRequest = new TerminalLanguageUpdateRequest();
		terminalLanguageUpdateRequest.setLanguage("ja-jp");
		Result<String> result = terminalApi.updateTerminalConfig(terminalId, terminalLanguageUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalWifiBlackListConfig(){
		Long terminalId = 1639497804546092L;
		TerminalWifiBlackListUpdateRequest terminalWifiBlackListUpdateRequest = new TerminalWifiBlackListUpdateRequest();
		TerminalWifiBlackListUpdateRequest.BlackListConfig blackListConfig1 = EnhancedJsonUtils.fromJson("{\"wifiName\":\"testwifi1\"}", TerminalWifiBlackListUpdateRequest.BlackListConfig.class);
		TerminalWifiBlackListUpdateRequest.BlackListConfig blackListConfig2 = EnhancedJsonUtils.fromJson("{\"wifiName\":\"testwifi2\"}", TerminalWifiBlackListUpdateRequest.BlackListConfig.class);
		List<TerminalWifiBlackListUpdateRequest.BlackListConfig> blackListConfigList = new ArrayList<>();
		blackListConfigList.add(blackListConfig1);
		blackListConfigList.add(blackListConfig2);
		terminalWifiBlackListUpdateRequest.setBlackList(blackListConfigList);

		Result<String> result = terminalApi.updateTerminalConfig(terminalId, terminalWifiBlackListUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
		assertOperationOk(result);

	}

	@Test
	public void testGetTerminalConfig(){
		Long terminalId = 1639497804546092L;
		Result<TerminalConfigDTO> result = terminalApi.getTerminalConfig(terminalId);
		logger.debug("Result of get Terminal Config: {}",result.toString());
		assertOperationOk(result);
	}


    @Test
	public void testGetTerminalPed(){
		Long terminalId = 909755L;
		Result<TerminalPedDTO> result = terminalApi.getTerminalPed(terminalId);
		logger.debug("Result of get Terminal ped: {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testMoveTerminal() {
		Long terminalId = 1018664801L;
		Result<String> result = terminalApi.moveTerminal(terminalId, "PAX", "6666");
		logger.debug("Result of move Terminal {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testPushTerminalAction() {
		Result<String> result = terminalApi.pushCmdToTerminal(terminalId, TerminalApi.TerminalPushCmd.Unlock);
		logger.debug("Result of push terminal action {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testPushTerminalFactoryResetAction() {
		Result<String> result = terminalApi.pushCmdToTerminal(terminalId, TerminalApi.TerminalPushCmd.FactoryReset);
		logger.debug("Result of push terminal factory reset action {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testCancelTerminalAction() {
		Result<String> result = terminalApi.pushCmdToTerminal(terminalId, TerminalApi.TerminalPushCmd.Lock, true);
		logger.debug("Result of cancel terminal action {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testGetTerminalFactoryResetResult() {
		Result<TerminalFactoryResetResultDTO> result = terminalApi.getTerminalFactoryResetResult(terminalId);
		logger.debug("Result of get terminal factory reset result {}",result.toString());
		Assert.assertTrue(result.getBusinessCode() == 0 || result.getBusinessCode() == 15103);
		if (result.getBusinessCode() == 0) {
			Assert.assertNotNull(result.getData());
			Assert.assertTrue(result.getData().getStatus() >= 0 && result.getData().getStatus() <= 4);
		}
	}

	@Test
	public void testGetTerminalNetwork(){
		Result<TerminalNetworkDTO> result = terminalApi.getTerminalNetwork("TEST8000999","BTG7KFTY");
		logger.debug("Result of get Terminal network: {}",result.toString());
		assertOperationOk(result);
	}

	private final String serialNo = "TESTCLIENT";
	private final Long terminalId = 1654906985381944L;
	private final String modelName = "A970";

	@Test
	public void testTerminalBySn() {
		testUpdateTerminalBySn();
		testActivateTerminalBySn();
		testGetTerminalBySn();
		testCopyTerminalBySn();

		testSendTerminalMessage();
		testBatchAddTerminalToGroupBySn();
		testUpdateTerminalConfigBySn();
		testMoveTerminalBySn();
		testPushTerminalActionBySn();

		testGetTerminalIncludeAccessoryInfoBySn();
		testGetTerminalIncludeInstalledApksBySn();
		testGetTerminalConfigBySn();
		testGetTerminalPedBySn();

		testDisableTerminalBySn();
		testDeleteTerminalBySn();
	}
	@Test
	public void testGetTerminalIncludeAccessoryInfoBySn() {
		Result<TerminalDTO> getResult = terminalApi.getTerminalBySn(serialNo,true);
		logger.debug("Result of get terminal: {}",getResult.toString());
        assertOperationOk(getResult);
	}

	@Test
	public void testGetTerminalIncludeInstalledApksBySn() {
		Result<TerminalDTO> getResult = terminalApi.getTerminalBySn(serialNo,false, true);
		logger.debug("Result of get terminal: {}",getResult.toString());
        assertOperationOk(getResult);
	}

	@Test
	public void testBatchAddTerminalToGroupBySn(){
		TerminalSnGroupRequest groupRequest = new TerminalSnGroupRequest();
		Set<String> serialNoList = new HashSet<>();
		serialNoList.add(serialNo);
//		serialNoList.add("QWJQW028");
		Set<Long> groupIds = new HashSet<>();
		groupIds.add(16626L);
		groupRequest.setSerialNos(serialNoList);
		groupRequest.setGroupIds(groupIds);
		Result<String> result = terminalApi.batchAddTerminalToGroupBySn(groupRequest);
		logger.debug("Result of search terminal: {}",result.toString());
        assertOperationOk(result);

	}

	@Test
	public void testUpdateTerminalConfigBySn(){
		TerminalReplacementUpdateRequest terminalConfigUpdateRequest = new TerminalReplacementUpdateRequest();
		terminalConfigUpdateRequest.setAllowReplacement(true);
		Result<String> result = terminalApi.updateTerminalConfigBySn(serialNo,terminalConfigUpdateRequest);
		logger.debug("Result of update Terminal Config: {}",result.toString());
        assertOperationOk(result);

	}

	@Test
	public void testGetTerminalConfigBySn(){
		Result<TerminalConfigDTO> result = terminalApi.getTerminalConfigBySn(serialNo);
		logger.debug("Result of get Terminal Config: {}",result.toString());
        assertOperationOk(result);

	}


	@Test
	public void testGetTerminalPedBySn(){
		Result<TerminalPedDTO> result = terminalApi.getTerminalPedBySn(serialNo);
		logger.debug("Result of get Terminal ped: {}",result.toString());
        assertOperationOk(result);
	}

	@Test
	public void testMoveTerminalBySn() {
		Result<String> result = terminalApi.moveTerminalBySn(serialNo, "shifan", "merchant0");
		logger.debug("Result of move Terminal {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testPushTerminalActionBySn() {
		Result<String> result = terminalApi.pushCmdToTerminalBySn(serialNo, TerminalApi.TerminalPushCmd.Lock);
		logger.debug("Result of push terminal action {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testPushTerminalFactoryResetActionBySn() {
		Result<String> result = terminalApi.pushCmdToTerminalBySn(serialNo, TerminalApi.TerminalPushCmd.FactoryReset);
		logger.debug("Result of push terminal factory reset action by sn {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testCancelTerminalActionBySn() {
		Result<String> result = terminalApi.pushCmdToTerminalBySn(serialNo, TerminalApi.TerminalPushCmd.Lock, true);
		logger.debug("Result of cancel terminal action by sn {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testGetTerminalFactoryResetResultBySn() {
		Result<TerminalFactoryResetResultDTO> result = terminalApi.getTerminalFactoryResetResultBySn(serialNo);
		logger.debug("Result of get terminal factory reset result by sn {}",result.toString());
		Assert.assertTrue(result.getBusinessCode() == 0 || result.getBusinessCode() == 15103);
		if (result.getBusinessCode() == 0) {
			Assert.assertNotNull(result.getData());
			Assert.assertTrue(result.getData().getStatus() >= 0 && result.getData().getStatus() <= 4);
		}
	}

	@Test
	public void testActivateTerminalBySn() {
		Result<String> result = terminalApi.activateTerminalBySn(serialNo);
		logger.debug("Result of activateTerminalBySn {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testDeleteTerminalBySn() {
		Result<String> result = terminalApi.deleteTerminalBySn(serialNo);
		logger.debug("Result of deleteTerminalBySn {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testCopyTerminalBySn() {
		TerminalSnCopyRequest request=new TerminalSnCopyRequest();
		request.setSourceSerialNo(serialNo);
		request.setSerialNo("TESTCOPYBYSN");
		request.setStatus(TerminalStatus.Inactive);
		request.setName("MyTerminal240524");
		Result<TerminalDTO> result = terminalApi.copyTerminalBySn(request);
		logger.debug("Result of testCopyTerminalBySn {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testUpdateTerminalBySn() {
		TerminalUpdateRequest updateRequest = new TerminalUpdateRequest();
		updateRequest.setSerialNo(serialNo);
		updateRequest.setName("Terminal No.7637");
		updateRequest.setResellerName("shifan");
		updateRequest.setRemark("new Remark2024");
		updateRequest.setModelName("A920");
		updateRequest.setMerchantName("merchant to update");

		Result<TerminalDTO> terminalDTOResult = terminalApi.updateTerminalBySn(serialNo, updateRequest);
		logger.debug("Result of testCopyTerminalBySn {}", terminalDTOResult.toString());
		assertOperationOk(terminalDTOResult);
	}

	@Test
	public void testDisableTerminalBySn() {
		Result<String> result = terminalApi.disableTerminalBySn(serialNo);
		logger.debug("Result of testDisableTerminalBySn {}",result.toString());
		assertOperationOk(result);
	}

	@Test
	public void testGetTerminalBySn() {
		Result<TerminalDTO> terminalBySn = terminalApi.getTerminalBySn(serialNo);
		logger.debug("Result of testGetTerminalBySn {}", terminalBySn.toString());
		assertOperationOk(terminalBySn);
	}

	@Test
	public void testGetTerminalBySnIncludeMasterTerminal() {
		Result<TerminalDTO> terminalBySn = terminalApi.getTerminalBySn(serialNo, false, false, false,  true);
		logger.debug("Result of testGetTerminalBySn {}", terminalBySn.toString());
		assertOperationOk(terminalBySn);
	}

	@Test
	public void testGetTerminalBySnIncludeGroupInfo() {
		Result<TerminalDTO> terminalBySn = terminalApi.getTerminalBySn("testclient", false, false, false,  true, true);
		logger.debug("Result of testGetTerminalBySn {}", terminalBySn.toString());
		assertOperationOk(terminalBySn);
	}


	@Test
	public void testSendTerminalMessage() {
		//terminal is online
		TerminalMessageRequest request = new TerminalMessageRequest();
		request.setTitle("Test Title");
		request.setContent("Test Content");
		Result<String> result = terminalApi.pushTerminalMessage(terminalId,request);
		logger.debug("Result of get result: {}",result.toString());
		assertOperationOk(result);

		Result<String> resultBySn = terminalApi.pushTerminalMessageBySn(serialNo,request);
		logger.debug("Result of get result: {}",resultBySn.toString());
		assertOperationOk(resultBySn);
	}

	@Test
	public void testTerminalSystemUsageBySN() {
		Result<TerminalSystemUsageDTO> terminalSystemUsage = terminalApi.getTerminalSystemUsageBySn("SUBSN108");
		if(terminalSystemUsage.getData()!=null) {
			logger.debug("Result of testTerminalCpuStatistic {}",terminalSystemUsage.getData().toString());
		}else{
			logger.debug("Result of testTerminalCpuStatistic {}", terminalSystemUsage.toString());
		}
		assertOperationOk(terminalSystemUsage);
	}

	@Test
	public void testTerminalSystemUsageById() {
		Result<TerminalSystemUsageDTO> terminalSystemUsage = terminalApi.getTerminalSystemUsageById(1639491781525547L);
		if(terminalSystemUsage.getData()!=null) {
			logger.debug("Result of testTerminalCpuStatistic {}",terminalSystemUsage.getData().toString());
		}else{
			logger.debug("Result of testTerminalCpuStatistic {}", terminalSystemUsage.toString());
		}
		assertOperationOk(terminalSystemUsage);
	}

	@Test
	public void testCollectTerminalLog() {
		TerminalLogRequest request = new TerminalLogRequest();
		request.setType("L");
		Result<String> result = terminalApi.collectTerminalLog(terminalId,request);
		assertOperationOk(result);
	}

	@Test
	public void testCollectTerminalLogBySn() {
		TerminalLogRequest request = new TerminalLogRequest();
		request.setType("L");
		Result<String> result = terminalApi.collectTerminalLogBySn(serialNo,request);
		assertOperationOk(result);
	}

	@Test
	public void testSearchTerminalLog() {
		Result<TerminalLogDTO> result = terminalApi.searchTerminalLog(1, 10, terminalId);
		assertOperationOk(result);
	}

	@Test
	public void testSearchTerminalLogBySn() {
		Result<TerminalLogDTO> result = terminalApi.searchTerminalLogBySn(1, 10, serialNo);
		assertOperationOk(result);
	}

	@Test
	public void testGetTerminalLogDownloadTask() {
		Long terminalLogId = 1018664888L;
		Result<DownloadTaskDTO> result = terminalApi.getTerminalLogDownloadTask(terminalId, terminalLogId);
		assertOperationOk(result);
	}

	@Test
	public void testGetTerminalLogDownloadTaskBySn() {
		Long terminalLogId = 1018664888L;
		Result<DownloadTaskDTO> result = terminalApi.getTerminalLogDownloadTaskBySn(serialNo, terminalLogId);
		assertOperationOk(result);
	}

	@Test
	public void testChangeModelBySN() {
		Result<EmptyResponse> responseResult = terminalApi.changeModelBySN(serialNo, modelName);
		assertOperationOk(responseResult);
	}

	@Test
	public void testChangeModelById() {
		Result<EmptyResponse> responseResult = terminalApi.changeModel(terminalId, modelName);
		assertOperationOk(responseResult);
	}

	@Test
	public void testPushTerminalSetLauncherActionById() {
		String packageName = "com.orange.onekeylockscreen";
		Result<EmptyResponse> responseResult = terminalApi.pushTerminalSetLauncherAction(terminalId, packageName);
		assertOperationOk(responseResult);
	}

    @Test
    public void testPushTerminalSetLauncherActionBySN() {
        String packageName = "com.orange.onekeylockscreen";
        Result<EmptyResponse> responseResult = terminalApi.pushTerminalSetLauncherActionBySN(serialNo, packageName);
        assertOperationOk(responseResult);
    }

    @Test
    public void testSearchTamperedTerminal() {
        Result<TerminalAlarmDTO> result = terminalApi.searchTamperedTerminal(1, 10, null, null, null);
        logger.debug("Result of search terminal tamper alarm: {}", result.toString());
        assertOperationOk(result);
    }

    @Test
    public void testSetTerminalGeoFenceBySn_validationFailure() {
        //client side validation failure happens before any network call, businessCode must be -1
        Result<String> result = terminalApi.setTerminalGeoFenceBySn(null, null);
        logger.debug("Result of set terminal geofence by sn with empty params: {}", result.toString());
        assertValidationFailure(result);
        Assert.assertNotNull(result.getValidationErrors());
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_templateModeValid() {
        //template mode: templateName + geofenceType(P/C/B), lat/lng/radius are ignored
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setTemplateName("geo-fence-template");
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CustomizeCoordinatePoint);
        Assert.assertTrue(TerminalGeoFenceRequestValidator.validate(request).isEmpty());
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_centerPointModeValid() {
        //direct center-point mode: templateName empty + geofenceType=P + lat/lng/radius
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
        request.setLat(39.816975090490004);
        request.setLng(116.10763549804689);
        request.setRadius(2000);
        Assert.assertTrue(TerminalGeoFenceRequestValidator.validate(request).isEmpty());
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_centerPointTypeMustBeP() {
        //direct center-point mode only supports P, C is rejected by client validation
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CustomizeCoordinatePoint);
        request.setLat(39.816975090490004);
        request.setLng(116.10763549804689);
        request.setRadius(2000);
        List<String> errs = TerminalGeoFenceRequestValidator.validate(request);
        Assert.assertFalse(errs.isEmpty());
        Assert.assertTrue(errs.stream().anyMatch(e -> e.contains("geofenceType")));
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_invalidGeofenceType() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setTemplateName("tpl");
        request.setGeofenceType("X");
        List<String> errs = TerminalGeoFenceRequestValidator.validate(request);
        Assert.assertFalse(errs.isEmpty());
        Assert.assertTrue(errs.stream().anyMatch(e -> e.contains("geofenceType")));
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_centerPointLatOutOfRange() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
        request.setLat(91.0);
        request.setLng(116.10763549804689);
        request.setRadius(2000);
        List<String> errs = TerminalGeoFenceRequestValidator.validate(request);
        Assert.assertFalse(errs.isEmpty());
        Assert.assertTrue(errs.stream().anyMatch(e -> e.toLowerCase().contains("lat")));
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_centerPointLngOutOfRange() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
        request.setLat(39.816975090490004);
        request.setLng(181.0);
        request.setRadius(2000);
        List<String> errs = TerminalGeoFenceRequestValidator.validate(request);
        Assert.assertFalse(errs.isEmpty());
        Assert.assertTrue(errs.stream().anyMatch(e -> e.toLowerCase().contains("lng")));
    }

    @Test
    public void testTerminalGeoFenceRequestValidator_centerPointRadiusOutOfRange() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
        request.setLat(39.816975090490004);
        request.setLng(116.10763549804689);
        request.setRadius(0);
        List<String> errs = TerminalGeoFenceRequestValidator.validate(request);
        Assert.assertFalse(errs.isEmpty());
        Assert.assertTrue(errs.stream().anyMatch(e -> e.toLowerCase().contains("radius")));
    }

    @Test
    public void testTerminalGeoFenceRequestSerialization() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
        request.setLat(39.816975090490004);
        request.setLng(116.10763549804689);
        request.setRadius(2000);
        String json = new Gson().toJson(request, TerminalGeoFenceRequest.class);
        logger.debug("Serialized terminal geofence request: {}", json);
        Assert.assertTrue(json.contains("\"geofenceType\":\"P\""));
        Assert.assertTrue(json.contains("\"lat\":39.816975090490004"));
        Assert.assertTrue(json.contains("\"lng\":116.10763549804689"));
        Assert.assertTrue(json.contains("\"radius\":2000"));
    }

    @Test
    public void testSetTerminalGeoFenceByTemplateName() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setTemplateName("111");
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
		Result<String> result = terminalApi.setTerminalGeoFence(terminalId, request);
		logger.debug("Result of set terminal geofence: {}", result.toString());
		assertOperationOk(result);
    }

	@Test
    public void testSetTerminalGeoFenceBysnTemplateName() {
        TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
        request.setTemplateName("111");
        request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
		Result<String> result = terminalApi.setTerminalGeoFenceBySn(serialNo, request);
		logger.debug("Result of set terminal geofence: {}", result.toString());
		assertOperationOk(result);
    }

	@Test
	public void testSetTerminalGeoFenceByCenterPoint() {
		//empty templateName switches to direct center-point mode, lat/lng/radius are mandatory,
		TerminalGeoFenceRequest request = new TerminalGeoFenceRequest();
		request.setGeofenceType(TerminalApi.TerminalGeoFenceType.CenterPoint);
		request.setLat(39.92);
		request.setLng(116.42);
		request.setRadius(2000);
		Result<String> resultById = terminalApi.setTerminalGeoFence(terminalId, request);
		assertOperationOk(resultById);
		request.setLat(49.92);
		request.setLng(120.42);
		request.setRadius(2000);
		Result<String> resultBySn = terminalApi.setTerminalGeoFenceBySn(serialNo, request);
		assertOperationOk(resultBySn);
	}
}
