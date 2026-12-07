## TerminalApkParameter API

All terminal related APK parameter APIs are encapsulated in classes *
com.pax.market.api.sdk.java.api.terminalApkParameter.TerminalApkParameterApi*.

**Constructors of TerminalApkParameter**

```
public TerminalApkParameterApi(String baseUrl, String apiKey, String apiSecret);
```

**Constructor parameters description**

|Name|Type|Description|
|:---|:---|:---|
|baseUrl|String|the base url of REST API|
|apiKey|String|the apiKey of marketplace, get this key from PAXSTORE admin console, refer to chapter Apply access rights|
|apiSecret|String|apiSecret, get api secret from PAXSTORE admin console, refer to chapter Apply access rights|

### search terminal apk parameter by templateName ,packageName,versionName

search terminal apk parameter history by templateName ,packageName ,versionName.

**API**

```
 public Result<ApkParameterDTO> searchTerminalApkParameter(int pageNo, int pageSize , SearchOrderBy orderBy,String templateName ,String packageName, String versionName)
```

**Input parameter(s) description**

|Parameter Name|Type|Nullable|Description|
|:---|:---|:---|:---|
|pageNo|int|false|page number, value must >=1|
|pageSize|int|false|the record number per page, range is 1 to 100|
|orderBy|SearchOrderBy|true|the sort order by field name, if this parameter is null the search result will order by created date descend. The value of this parameter can be one of SearchOrderBy.ApkParameter_asc and SearchOrderBy.ApkParameter_desc.|
|templateName|String|true|Apk parameter template name|
|packageName|String|false|get by app packageName|
|versionName|String|fasle|The version name of application|

**Sample codes**

```
TerminalApkParameterApi terminalApkParameterApi = new TerminalApkParameterApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
Result<ApkParameterDTO> result = terminalApkParameterApi.searchTerminalApkParameter(1,2, TerminalApkParameterApi.SearchOrderBy.ApkParameter_asc,"12312","com.ss.android.article.lite","6.6.4");
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["Parameter packageName is mandatory!", "Parameter versionName is mandatory!"]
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
	"pageInfo": {
		"pageNo": 1,
		"limit": 1,
		"totalCount": 4,
		"hasNext": true,
		"dataSet": [{
			"createdDate": 1574402799000,
			"name": "testCreate3RD-result-api-test",
			"paramTemplateName": "1000084085_(3).xml|schema1.xml",
			"id": 1148,
			"updatedDate": 1574402799000,
			"apk": {
				"apkType": "P",
				"apkFileType": "A",
				"apkFile": {
					"permissions": "USE_CREDENTIALS,READ_SYNC_SETTINGS,BROADCAST_BADGE,RECEIVE,WAKE_LOCK,SENSOR_ENABLE,CHANGE_BADGE,WRITE_EXTERNAL_STORAGE,CAMERA,MOUNT_UNMOUNT_FILESYSTEMS,UPDATE_BADGE,READ,SENSOR_INFO,READ_PHONE_STATE,GET_TASKS,RESTART_PACKAGES,MANAGE_ACCOUNTS,WRITE_SETTINGS,READ_LOGS,MIPUSH_RECEIVE,INSTALL_SHORTCUT,ACCESS_FINE_LOCATION,AUTHENTICATE_ACCOUNTS,WRITE,MESSAGE,ACCESS_NETWORK_STATE,CHANGE_WIFI_STATE,WRITE_SYNC_SETTINGS,READ_SETTINGS,READ_APP_BADGE,UNINSTALL_SHORTCUT,C2D_MESSAGE,PROVIDER_INSERT_BADGE,INTERNET,GET_ACCOUNTS,READ_EXTERNAL_STORAGE,SYSTEM_ALERT_WINDOW,RECEIVE_BOOT_COMPLETED,DISABLE_KEYGUARD,ACCESS_LOCATION_EXTRA_COMMANDS,RECIEVE_MCS_MESSAGE,CHANGE_CONFIGURATION,ACCESS_COARSE_LOCATION,UPDATE_SHORTCUT,READ_CONTACTS,ACCESS_MOCK_LOCATION,BLUETOOTH,CHANGE_NETWORK_STATE,VIBRATE,ACCESS_WIFI_STATE",
					"paxPermission": ""
				},
				"osType": "A",
				"versionName": "6.6.4",
				"versionCode": 664,
				"status": "O"
			}
		}]
	}
}
```

