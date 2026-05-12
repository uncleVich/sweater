<#import "parts/common.ftl" as c>
<#import "parts/login.ftl" as l>

<@c.page>
<div>
    <@l.logout />
    <span><a href="/user">User list</a></span>
</div>
<div>
    <form method="post" enctype="multipart/form-data">
        <input type="text" name="text" placeholder="Введите сообщение" />
        <input type="text" name="tag" placeholder="Тэг">
        <input type="file" name="file">
        <input type="hidden" name="_csrf" value="${_csrf.token}" />
        <button type="submit">Добавить</button>
    </form>
    <#if message??>
        <div style="color: red;">${message}</div>
    </#if>
</div>
<div>Список сообщений</div>
<form method="get" action="/main">
    <input type="text" name="filter" value="${filter?ifExists}">
    <button type="submit">Найти</button>
</form>
    <#list messages as message>
<div>
    <b>${message.id}</b>
    <span>${message.text}</span>
    <i>${message.tag}</i>
    <strong>${message.authorName}</strong>
    <div>
        <#if message.filename??>
            <img src="/img/${message.filename}">
        </#if>
    </div>
</div>
    <#else>
No message
    </#list>

<#if totalPages?? && totalPages gt 1>
<div style="margin-top: 20px;">
    <#if hasPrevious>
        <a href="/main?page=${currentPage - 1}&filter=${filter?ifExists}">← Назад</a>
    </#if>
    
    <span style="margin: 0 10px;">Страница ${currentPage + 1} из ${totalPages}</span>
    
    <#if hasNext>
        <a href="/main?page=${currentPage + 1}&filter=${filter?ifExists}">Вперед →</a>
    </#if>
</div>
</#if>
</@c.page>