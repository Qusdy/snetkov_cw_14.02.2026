<#include "base.ftl">

<#macro title>Добавить растение - SafetyBotanic</#macro>

<#macro content>
<div class="row justify-content-center">
    <div class="col-md-8">
        <div class="card">
            <div class="card-header">
                <h4 class="mb-0">Добавить новое растение</h4>
            </div>
            <div class="card-body">
                <form action="/new_plant" method="post" enctype="multipart/form-data">
                    <div class="mb-3">
                        <label for="name" class="form-label">Название растения *</label>
                        <input type="text" class="form-control" id="name" name="name" required maxlength="100">
                        <span id="nameStatus"></span>
                    </div>

                    <div class="mb-3">
                        <label for="category" class="form-label">Категория *</label>
                        <select class="form-select" id="category" name="category" required>
                            <option value="">Выберите категорию</option>
                            <option value="ядовитые">Ядовитые</option>
                            <option value="лекарственные">Лекарственные</option>
                            <option value="съедобные">Съедобные</option>
                            <option value="декоративные">Декоративные</option>
                            <option value="комнатные">Комнатные</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="dangerLevel" class="form-label">Уровень опасности *</label>
                        <select class="form-select" id="dangerLevel" name="dangerLevel" required>
                            <option value="">Выберите уровень опасности</option>
                            <option value="1">1 - Безопасно</option>
                            <option value="2">2 - Малоопасно</option>
                            <option value="3">3 - Умеренно опасно</option>
                            <option value="4">4 - Опасно</option>
                            <option value="5">5 - Крайне опасно</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="image" class="form-label">Изображение растения</label>
                        <input type="file" class="form-control" id="image" name="image"
                               accept="image/*" required>
                        <div class="form-text">
                            Максимальный размер: 5MB. Разрешенные форматы: JPG, PNG, GIF
                        </div>
                    </div>

                    <div class="mb-3">
                        <label for="description" class="form-label">Описание *</label>
                        <textarea class="form-control" id="description" name="description" rows="3"></textarea>
                    </div>

                    <div class="mb-3">
                        <label for="safetyInfo" class="form-label">Меры безопасности *</label>
                        <textarea class="form-control" id="safetyInfo" name="safetyInfo" rows="3"></textarea>
                    </div>

                    <div class="d-flex justify-content-between">
                        <a href="/plants" class="btn btn-secondary">Отмена</a>
                        <button type="submit" class="btn btn-success" id="submitBtn">Добавить растение</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
    <script>
        $(document).on("input", "#name", function () {
            console.log("check");
            var name = $(this).val();

            $.get("/check_existence", {type : "plant", name: name}, function(response) {
                console.log(response);
                if (response === "already registered") {
                    $("#nameStatus").text("Имя занято").css("color", "red");
                    $("#submitBtn").attr('disabled', true);
                } else if (response === "ok") {
                    $("#nameStatus").text("Имя свободно и в порядке").css("color", "green");
                    $("#submitBtn").attr('disabled', false);
                }
            })

        })
    </script>
</#macro>