The type in dataSet is ApkParameterDTO. And the structure like below.

| Property Name     | Type   | Description                 |
| ----------------- | ------ | --------------------------- |
| id                | Long   | The id of Apk parameter     |
| name              | String | The name of Apk Parameter   |
| paramTemplateName | String | The Apk param template name |
| partialPid        | String | The parameter pids covered by this partial template, split by ','. Null or empty means a full parameter template |
| createdDate       | Long   | Create record time          |
| updatedDate       | Long   | Update record time          |
| apk               | ApkDTO | App Info                    |

The structure of class ApkDTO

| Property Name | Type       | Description                                                  |
| :------------ | :--------- | :----------------------------------------------------------- |
| status        | String     | Status of apk. Value can be one of P(Pending), O(Online), R(Rejected) and U(Offline) |
| versionCode   | Long       | version code of apk.                                         |
| versionName   | String     | version name of apk.                                         |
| apkType       | String     | base type of apk. Value can be one of N(Normal) and P(Parameter) |
| apkFileType   | String     | file type of apk. Value can be one of A(Android), P(Prolin) and B(Broadpos) |
| apkFile       | ApkFileDTO | install package file of apk.                                 |
| osType       | string | OS type, A is for android, T is for traditional                |

The structure of class ApkFileDTO

| Property Name | Type   | Description               |
| :------------ | :----- | :------------------------ |
| permissions   | String | Android OS Authorization. |
| paxPermission | String | Paydroid Authorization.  |

**Possible client validation errors**

> <font color=red>pageNo:must be greater than or equal to 1</font>   
> <font color=red>pageSize:must be greater than or equal to 1</font>   
> <font color=red>pageSize:must be less than or equal to 100</font>  
> <font color=red>Parameter packageName is mandatory!</font>  
> <font color=red>Parameter versionName is mandatory!</font>

### Get a Apk Parameter

**API**

```
public Result<ApkParameterDTO> getTerminalApkParameter(Long apkParameterId);
public Result<ApkParameterDTO> getTerminalApkParameter(Long apkParameterId, List<String> pidList);
```

**Input parameter(s) description**

| Parameter Name | Type | Nullable | Description             |
| :------------- | :--- | :------- | :---------------------- |
| apkParameterId | Long | false    | the id of apk parameter |
|pidList|List|true|the pid of the configured parameters to return|

**Sample codes**

