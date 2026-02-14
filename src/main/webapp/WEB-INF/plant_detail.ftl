<#include "base.ftl">
<#macro title>Подробная информация - SafetyBotanic</#macro>
<#macro content>
    <div class="container mt-4">
        <#if plant??>
            <div class="row">
                <div class="col-md-5">
                    <#if plant.imageUrl?? && plant.imageUrl != "">
                        <img src="${plant.imageUrl}" alt="${plant.name}" class="img-fluid rounded shadow">
                    </#if>

                    <div class="mt-3">
                        <span class="badge bg-secondary fs-6">${plant.category}</span>
                        <span class="badge
                        <#if plant.dangerLevel == 1>bg-success
                        <#elseif plant.dangerLevel == 2>bg-info
                        <#elseif plant.dangerLevel == 3>bg-warning
                        <#elseif plant.dangerLevel == 4>bg-orange
                        <#else>bg-danger</#if> fs-6">
                        Уровень опасности: ${plant.dangerLevel}/5
                    </span>
                    </div>
                    <#if plant.tags?? && plant.tags?size gt 0>
                        <div class="mt-3">
                            <h6>Теги:</h6>
                            <div class="d-flex flex-wrap gap-1">
                                <#list plant.tags as tag>
                                    <span class="badge"
                                          style="background-color: ${tag.color}; color: #FFFFFF">
                                        ${tag.name}
                                    </span>
                                </#list>
                            </div>
                        </div>
                    </#if>
                </div>

                <div class="col-md-7">
                    <h1 class="mb-3">${plant.name}</h1>

                    <div class="card mb-4">
                        <div class="card-header">
                            <h5 class="mb-0">📖 Описание</h5>
                        </div>
                        <div class="card-body">
                            <p class="card-text">${plant.description}</p>
                        </div>
                    </div>

                    <div class="card mb-4">
                        <div class="card-header bg-warning text-dark">
                            <h5 class="mb-0">⚠ Меры безопасности</h5>
                        </div>
                        <div class="card-body">
                            <p class="card-text">${plant.safetyInfo}</p>
                        </div>
                    </div>

                    <div class="card">
                        <div class="card-header">
                            <h5 class="mb-0">ℹ Дополнительная информация</h5>
                        </div>
                        <div class="card-body">
                            <p class="card-text">
                                <strong>Категория:</strong> ${plant.category}<br>
                                <strong>Уровень опасности:</strong> ${plant.dangerLevel}/5<br>
                                <#if formattedCreatedAt??>
                                    <strong>Добавлено:</strong> ${formattedCreatedAt}
                                </#if>
                            </p>
                        </div>
                    </div>
                </div>
            </div>

            <div class="mt-5">
                <h4>Комментарии</h4>

                <#if user??>
                    <form action="/comment" method="post" class="mb-3">
                        <input type="hidden" name="plantId" value="${plant.id}">
                        <textarea name="text" class="form-control mb-2" placeholder="Ваш комментарий..." maxlength="500" required></textarea>
                        <button type="submit" class="btn btn-primary btn-sm">Добавить</button>
                    </form>
                </#if>

                <#if comments??>
                    <#list comments as comment>
                        <div class="border-bottom py-2">
                            <div class="d-flex justify-content-between">
                                <strong>${comment.username}</strong>
                            </div>
                            <p class="mb-1">${comment.text}</p>
                        </div>
                    </#list>
                </#if>
            </div>


            <div class="mt-4 pt-4 border-top">
                <a href="/" class="btn btn-outline-secondary">
                    ← Назад к каталогу
                </a>

                <#if user?? && (user.role == 'MODERATOR' || user.role == 'ADMIN')>
                    <a href="/plants/edit?id=${plant.id}" class="btn btn-primary ms-2">
                        ✏️ Редактировать
                    </a>
                </#if>
            </div>

        <#else>
            <div class="alert alert-danger">
                <h4>Растение не найдено</h4>
                <p>Запрошенное растение не существует или было удалено.</p>
                <a href="/" class="btn btn-outline-danger">Вернуться к каталогу</a>
            </div>
        </#if>
    </div>
</#macro>