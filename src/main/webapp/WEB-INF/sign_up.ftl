<#include "base.ftl">
<#macro title>Регистрация</#macro>
<#macro content>
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-body">
                    <h3 class="card-title text-center">Регистрация</h3>

                    <#if error??>
                        <div class="alert alert-danger">${error}</div>
                    </#if>

                    <form action="/sign_up" method="post">
                        <div class="mb-3">
                            <label for="username" class="form-label">Логин:</label>
                            <input type="text" class="form-control" id="username" name="username" required>
                            <span id="loginStatus"></span>

                        </div>

                        <div class="mb-3">
                            <label for="password" class="form-label">Пароль:</label>
                            <input type="password" class="form-control" id="password" name="password" minlength="5" required>
                        </div>

                        <div class="mb-3">
                            <label for="confirmPassword" class="form-label">Повторите пароль:</label>
                            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" minlength="5" required>
                        </div>

                        <button type="submit" class="btn btn-success w-100" id="submitBtn">Зарегистрироваться</button>
                    </form>

                    <div class="text-center mt-3">
                        <a href="/login">Уже есть аккаунт? Войдите</a>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script>
        $(document).on("input", "#username", function () {
            console.log("check");
            var login = $(this).val();
            if (login.trim().length < 5) {
                $("#loginStatus").text("Логин должен состоять из >= 5 символов").css("color", "red");
                $("#submitBtn").attr('disabled', true);
            } else {
                $.get("/check_existence", {type : "user", login: login}, function(response) {
                    console.log(response);
                    if (response === "already registered") {
                        $("#loginStatus").text("Логин занят").css("color", "red");
                        $("#submitBtn").attr('disabled', true);
                    } else if (response === "ok") {
                        $("#loginStatus").text("Логин свободен и в порядке").css("color", "green");
                        $("#submitBtn").attr('disabled', false);
                    }
                })
            }
        })
    </script>
</#macro>