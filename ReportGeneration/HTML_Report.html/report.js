$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("file:src/test/resources/FeatureFileFolder/DataTable1.feature");
formatter.feature({
  "name": "To validate the Multiple Datatable Login function",
  "description": "",
  "keyword": "Feature"
});
formatter.background({
  "name": "",
  "description": "",
  "keyword": "Background"
});
formatter.step({
  "name": "User launch the Browser",
  "keyword": "Given "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.scenario({
  "name": "User Enter the emailiD and invalid Password in tag",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@data3"
    }
  ]
});
formatter.step({
  "name": "User enter the USENAME and PASSWORD",
  "rows": [
    {
      "cells": [
        "javadata1@123",
        "java12@yahoo",
        "Rajkumar",
        "Kanmani"
      ]
    }
  ],
  "keyword": "When "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.step({
  "name": "User Click the login button",
  "keyword": "And "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.step({
  "name": "User should be in invalid Credential page",
  "keyword": "Then "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.uri("file:src/test/resources/FeatureFileFolder/DataTableMap.feature");
formatter.feature({
  "name": "To validate the Multiple Datatable Login function",
  "description": "",
  "keyword": "Feature"
});
formatter.background({
  "name": "",
  "description": "",
  "keyword": "Background"
});
formatter.step({
  "name": "User launch the Browser",
  "keyword": "Given "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.scenario({
  "name": "User Enter the emailiD and invalid Password in map",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@data3"
    }
  ]
});
formatter.step({
  "name": "User enter the data email and password",
  "rows": [
    {
      "cells": [
        "Username",
        "Arafa123"
      ]
    },
    {
      "cells": [
        "password",
        "234544"
      ]
    },
    {
      "cells": [
        "email",
        "selenium123"
      ]
    }
  ],
  "keyword": "When "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.step({
  "name": "User Click the login button",
  "keyword": "And "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
formatter.step({
  "name": "User should be in invalid Credential page",
  "keyword": "Then "
});
formatter.match({});
formatter.result({
  "status": "undefined"
});
});