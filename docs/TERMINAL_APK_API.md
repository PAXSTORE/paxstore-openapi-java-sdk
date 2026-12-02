## TerminalApk API

All the push apk to terminal related APIs are encapsulated in the class *
com.pax.market.api.sdk.java.api.terminalApk.TerminalApkApi*.

**Constructors of TerminalApkApi**

```
public TerminalApkApi(String baseUrl, String apiKey, String apiSecret);
```

**Constructor parameters description**

| Name      | Type   | Description                                                                                               |
|:----------|:-------|:----------------------------------------------------------------------------------------------------------|
| baseUrl   | String | the base url of REST API                                                                                  |
| apiKey    | String | the apiKey of marketplace, get this key from PAXSTORE admin console, refer to chapter Apply access rights |
| apiSecret | String | apiSecret, get api secret from PAXSTORE admin console, refer to chapter Apply access rights               |

### Push apk

Push apk API allow the third party system push a apk to terminal. And max request data size is 5MB.

**API**

```
public Result<TerminalApkDTO> createTerminalApk(CreateTerminalApkRequest createTerminalApkRequest)
```

**Input parameter(s) description**

| Parameter Name           | Type                     | Nullable | Description                                           |
|:-------------------------|:-------------------------|:---------|:------------------------------------------------------|
| createTerminalApkRequest | CreateTerminalApkRequest | false    | The create request object. The structure shows below. |

Structure of class TerminalCreateRequest

| Property Name             | Type                  | Nullable | Description                                                                                                                                                                                                                                                                                                                                         |
|:--------------------------|:----------------------|:---------|:----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| tid                       | String                | true     | The tid of terminal                                                                                                                                                                                                                                                                                                                                 |
| serialNo                  | String                | true     | The serial number of terminal                                                                                                                                                                                                                                                                                                                       |
| packageName               | String                | false    | The package name which indicate the application you want to push to the terminal                                                                                                                                                                                                                                                                    |
| version                   | String                | true     | The version name of application which you want to push, if it is blank API will use the latest version                                                                                                                                                                                                                                              |
| templateName              | String                | true     | The template file name of paramter application. The template file name can be found in the detail of the parameter application. If user want to push more than one template the please use &#124; to concact the different template file names like tempate1.xml&#124;template2.xml&#124;template3.xml, the max size of template file names is 10.  |
| parameters                | Map\<String, String\> | false    | The parameter key and value, the key the PID in template                                                                                                                                                                                                                                                                                            |
| base64FileParameters      | List\<FileParameter\> | false    | The parameter of file type, the max counter of file type parameter is 10, and the max size of each parameter file is 500kb                                                                                                                                                                                                                          |
| pushTemplateName          | String                | true     | The push template name                                                                                                                                                                                                                                                                                                                              |
| inheritPushHistory        | Boolean               | true     | Whether to inherit the latest success push history parameters, inherited parameter values have lower priority than passed-in parameter values                                                                                                                                                                                                       |
| forceUpdate               | Boolean               | true     | Whether to force the app to update                                                                                                                                                                                                                                                                                                                  |
| wifiOnly                  | Boolean               | true     | Whether to download over Wi-Fi or Cable network only, don’t allow to download over the cellular network                                                                                                                                                                                                                                             |
| effectiveTime             | Date                  | true     | The time when to start the push task                                                                                                                                                                                                                                                                                                                |
| expiredTime               | Date                  | true     | The time when to stop the push task                                                                                                                                                                                                                                                                                                                 |
| installStartTime          | String                | true     | The daily start time for installation, in HH:mm format                                                                                                                                                                                                                                                                                              |
| installEndTime            | String                | true     | The daily end time for installation, in HH:mm format                                                                                                                                                                                                                                                                                                |
| installWeeklyDay          | String                | true     | Days of the week for installation: Sunday=1, Monday=2, ..., Saturday=7; multiple days separated by ','                                                                                                                                                                                                                                              |
| validateUndefinedParameter  | Boolean               | true     | Whether to validate undefined parameters                                                                                                                                                                                                                                                                                                              |
| launcher                   | Boolean               | true     | Whether to set the app as the terminal default launcher                                                                                                                                                                                                                                                                                             |

