<#include "base.ftl">

<#macro title>Админ панель - SafetyBotanic</#macro>

<#macro content>
    <#if users?? && current_user??>
        <table class="table">
            <thead>
                <th scope="id">ID</th>
                <th scope="col">Username</th>
                <th scope="col">Role</th>
<#--                <th scope="col">Delete</th>-->
            </thead>
            <tbody>
                <#list users as user>
                    <tr>
                        <th scope="row">${user.id}</th>
                        <th>${user.username}</th>
                        <th>
                            <div class="form-check form-switch">
                                <input class="form-check-input role-switch"
                                       type="checkbox"
                                       data-user-id="${user.id}"
                                       <#if user.role == "ADMIN" || current_user == user.id>disabled</#if>
                                       <#if user.role == "MODERATOR" || user.role == "ADMIN">checked</#if>>
                                <label class="form-check-label">Модератор</label>
                            </div>
                        </th>
<#--                        </th>-->
<#--                        <#if user.role == "ADMIN" && current_user != user.id>-->
<#--                            <button type="button" class="btn btn-danger" id="delete_btn">Delete</button>-->
<#--                        </#if>-->
<#--                        <th>-->
                    </tr>
                </#list>
            </tbody>
        </table>
    </#if>
    <script>
        $(document).ready(function() {
            $('.role-switch').on('change', function() {
                const userId = $(this).data('user-id');
                const isChecked = $(this).is(':checked');

                $.post('/admin', {
                    userId: userId,
                    isModerator: isChecked
                });
            });
            $('#delete_btn').on('click', function () {
                const userId = $('.role-switch').data('user-id');
                $.delete("/admin", {
                    id : id
                });
            });
        });

    </script>
</#macro>