```
TerminalApkParameterApi terminalApkParameterApi = new TerminalApkParameterApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
Long apkParameterId = 1149L;
Result<ApkParameterDTO> result = terminalApkParameterApi.getTerminalApkParameter(apkParameterId);

List<String> pidList = new ArrayList<>();
pidList.add("sys.cap.test01");
pidList.add("sys.cap.test02");
pidList.add("sys.cap.test03");
Result<ApkParameterDTO> result = terminalApkParameterApi.getTerminalApkParameter(apkParameterId, pidList);

```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["terminal apk parameter Id cannot be null and cannot be less than 1!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 9001,
	"message": "Push template not found"
}
```

**Successful sample result**

```
{
	"businessCode": 0,
	"data": {
		"createdDate": 1574402850000,
		"name": "testCreate3RD-result-api-test1",
		"paramTemplateName": "1000084085_(3).xml|schema1.xml",
		"id": 1149,
		"updatedDate": 1575451257000,
		"apk": {
			"apkType": "P",
			"apkFileType": "A",
			"apkFile": {
				"permissions": "USE_CREDENTIALS,READ_SYNC_SETTINGS,BROADCAST_BADGE,RECEIVE,WAKE_LOCK,SENSOR_ENABLE,CHANGE_BADGE,WRITE_EXTERNAL_STORAGE,CAMERA,MOUNT_UNMOUNT_FILESYSTEMS,UPDATE_BADGE,READ,SENSOR_INFO,READ_PHONE_STATE,GET_TASKS,RESTART_PACKAGES,MANAGE_ACCOUNTS,WRITE_SETTINGS,READ_LOGS,MIPUSH_RECEIVE,INSTALL_SHORTCUT,ACCESS_FINE_LOCATION,AUTHENTICATE_ACCOUNTS,WRITE,MESSAGE,ACCESS_NETWORK_STATE,CHANGE_WIFI_STATE,WRITE_SYNC_SETTINGS,READ_SETTINGS,READ_APP_BADGE,UNINSTALL_SHORTCUT,C2D_MESSAGE,PROVIDER_INSERT_BADGE,INTERNET,GET_ACCOUNTS,READ_EXTERNAL_STORAGE,SYSTEM_ALERT_WINDOW,RECEIVE_BOOT_COMPLETED,DISABLE_KEYGUARD,ACCESS_LOCATION_EXTRA_COMMANDS,RECIEVE_MCS_MESSAGE,CHANGE_CONFIGURATION,ACCESS_COARSE_LOCATION,UPDATE_SHORTCUT,READ_CONTACTS,ACCESS_MOCK_LOCATION,BLUETOOTH,CHANGE_NETWORK_STATE,VIBRATE,ACCESS_WIFI_STATE",
				"paxPermission": ""
			},
			"osType": "A",
			"versionName": "6.6.4",
			"versionCode": 664,
			"status": "O"
		},
		"apkAvailable": true
	}
}
```

The type in dataSet is ApkParameterDTO. And the Structure is like ApkParameterDTO returned by searchTerminalApkParameter
Api.

### Create a Apk Parameter

**API**

```
public Result<String> createApkParameter(CreateApkParameterRequest createApkParameterRequest)
```

**Input parameter(s) description**

| Parameter Name            | Type                      | Nullable | Description                                         |
| :------------------------ | :------------------------ | :------- | :-------------------------------------------------- |
| CreateApkParameterRequest | createApkParameterRequest | false     | the create request object, the structure like below |

Structure of class CreateApkParameterRequest

| Property Name | Type                  | Nullable |Description |
|:--- |:----------------------|:---------|:---|
|packageName| String                | false    |The package name which indicate the application you want to push to the terminal|
|version| String                | false    |The version name of application which you want to push|
|name| String                | false    |The template name|
|paramTemplateName| String                | true     |The template file name of paramter application|
|parameters| Map\<String, String\> | true     |The parameter key and value, the key the PID in template|
|base64FileParameters| List\<FileParameter\> | true     |The parameter of file type|
|validateUndefinedParameter| Boolean | true     |       Whether to validate undefined parameters     |
|partialPid| String | true     |The parameter pids which this template covers, split by ','. Omit or leave empty to create a full parameter template. Partial push must be enabled for both the marketplace and the app (refer to the `allowParamPartialPush` setting of the marketplace and the app) |

Structure of class FileParameter

| Property Name | Type   | Nullable | Description                                             |
| :------------ | :----- | :------- | :------------------------------------------------------ |
| pid           | String | true     | The PID in template                                     |
| fileName      | String | true     | The parameter of file type, file name containing suffix |
| fileData      | String | true     | The parameter of file type, file base64 data, max size of file is 500kb            |

**Sample codes**

```
TerminalApkParameterApi terminalApkParameterApi = new TerminalApkParameterApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
  CreateApkParameterRequest createApkParameterRequest = new CreateApkParameterRequest();
