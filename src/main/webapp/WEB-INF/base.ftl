<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><@title></@title></title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="http://code.jquery.com/jquery-latest.min.js"></script>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-success">
        <div class="container">
            <a class="navbar-brand" href="/">
                SafetyBotanic
            </a>

            <div class="navbar-nav me-auto">
                <a class="nav-link" href="/">Растения</a>
<#--                <a class="nav-link" href="/tests">Тесты</a>-->

                <#if user?? && (user.role == 'MODERATOR' || user.role == 'ADMIN')>
                    <a class="nav-link" href="/admin">Модерация</a>
                </#if>

<#--                <#if user?? && user.role == 'ADMIN'>-->
<#--                    <a class="nav-link" href="/admin/users">Админка</a>-->
<#--                </#if>-->
            </div>

            <div class="navbar-nav">
                <#if user??>
                    <span class="nav-link">
                            <#if user.role == 'ADMIN'>
                                <span class="badge bg-danger">ADMIN</span>
                            <#elseif user.role == 'MODERATOR'>
                                <span class="badge bg-warning">MODERATOR</span>
                            </#if>
                        ${user.username}
                        </span>
                    <a class="nav-link" href="/logout">Выйти</a>
                <#else>
                    <a class="nav-link" href="/login">Войти</a>
                    <a class="nav-link" href="/sign_up">Регистрация</a>
                </#if>
            </div>
        </div>
    </nav>

    <div class="content" id="content">
        <@content></@content>
    </div>

    <footer class="bg-light py-3 mt-5">
        <div class="container text-center">
            <small>Семестровая работа по теме безопасность жизнедеятельности, SafetyBotanic, Снетков Михаил 11-400, права не защищены :D</small>
        </div>
    </footer>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>