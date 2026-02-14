<#include "base.ftl">

<#macro title>Редактировать растение - SafetyBotanic</#macro>

<#macro content>
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card">
                <div class="card-header">
                    <h4 class="mb-0">Редактировать растение</h4>
                </div>
                <div class="card-body">
                    <form action="/plants/edit" method="post" enctype="multipart/form-data">
                        <input type="hidden" name="id" value="${plant.id}">

                        <div class="mb-3">
                            <label for="name" class="form-label">Название растения *</label>
                            <input type="text" class="form-control" id="name" name="name"
                                   value="${plant.name!}" required maxlength="100">
                            <span id="nameStatus"></span>
                        </div>

                        <div class="mb-3">
                            <label for="category" class="form-label">Категория *</label>
                            <select class="form-select" id="category" name="category" required>
                                <option value="">Выберите категорию</option>
                                <option value="ядовитые" <#if plant.category?? && plant.category == "ядовитые">selected</#if>>Ядовитые</option>
                                <option value="лекарственные" <#if plant.category?? && plant.category == "лекарственные">selected</#if>>Лекарственные</option>
                                <option value="съедобные" <#if plant.category?? && plant.category == "съедобные">selected</#if>>Съедобные</option>
                                <option value="декоративные" <#if plant.category?? && plant.category == "декоративные">selected</#if>>Декоративные</option>
                                <option value="комнатные" <#if plant.category?? && plant.category == "комнатные">selected</#if>>Комнатные</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="dangerLevel" class="form-label">Уровень опасности *</label>
                            <select class="form-select" id="dangerLevel" name="dangerLevel" required>
                                <option value="">Выберите уровень опасности</option>
                                <option value="1" <#if plant.dangerLevel?? && plant.dangerLevel == 1>selected</#if>>1 - Безопасно</option>
                                <option value="2" <#if plant.dangerLevel?? && plant.dangerLevel == 2>selected</#if>>2 - Малоопасно</option>
                                <option value="3" <#if plant.dangerLevel?? && plant.dangerLevel == 3>selected</#if>>3 - Умеренно опасно</option>
                                <option value="4" <#if plant.dangerLevel?? && plant.dangerLevel == 4>selected</#if>>4 - Опасно</option>
                                <option value="5" <#if plant.dangerLevel?? && plant.dangerLevel == 5>selected</#if>>5 - Крайне опасно</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="image" class="form-label">Изображение растения</label>
                            <#if plant.imageUrl?? && plant.imageUrl != "">
                                <div class="mb-2">
                                    <img src="${plant.imageUrl}" alt="${plant.name!}" class="img-thumbnail" style="max-height: 200px;">
                                    <div class="form-text">Текущее изображение</div>
                                </div>
                            </#if>
                            <input type="file" class="form-control" id="image" name="image" accept="image/*">
                            <div class="form-text">
                                Оставьте пустым, чтобы сохранить текущее изображение. Максимальный размер: 5MB. Разрешенные форматы: JPG, PNG, GIF
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="description" class="form-label">Описание *</label>
                            <textarea class="form-control" id="description" name="description" rows="4">${plant.description!}</textarea>
                        </div>

                        <div class="mb-3">
                            <label for="safetyInfo" class="form-label">Меры безопасности *</label>
                            <textarea class="form-control" id="safetyInfo" name="safetyInfo" rows="4">${plant.safetyInfo!}</textarea>
                        </div>


                        <div class="d-flex justify-content-between">
                            <a href="/plants/${plant.id}" class="btn btn-secondary">Отмена</a>
                            <button type="submit" class="btn btn-primary" id="submitBtn">Сохранить изменения</button>
                            <button type="button" class="btn btn-danger me-2" id="deleteBtn">
                                🗑️ Удалить
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    <div class="card mt-4">
        <div class="card-header">
            <h5 class="mb-0">Управление тегами</h5>
        </div>
        <div class="card-body">

            <div class="mb-3">
                <h6>Текущие теги:</h6>
                <div class="d-flex flex-wrap gap-2 mb-3">
                    <#if plant.tags?? && plant.tags?size gt 0>
                        <#list plant.tags as tag>
                            <div class="tag-item d-flex align-items-center bg-light rounded p-2">
                                                    <span class="badge me-2"
                                                          style="background-color: ${tag.color}; color: #FFFFFF">
                                                        ${tag.name}
                                                    </span>
                                <button type="button"
                                        class="btn btn-sm btn-outline-danger py-0 px-1"
                                        title="Удалить тег"
                                        onclick="deleteTag(${plant.id}, ${tag.id}, '${tag.name}')">
                                    ×
                                </button>
                            </div>
                        </#list>
                    <#else>
                        <span class="text-muted">Теги не добавлены</span>
                    </#if>
                </div>
            </div>

            <div>
                <h6>Добавить теги:</h6>
                <form action="/tag" method="post" class="row g-2 align-items-end">
                    <div class="col-md-8">
                        <label for="tagNames" class="form-label">Новые теги:</label>
                        <input type="hidden" name="plantId" value="${plant.id}">
                        <input type="text"
                               class="form-control"
                               id="tagNames"
                               name="tagNames"
                               placeholder="Введите теги через запятую">
                        <div class="form-text">Например: ядовитый, для кухни, аллерген</div>
                    </div>
                    <div class="col-md-4">
                        <button type="submit" class="btn btn-success w-100">
                            Добавить теги
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script>
        function deleteTag(plantId, tagId, tagName) {
            if (!confirm('Удалить тег "' + tagName + '"?')) {
                return;
            }

            fetch('/tag?plantId=' + plantId + '&tagId=' + tagId, {
                method: 'DELETE'
            })
                .then(response => {
                    if (response.ok) {
                        location.reload();
                    } else {
                        alert('Ошибка при удалении тега');
                    }
                })
                .catch(error => {
                    alert('Ошибка: ' + error);
                });
        }
        $(document).ready(function() {
            var originalName = "${plant.name!}";
            $('#deleteBtn').on('click', function() {
                $.ajax({
                    url: '/plants/edit?id=' + ${plant.id},
                    type: 'DELETE',
                    data: { id: ${plant.id} },
                    success: function(response) {
                        window.location.href = '..';
                    },
                    error: function(xhr, status, error) {
                        alert('Ошибка при удалении: ' + error);
                    }
                });
            });

            $(document).on("input", "#name", function () {
                var name = $(this).val();
                if (name === originalName) {
                    $("#nameStatus").text("").css("color", "");
                    $("#submitBtn").attr('disabled', false);
                    return;
                }

                console.log("check name existence");

                $.get("/check_existence", {type: "plant", name: name}, function(response) {
                    console.log(response);
                    if (response === "already registered") {
                        $("#nameStatus").text("Имя занято").css("color", "red");
                        $("#submitBtn").attr('disabled', true);
                    } else if (response === "ok") {
                        $("#nameStatus").text("Имя свободно").css("color", "green");
                        $("#submitBtn").attr('disabled', false);
                    }
                });
            });
        });

    </script>
</#macro>