<#include "base.ftl">
<#macro title>Главная страница - PlantSafety</#macro>

<#macro content>
    <h1>Добро пожаловать в SafetyBotanic!</h1>
    <div class="d-flex justify-content-between align-items-center mb-4">
        <#if user?? && (user.role == 'MODERATOR' || user.role == 'ADMIN')>
            <a href="/new_plant" class="btn btn-success">
                Добавить растение
            </a>
        </#if>
    </div>
    <div class="row">
        <div class="col-md-8">
            <p>Изучайте растения и их безопасность</p>

            <#if plants??>
                <div class="row">
                    <#list plants as plant>
                        <div class="col-md-4 mb-3">
                            <div class="card h-100 w-100">
                                <div class="card-body">
                                    <h5 class="card-title">${plant.name}</h5>
                                    <span class="badge
                                        <#if plant.dangerLevel == 1>bg-success
                                        <#elseif plant.dangerLevel == 2>bg-info
                                        <#elseif plant.dangerLevel == 3>bg-warning
                                        <#elseif plant.dangerLevel == 4>bg-danger
                                        <#else>bg-black</#if>">
                                        Опасность: ${plant.dangerLevel}/5
                                    </span>
                                    <div class="mt-auto">
                                        <div class="d-flex flex-wrap gap-1 mb-2">
                                            <span>Теги:</span>
                                        <#if plant.tags?? && plant.tags?size gt 0>
                                                <#list plant.tags as tag>
                                                    <span class="badge"
                                                          style="background-color: ${tag.color}; color: #FFFFFF; font-size: 0.7em;">
                                                        ${tag.name}
                                                    </span>
                                                </#list>

                                        </#if>
                                        </div>
                                    </div>
                                    <a href="/plants/${plant.id}" class="btn btn-success">Подробнее</a>
                                </div>
                                <#if user?? && (user.role == 'MODERATOR' || user.role == 'ADMIN')>
                                    <div class="btn-group mt-2 w-100">
                                        <a href="plants/edit?id=${plant.id}"
                                           class="btn btn-outline-primary btn-sm">
                                            Редактировать
                                        </a>
                                    </div>
                                </#if>
                            </div>
                        </div>
                    </#list>
                </div>
            </#if>
        </div>
    </div>
</#macro>