Note: installStartTime and installEndTime are in HH:mm format (e.g. 08:30). installWeeklyDay uses 1 for Sunday through 7 for Saturday (1=Sunday, 2=Monday, 3=Tuesday, 4=Wednesday, 5=Thursday, 6=Friday, 7=Saturday), and multiple days are separated by ',' (e.g. 1,3,7).

Structure of class FileParameter

| Property Name | Type   | Nullable | Description                                             |
|:--------------|:-------|:---------|:--------------------------------------------------------|
| pid           | String | true     | The PID in template                                     |
| fileName      | String | true     | The parameter of file type, file name containing suffix |
| fileData      | String | true     | The parameter of file type, file base64 data            |

Note: tid and serialNo cannot be empty at same time.

**Sample codes**

```
TerminalApkApi terminalApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
CreateTerminalApkRequest createTerminalApkRequest = new CreateTerminalApkRequest();
createTerminalApkRequest.setTid("ABC09098989");
createTerminalApkRequest.setPackageName("com.baidu.map");
createTerminalApkRequest.setInstallStartTime("08:30");
createTerminalApkRequest.setInstallEndTime("18:00");
createTerminalApkRequest.setInstallWeeklyDay("1,3,7");
createTerminalApkRequest.setTemplateName("template_map");
Map<String, String> parameters = new HashMap<String, String>();
parameters.put("PID.locationCode", "cn_js_sz");
parameters.put("PID.showtraffic", "true");
FileParameter fileParameter = new FileParameter();
fileParameter.setPid("PID.cardBinFile");
fileParameter.setFileName("cardBinFile.jpeg");
fileParameter.setFileData("data:image/jpeg;base64,/9j/4AAQSkZJR==");
List<FileParameter> base64FileParameters = new ArrayList<>();
base64FileParameters.add(fileParameter);
createTerminalApkRequest.setBase64FileParameters(base64FileParameters);
createTerminalApkRequest.setParameters(parameters);
terminalApkApi.createTerminalApk(createTerminalApkRequest);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["The property serialNo and tid in createTerminalApkRequest cannot be blank at same time!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 2028,
	"message": "TerminalApk not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0,
	"data": {
    	"id": 51741,	
    }
}
```

**Possible validation errors**

> <font color=red>Parameter createTerminalApkRequest cannot be null!</font>  
> <font color=red>The property parameters of createTerminalApkRequest cannot be empty!</font>  
> <font color=red>The property serialNo and tid in createTerminalApkRequest cannot be blank at same time!</font>  
> <font color=red>packageName:may not be empty</font>  
> <font color="red">The max size of template names is 10!</font>  
> <font color=red>Exceed max counter (10) of file type parameters!</font>  
> <font color=red>Exceed max size (500kb) per file type parameters!</font>


**Possible business codes**

| Business Code | Message                                             | Description                                    |
|:--------------|:----------------------------------------------------|:-----------------------------------------------|
| 2028          | Terminal not found                                  | Please check the value of tid or serialNo      |
| 2029          | Apk not found                                       | Cannot find apk by packagename and version     |
| 2030          | Parameter template not found                        | The given template name(s) not exist in system |
| 2039          | Tid mismatch with serialNo                          | Please check the value of tid and serialNo     |
| 13100         | Invalid application parameter variables             ||
| 2026          | Tid and serialNo cannot empty at same time          ||
| 2027          | Package name cannot be empty                        ||
| 2001          | Terminal app not found                              ||
| 2000          | Terminal app status is invalid                      ||
| 9306          | App is not available                                ||
| 2022          | Same version of pending terminal app already exists ||
| 2023          | Same version of active terminal app already exists  ||
| 1905          | Terminal task app parameter is invalid              ||
| 13100         | Invalid application parameter variables             ||
| 1111          | Selected parameter templates exceeded the max limit ||
| 2031          | Template name cannot be empty                       | &nbsp;                                         |
### Push apk with partial parameters

Push apk API allow the third party system push a apk of partial params to terminal. And max request data size is 5MB.

**API**

```
public Result<TerminalApkDTO> createTerminalApkWithPartialParams(CreateTerminalApkPartialParamRequest createTerminalApkRequest)
```

**Input parameter(s) description**

| Parameter Name           | Type                                 | Nullable | Description                                           |
|:-------------------------|:-------------------------------------|:---------|:------------------------------------------------------|
| createTerminalApkRequest | CreateTerminalApkPartialParamRequest | false    | The create request object. The structure shows below. |