createApkParameterRequest.setParamTemplateName("3243.xml");
createApkParameterRequest.setName("testCreate3RD-result-api-test-CREATEbY-newest-12334111");
createApkParameterRequest.setPackageName("com.baidu.tieba");
createApkParameterRequest.setVersion("10.3.8.30");
Map<String, String> parameters = new HashMap<String, String>();
parameters.put("sys.cap.emvParamCheckType", "abc");
createApkParameterRequest.setParameters(parameters);
FileParameter fileParameter = new FileParameter();
fileParameter.setPid("wsplink.param.img");
fileParameter.setFileName("cardBinFile.jpeg");
fileParameter.setFileData("data:image/jpeg;base64,/9j/4AAQSkZJR==");
List<FileParameter> base64FileParameters = new ArrayList<>();
base64FileParameters.add(fileParameter);
createApkParameterRequest.setBase64FileParameters(base64FileParameters);
Result<String> result = terminalApkParameterApi.createApkParameter(createApkParameterRequest);
```

Create a partial parameter template, only the pids in `partialPid` are contained in the template:

```
TerminalApkParameterApi terminalApkParameterApi = new TerminalApkParameterApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
CreateApkParameterRequest createApkParameterRequest = new CreateApkParameterRequest();
createApkParameterRequest.setParamTemplateName("3243.xml");
createApkParameterRequest.setName("testCreate3RD-partial-parameter");
createApkParameterRequest.setPackageName("com.baidu.tieba");
createApkParameterRequest.setVersion("10.3.8.30");
createApkParameterRequest.setPartialPid("sys.cap.test01,sys.cap.test02");
Map<String, String> parameters = new HashMap<String, String>();
parameters.put("sys.cap.test01", "abc");
createApkParameterRequest.setParameters(parameters);
Result<String> result = terminalApkParameterApi.createApkParameter(createApkParameterRequest);
```

Note: `partialPid` is optional. When it is omitted or empty a full parameter template is created. When it is provided, partial parameter push must be enabled for both the marketplace and the app (the `allowParamPartialPush` setting), the pids must exist in the parameter template and the count must not exceed the configured limit.

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["Parameter createApkParameterRequest cannot be null!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 1002,
	"message": "Apk not found"
}
```

**Successful sample result**

```
{
	"businessCode": 0
}
```

**Possible validation errors**

> <font color=red>Parameter createApkParameterRequest cannot be null!</font>  
> <font color=red>paramTemplateName:may not be empty</font>  
> <font color=red>version:may not be empty</font>  
> <font color=red>packageName:may not be empty</font>  
> <font color=red>name:may not be empty</font>  
> <font color=red>parameters and base64FileParameters cannot be null at same time!</font>  
> <font color=red>Exceed max counter (10) of file type parameters!</font>  
> <font color=red>Exceed max size (500kb) per file type parameters!</font>

**Possible business codes**

|Business Code|Message|Description|
|:---|:---|:---|
|1002|Apk not found||
|2028|Push template not found||
|1272|Parameter template {0} not found|{0} is the template name|
|3100|The marketplace doesn't support parameter partial push|Returned when `partialPid` is provided and the marketplace switch is off|
|3101|Maximum limit exceeded. You can only select up to {0} parameters|Returned when the pid count in `partialPid` exceeds the configured limit|
|3103|The app doesn't support parameter partial push|Returned when `partialPid` is provided and the app switch is off|
|3104|Terminal task partial pid is invalid|Returned when `partialPid` contains a pid which doesn't exist in the parameter template|
|3105|The PID in the partialPid and the parameters does not match|Returned when `partialPid` is empty after normalization or none of the pids exist in the parameter template|

### Update terminal apk parameter by id

Update terminal apk parameter by id.

**API**

```
public Result<String> updateApkParameter(Long apkParameterId,UpdateApkParameterRequest updateApkParameterRequest)
```

**Input parameter(s) description**

