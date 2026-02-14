<#include "base.ftl">
<#macro  title>
    Детали ошибки
</#macro>

<#macro content>
    <h1 style="text-align: center">Exception details: </h1>
    <strong style="text-align: center">Request uri : ${uri}</strong>
    <strong style="text-align: center">Status code : ${statusCode}</strong>
    <#if message??><strong style="text-align: center">${message}</strong></#if>
</#macro>
</html>