Structure of class CreateTerminalApkPartialParamRequest

| Property Name              | Type                  | Nullable | Description                                                                                                                                                                                                                                                                                                                                        |
|:---------------------------|:----------------------|:---------|:---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| tid                        | String                | true     | The tid of terminal                                                                                                                                                                                                                                                                                                                                |
| serialNo                   | String                | true     | The serial number of terminal                                                                                                                                                                                                                                                                                                                      |
| packageName                | String                | false    | The package name which indicate the application you want to push to the terminal                                                                                                                                                                                                                                                                   |
| version                    | String                | true     | The version name of application which you want to push, if it is blank API will use the latest version                                                                                                                                                                                                                                             |
| templateName               | String                | true     | The template file name of paramter application. The template file name can be found in the detail of the parameter application. If user want to push more than one template the please use &#124; to concact the different template file names like tempate1.xml&#124;template2.xml&#124;template3.xml, the max size of template file names is 10. |
| parameters                 | Map\<String, String\> | false    | The parameter key and value, the key the PID in template                                                                                                                                                                                                                                                                                           |
| base64FileParameters       | List\<FileParameter\> | false    | The parameter of file type, the max counter of file type parameter is 10, and the max size of each parameter file is 500kb                                                                                                                                                                                                                         |
| pushTemplateName           | String                | true     | The push template name                                                                                                                                                                                                                                                                                                                             |
| inheritPushHistory         | Boolean               | true     | Whether to inherit the latest success push history parameters, inherited parameter values have lower priority than passed-in parameter values                                                                                                                                                                                                      |
| forceUpdate                | Boolean               | true     | Whether to force the app to update                                                                                                                                                                                                                                                                                                                 |
| wifiOnly                   | Boolean               | true     | Whether to download over Wi-Fi or Cable network only, don’t allow to download over the cellular network                                                                                                                                                                                                                                            |
| effectiveTime              | Date                  | true     | The time when to start the push task                                                                                                                                                                                                                                                                                                               |
| expiredTime                | Date                  | true     | The time when to stop the push task                                                                                                                                                                                                                                                                                                                |
| installStartTime           | String                | true     | The daily start time for installation, in HH:mm format                                                                                                                                                                                                                                                                                             |
| installEndTime             | String                | true     | The daily end time for installation, in HH:mm format                                                                                                                                                                                                                                                                                               |
| installWeeklyDay           | String                | true     | Days of the week for installation: Sunday=1, Monday=2, ..., Saturday=7; multiple days separated by ','                                                                                                                                                                                                                                             |
| partialPid                 | String                | false    | The parameter pid which you want to push, split by ','                                                                                                                                                                                                                                                                                             |
| validateUndefinedParameter | Boolean               | true     | Whether to validate undefined parameters                                                                                                                                                                                                                                                                                                           |

Note: installStartTime and installEndTime are in HH:mm format (e.g. 08:30). installWeeklyDay uses 1 for Sunday through 7 for Saturday (1=Sunday, 2=Monday, 3=Tuesday, 4=Wednesday, 5=Thursday, 6=Friday, 7=Saturday), and multiple days are separated by ',' (e.g. 1,3,7).

Structure of class FileParameter

| Property Name | Type   | Nullable | Description                                             |
|:--------------|:-------|:---------|:--------------------------------------------------------|
| pid           | String | true     | The PID in template                                     |
| fileName      | String | true     | The parameter of file type, file name containing suffix |
| fileData      | String | true     | The parameter of file type, file base64 data            |

Note: tid and serialNo cannot be empty at same time.

**Sample codes**