|Parameter Name|Type|Nullable|Description|
|:---|:---|:---|:---|
|apkParameterId|Long|false|the id of apk parameter|
|updateApkParameterRequest|UpdateApkParameterRequest|false|The update request object. The structure shows below.|

Structure of class UpdateApkParameterRequest

| Property Name     | Type                  | Nullable | Description                                             |
| :---------------- |:----------------------|:---------| :------------------------------------------------------ |
| paramTemplateName | String                | true     | The name of param template                              |
| parameters        | Map\<String, String\> | true     | The parameter key and value, the key the PID in template |
|base64FileParameters| List\<FileParameter\> | true     | The parameter of file type|
|validateUndefinedParameter                   | Boolean               | true     |    Whether to validate undefined parameters |

Note:UpdateApkParameterRequest cannot be empty or paramTemplateName and parameters cannot be empty at same time.

Note: If the template is a partial template and the request switches `paramTemplateName`, the partial range (`partialPid`) is cleared and the template becomes a full template, because the old pids belong to the old parameter template. When `paramTemplateName` is not switched, the partial range is kept and only the parameters in the range are saved.

**Sample codes**

```
TerminalApkParameterApi terminalApkParameterApi = new TerminalApkParameterApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
Long apkParameterId = 1149L;
UpdateApkParameterRequest updateApkParameterRequest = new UpdateApkParameterRequest();
updateApkParameterRequest.setParamTemplateName(null);
Map<String, String> parameters = new HashMap<String, String>();
parameters.put("sys.param.acqInsCode", "abc");
parameters.put("wsplink_F1_wsplink_param_password", "123");
parameters.put("wsplink_F1_wsplink_param_TID", "abc");
parameters.put("wsplink_F1_wsplink_param_posID", "abc");
parameters.put("wsplink_F1_wsplink_param_Token", "abc");
parameters.put("wsplink_F1_wsplink_param_authURL0", "abc");
parameters.put("wsplink_F1_wsplink_param_settingsPassword", "123");
updateApkParameterRequest.setParameters(parameters);
Result<String> result = terminalApkParameterApi.updateApkParameter(apkParameterId,updateApkParameterRequest);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["terminal apk parameter Id cannot be null and cannot be less than 1!","Parameter apkParameterUpdateRequest cannot be null!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 9001,
	"message": "Push template not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0
s}
```

**Possible validation errors**

> <font color="red">Parameter apkParameterId cannot be null and cannot be less than 1!</font>  
> <font color=red>Parameter apkParameterUpdateRequest cannot be null!</font>  
> <font color=red>Exceed max counter (10) of file type parameters!</font>  
> <font color=red>Exceed max size (500kb) per file type parameters!</font>

**Possible business codes**

|Business Code|Message|Description|
|:---|:---|:---|
|113|Malformed or illegal request||
|1272|Parameter template {0} not found|{0} is the template name|
|1759|Reseller doesn't exist||
|9001|Push template not found||

### Delete apk parameter by apk parameter id

The delete apk parameter API allows third party system to delete apk parameter

**API**

```
public Result<String> deleteApkParameter(Long apkParameterId)
```

**Input parameter(s) description**

|Parameter Name|Type|Nullable|Description|
|:---|:---|:---|:---|
|apkParameterId|Long|false|the  apk parameter's id|

**Sample codes**

```
TerminalApkParameterApi terminalApkParameterApi = new TerminalApkParameterApi("https://api.whatspos.com/p-market-api", "YOUR_API_KEY", "YOUR_API_SECRET");
terminalApkParameterApi.deleteApkParameter(apkParameterId);
```

**Client side validation failed sample result(JSON formatted)**

```
{
	"businessCode": -1,
	"validationErrors": ["terminal apk parameter Id cannot be null and cannot be less than 1!"]
}
```

**Server side validation failed sample result(JSON formatted)**

```
{
	"businessCode": 9001,
	"message": "Push template not found"
}
```

**Successful sample result(JSON formatted)**

```
{
	"businessCode": 0
}
```