```
TerminalApkApi terminalApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
CreateTerminalApkPartialParamRequest createTerminalApkRequest = new CreateTerminalApkPartialParamRequest();
createTerminalApkRequest.setTid("ABC09098989");
createTerminalApkRequest.setPackageName("com.baidu.map");
createTerminalApkRequest.setTemplateName("template_map");
Map<String, String> parameters = new HashMap<String, String>();
parameters.put("PID.locationCode", "cn_js_sz");
parameters.put("PID.showtraffic", "true");
FileParameter fileParameter = new FileParameter();
fileParameter.setPid("PID.cardBinFile");
fileParameter.setFileName("cardBinFile.jpeg");
fileParameter.setFileData("data:image/jpeg;base64,/9j/4AAQSkZJR==");
List<FileParameter> base64FileParameters = new ArrayList<>();
base64FileParameters.add(fileParameter);
createTerminalApkRequest.setBase64FileParameters(base64FileParameters);
createTerminalApkRequest.setParameters(parameters);
createTerminalApkRequest.setPartialPid("pid1,pid2");
terminalApkApi.createTerminalApkWithPartialParams(createTerminalApkRequest);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["The property serialNo and tid in createTerminalApkRequest cannot be blank at same time!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 2028,
	"message": "TerminalApk not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0,
	"data": {
    	"id": 51741,	
    }
}
```

**Possible validation errors**

> <font color=red>Parameter createTerminalApkRequest cannot be null!</font>  
> <font color=red>The property parameters of createTerminalApkRequest cannot be empty!</font>  
> <font color=red>The property serialNo and tid in createTerminalApkRequest cannot be blank at same time!</font>  
> <font color=red>packageName:may not be empty</font>  
> <font color="red">The max size of template names is 10!</font>  
> <font color=red>Exceed max counter (10) of file type parameters!</font>  
> <font color=red>Exceed max size (500kb) per file type parameters!</font>


**Possible business codes**

| Business Code | Message                                                | Description                                    |
|:--------------|:-------------------------------------------------------|:-----------------------------------------------|
| 2028          | Terminal not found                                     | Please check the value of tid or serialNo      |
| 2029          | Apk not found                                          | Cannot find apk by packagename and version     |
| 2030          | Parameter template not found                           | The given template name(s) not exist in system |
| 2039          | Tid mismatch with serialNo                             | Please check the value of tid and serialNo     |
| 13100         | Invalid application parameter variables                ||
| 2026          | Tid and serialNo cannot empty at same time             ||
| 2027          | Package name cannot be empty                           ||
| 2001          | Terminal app not found                                 ||
| 2000          | Terminal app status is invalid                         ||
| 9306          | App is not available                                   ||
| 2022          | Same version of pending terminal app already exists    ||
| 2023          | Same version of active terminal app already exists     ||
| 1905          | Terminal task app parameter is invalid                 ||
| 13100         | Invalid application parameter variables                ||
| 1111          | Selected parameter templates exceeded the max limit    ||
| 3100          | The marketplace doesn't support parameter partial push ||
| 1276          | APK base type is must parameters app                   ||
| 2031          | Template name cannot be empty                          | &nbsp;                                         |

### Search apk push history

The search apk push history API allows third party system to search pushed apks to the specified terminal by page.

<font color=red>tips：</font> Compatible with older versions, returns Status : A(Active) when the status parameter is C(Completed)  

**API**

```
public Result<TerminalApkDTO> searchTerminalApk(int pageNo, int pageSize, SearchOrderBy orderBy,
                                                    String terminalTid, String appPackageName, PushStatus status)
                                                    
public Result<TerminalApkDTO> searchTerminalApk(int pageNo, int pageSize, SearchOrderBy orderBy,
                                                    String terminalTid, String appPackageName, PushStatus status,
                                                    List<String> pidList)
                                                    
public Result<TerminalApkDTO> searchTerminalApk(int pageNo, int pageSize, SearchOrderBy orderBy,
                                                    String terminalTid, String appPackageName, PushStatus status,
                                                    String serialNo,
                                                    List<String> pidList)
```

**Input parameter(s) description**

| Name           | Type          | Nullable | Description                                                  |
| :------------- | :------------ | :------- | :----------------------------------------------------------- |
| pageNo         | int           | false    | page number, value must >=1                                  |
| pageSize       | int           | false    | the record number per page, range is 1 to 100                |
| orderBy        | SearchOrderBy | true     | the sort order by field name, if this parameter is null the search result will order by created date descend. The value of this parameter can be one of SearchOrderBy.CreatedDate_desc and SearchOrderBy.CreatedDate_asc. |
| terminalTid    | String        | true     | search filter by terminal tid                                |
| appPackageName | String        | true     | search filter by app packageName                             |
| status         | PushStatus    | true     | the push status<br/> the value can be PushStatus.Active, PushStatus.Suspend, PushStatus.Completed |
| serialNo       | String        | true     | search filter by terminal serialNo                           |
| pidList        | List<String>  | true     | TerminalApkParamDTO.ConfiguredParameters will be returned based on PID |

**Sample codes**

```
TerminalApkApi terminalApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
String terminalTid = "LNFAJ1HC";
String testPackageName = "com.orange.onekeylockscreen";

Result<TerminalApkDTO> result = terminalApkApi.searchTerminalApk(1,1,SearchOrderBy.CreatedDate_desc,
                                terminalTid, testPackageName, PushStatus.Active);

List<String> pidList = new ArrayList<>();
pidList.add("sys_F2_pid3");
Result<TerminalApkDTO> result = terminalApkApi.searchTerminalApk(1,1,TerminalApkApi.SearchOrderBy.CreatedDate_desc,terminalTid, testPackageName, TerminalApkApi.PushStatus.Active, pidList);

String serialNo= "TESTCLIENT";
Result<TerminalApkDTO> result = terminalApkApi.searchTerminalApk(1,1,TerminalApkApi.SearchOrderBy.CreatedDate_desc,
                null, testPackageName, TerminalApkApi.PushStatus.Active, serialNo, pidList);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["The property serialNo and tid in request cannot be blank at same time!"]
}
```

**Successful sample result**

```
{
    "businessCode": 0,
    "rateLimit": "3000",
    "rateLimitRemain": "2998",
    "rateLimitReset": "1751097758456",
    "pageInfo": {
        "pageNo": 1,
        "limit": 1,
        "totalCount": 12,
        "hasNext": true,
        "dataSet": [
            {
                "id": 13411,
                "terminalSN": "TESTCLIENT",
                "apkPackageName": "com.orange.onekeylockscreen",
                "apkVersionCode": 257,
                "apkVersionName": "2.5.7",
                "activatedDate": 1750663292000,
                "forceUpdate": false,
                "wifiOnly": false,
                "effectiveTime": 1750663260000,
                "installStartTime": "08:30:00",
                "installEndTime": "18:00:00",
                "installWeeklyDay": "1,3,7",
                "status": "A",
                "actionStatus": 2,
                "actionTime": 1750663329000,
                "errorCode": 0,
                "terminalApkParam": {
                    "paramTemplateName": "LocalUploadTest.xml",
                    "actionStatus": 2,
                    "errorCode": 0,
                    "configuredParameters": {
                        "pid3": "99"
                    }
                }
            }
        ]
    }
}
```

The type in dataSet is TerminalApkDTO. And the structure like below.

| Name             | Type                | Description                                                                   |
| :--------------- | :------------------ |:------------------------------------------------------------------------------|
| id               | Long                | the id of terminal apk                                                        |
| apkPackageName   | String              | the packageName of apk                                                        |
| apkVersionName   | String              | the version name of apk                                                       |
| apkVersionCode   | Long                | the version code of apk                                                       |
| terminalSN       | String              | the serialNo of terminal                                                      |
| status           | String              | the status of terminal apk, value can be one of A(Active) and S(Suspend)      |
| actionStatus     | String              | the action status, please refer to [Action Status](APPENDIX.md#action-status) |
| installStartTime | String              | the daily install start time, in HH:mm:ss format                              |
| installEndTime   | String              | the daily install end time, in HH:mm:ss format                                |
| installWeeklyDay | String              | the days for installation: 1=Sunday, ..., 7=Saturday, separated by ','        |
| terminalApkParam | TerminalApkParamDTO | the apk parameter task information                                            |

The type in dataSet is TerminalApkParamDTO. And the structure like below.

| Name                 | Type                | Description                                                  |
| :------------------- | :------------------ | :----------------------------------------------------------- |
| paramTemplateName    | String              | The param template name                                      |
| actionStatus         | int                 | the action status, please refer to  [Action Status](APPENDIX.md#user-content-action-status) |
| errorCode            | int                 | the action error code, please refer to  [Action Error](APPENDIX.md#action-error-codes) |
| configuredParameters | Map<String, String> | the apk parameter                                            |

**Possible client validation errors**

> <font color=red>pageNo:must be greater than or equal to 1</font>   
> <font color=red>pageSize:must be greater than or equal to 1</font>   
> <font color=red>pageSize:must be less than or equal to 100</font>

### Get push apk history by id

Get terminal push apk history by id.

**API**

```
public Result<TerminalApkDTO> getTerminalApk(Long terminalApkId);
public Result<TerminalApkDTO> getTerminalApk(Long terminalApkId, List<String> pidList);
```

**Input parameter(s) description**

| Parameter Name | Type | Nullable | Description                                    |
|:---------------|:-----|:---------|:-----------------------------------------------|
| terminalApkId  | Long | false    | the id of terminalApk                          |
| pidList        | List | true     | the pid of the configured parameters to return |

**Sample codes**

```
TerminalApkApi terminalApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
Result<TerminalApkDTO> result = terminalApkApi.getTerminalApk(17850L);

List<String> pidList = new ArrayList<>();
pidList.add("sys.cap.test01");
pidList.add("sys.cap.test02");
pidList.add("sys.cap.test03");
Result<TerminalApkDTO> result = terminalApkApi.getTerminalApk(17850L, pidList);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["Parameter terminalApkId cannot be null and cannot be less than 1!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 2001,
	"message": "Terminal app not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0,
	"data": {
		"id": 17850,
		"apkPackageName": "com.pax.demo",
		"apkVersionName": "7.5.0",
		"apkVersionCode": "75",
		"terminalSN": "87879696",
		"installStartTime": "08:30:00",
		"installEndTime": "18:00:00",
		"installWeeklyDay": "1,3,7",
		"status": "A",
		"actionStatus": 2,
		"errorCode": 0
	}
}
```

<br>
The type of data is TerminalApkDTO, and the structure shows below.

| Name           | Type   | Description                                                                          |
| :------------- | :----- |:-------------------------------------------------------------------------------------|
| id             | Long   | the id of terminal apk                                                               |
| apkPackageName | String | the packageName of apk                                                               |
| apkVersionName | String | the version name of apk                                                              |
| apkVersionCode | Long   | the version code of apk                                                              |
| terminalSN     | String | the serialNo of terminal                                                             |
| status         | String | the status of terminal apk, value can be one of A(Active) and S(Suspend)             |
| actionStatus   | String | the action status, please refer to [Action Status](APPENDIX.md#action-status)        |
| errorCode      | int    | the error code, please refer to [Action Error Codes](APPENDIX.md#action-error-codes) |
| installStartTime | String | the daily install start time, in HH:mm:ss format                                     |
| installEndTime | String | the daily install end time, in HH:mm:ss format                                       |
| installWeeklyDay | String | the days for installation: 1=Sunday, ..., 7=Saturday, separated by ','               |

Note: in returned data installStartTime and installEndTime are in HH:mm:ss format (e.g. 08:30:00), while create requests use HH:mm (e.g. 08:30); installWeeklyDay uses 1 for Sunday through 7 for Saturday, with multiple days separated by ',' (e.g. 1,3,7).

**Possible client validation errors**


> <font color="red">Parameter terminalApkId cannot be null and cannot be less than 1!</font>

**Possible business codes**

| Business Code | Message                | Description |
|:--------------|:-----------------------|:------------|
| 2001          | Terminal app not found | &nbsp;      |

### Disable app push by serial number(TID) and package name

This api allows the third party system disable an exist push by specifying the serial number of terminal and the app
package name. The function of this API is same as the above one.

**API**

```
public Result<String> disableApkPush(UpdateTerminalApkRequest disableTerminalApkRequest)
```

**Input parameter(s) description**

| Parameter Name            | Type                     | Nullable | Description                                            |
|:--------------------------|:-------------------------|:---------|:-------------------------------------------------------|
| disableTerminalApkRequest | UpdateTerminalApkRequest | false    | The disable request object. The structure shows below. |

Structure of class UpdateTerminalApkRequest

| Property Name | Type   | Nullable | Description                                                                                |
|:--------------|:-------|:---------|:-------------------------------------------------------------------------------------------|
| tid           | String | true     | The tid of terminal                                                                        |
| serialNo      | String | true     | The serial number of terminal                                                              |
| packageName   | String | false    | The package name which indicate the application you want to suspend the terminal push task |

Note: tid and serialNo cannot be empty at same time.

**Sample codes**

```
TerminalApkApi terminalApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
UpdateTerminalApkRequest disableTerminalApkRequest = new UpdateTerminalApkRequest();
disableTerminalApkRequest.setTid("ABC09098989");
disableTerminalApkRequest.setPackageName("com.baidu.map");
terminalApkApi.disableApkPush(disableTerminalApkRequest);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["The property serialNo and tid in disableTerminalApkRequest cannot be blank at same time!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 2038,
	"message": "Unfinished terminal push app not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0
}
```

**Possible validation errors**

> <font color=red>Parameter suspendTerminalApkRequest cannot be null!</font>  
> <font color=red>The property serialNo and tid in suspendTerminalApkRequest cannot be blank at same time!</font>
> <font color=red>packageName:may not be empty</font>


**Possible business codes**

| Business Code | Message                                    | Description                                |
|:--------------|:-------------------------------------------|:-------------------------------------------|
| 2028          | Terminal not found                         | Please check the value of tid or serialNo  |
| 2029          | Apk not found                              | Cannot find apk by packagename and version |
| 2026          | Tid and serialNo cannot empty at same time ||
| 2027          | Package name cannot be empty               ||
| 2038          | Unfinished terminal push app not found     ||
| 2039          | Tid mismatch with serialNo                 | Please check the value of tid and serialNo |

### Uninstall app by serial number(TID) and package name

This api allows the third party system uninstall an app from a terminal by specifying the serial number and the package
name of app. The function of this api is same as the above one

**API**

```
public Result<String> uninstallApk(UpdateTerminalApkRequest uninstallApkRequest)
```

**Input parameter(s) description**

| Parameter Name      | Type                     | Nullable | Description                                              |
|:--------------------|:-------------------------|:---------|:---------------------------------------------------------|
| uninstallApkRequest | UpdateTerminalApkRequest | false    | The uninstall request object. The structure shows below. |

Structure of class UpdateTerminalApkRequest

| Property Name | Type   | Nullable | Description                                                                            |
|:--------------|:-------|:---------|:---------------------------------------------------------------------------------------|
| tid           | String | true     | The tid of terminal                                                                    |
| serialNo      | String | true     | The serial number of terminal                                                          |
| packageName   | String | false    | The package name which indicate the application you want to uninstall the terminal apk |

Note: tid and serialNo cannot be empty at same time.

**Sample codes**

```
TerminalApkApi terminalApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
UpdateTerminalApkRequest uninstallApkRequest = new UpdateTerminalApkRequest();
uninstallApkRequest.setTid("ABC09098989");
uninstallApkRequest.setPackageName("com.baidu.map");
terminalApkApi.uninstallApk(uninstallApkRequest);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["The property serialNo and tid in uninstallTerminalApkRequest cannot be blank at same time!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 2037,
	"message": "This app is not installed on the terminal"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0
}
```

**Possible validation errors**

> <font color=red>Parameter uninstallTerminalApkRequest cannot be null!</font>  
> <font color=red>The property serialNo and tid in uninstallTerminalApkRequest cannot be blank at same time!</font>
> <font color=red>packageName:may not be empty</font>


**Possible business codes**

| Business Code | Message                                    | Description                                |
|:--------------|:-------------------------------------------|:-------------------------------------------|
| 2028          | Terminal not found                         | Please check the value of tid or serialNo  |
| 2029          | Apk not found                              | Cannot find apk by packagename and version |
| 2026          | Tid and serialNo cannot empty at same time ||
| 2027          | Package name cannot be empty               ||
| 2037          | This app is not installed on the terminal  ||
| 2039          | Tid mismatch with serialNo                 | Please check the value of tid and serialNo |

### Delete terminal apk

This api allows the third party system delete terminal apk push task.

**API**

```
public Result<String> deleteTerminalApk(Long terminalApkId)
```

**Input parameter(s) description**

|Parameter Name|Type|Nullable| Description                 |
|:---|:---|:---|:----------------------------|
|terminalApkId|Long|false| the id of the apk push task |

**Sample codes**

```
TerminalApkApi terminaApkApi = new TerminalApkApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
Result<String> result = terminaApkApi.deleteTerminalApk(1743L);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["Terminal Apk Id cannot be null and cannot be less than 1!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 2001,
	"message": "Terminal app not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0
}
```

**Possible business codes**

|Business Code|Message|Description|
|:---|:---|:---|
|2001|Terminal app not found||