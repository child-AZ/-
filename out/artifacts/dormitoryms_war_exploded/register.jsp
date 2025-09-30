<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>用户注册</title>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <!-- 引入 Bootstrap -->
  <script src="https://cdn.bootcss.com/jquery/2.2.4/jquery.min.js"></script>
  <link href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css" rel="stylesheet">
  <!-- 引入 font-awesome -->
  <link href="https://cdn.bootcss.com/font-awesome/4.7.0/css/font-awesome.min.css" rel="stylesheet">
  <script src="https://cdn.bootcss.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <div class="form row" style="height: 520px;">
    <form class="form-horizontal col-md-offset-3" id="register_form" action="<%= request.getContextPath()%>/account?method=register" method="post">
      <h3 class="form-title">用户注册</h3>
      <div class="col-md-9">
        <div class="form-group">
          <i class="fa fa-user fa-lg"></i>
          <span style="color: red;font-size: 13px;margin-left: -17px;">${usernameError}</span>
          <input class="form-control required" required placeholder="请输入用户名" type="text" name="username"/>
        </div>
        <div class="form-group">
          <i class="fa fa-lock fa-lg"></i>
          <input class="form-control required" required placeholder="请输入密码" type="password" name="password"/>
        </div>
        <div class="form-group">
          <i class="fa fa-lock fa-lg"></i>
          <input class="form-control required" required placeholder="请确认密码" type="password" name="confirmPassword"/>
        </div>
        <div class="form-group">
          <i class="fa fa-id-card fa-lg"></i>
          <input class="form-control required" required placeholder="请输入姓名" type="text" name="name"/>
        </div>
        <div class="form-group">
          <i class="fa fa-phone fa-lg"></i>
          <input class="form-control required" required placeholder="请输入电话号码" type="text" name="telephone"/>
        </div>
        <div class="form-group">
          <label class="radio-inline">
            <input type="radio" name="type" value="systemAdmin" class="radio-inline" checked> 系统管理员
          </label>
          <label class="radio-inline">
            <input type="radio" name="type" value="dormitoryAdmin" class="radio-inline"> 宿舍管理员
          </label>
        </div>
        <div class="form-group" id="genderGroup" style="display: none;">
          <label class="radio-inline">
            <input type="radio" name="gender" value="男" class="radio-inline"> 男
          </label>
          <label class="radio-inline">
            <input type="radio" name="gender" value="女" class="radio-inline"> 女
          </label>
        </div>
        <div class="form-group">
          <span style="color: red;font-size: 13px;">${registerError}</span>
        </div>
        <div class="form-group col-md-offset-9">
          <button type="submit" class="btn btn-success pull-left" name="submit">注册</button>
          <a href="login.jsp" class="btn btn-link pull-right">已有账号？去登录</a>
        </div>
      </div>
    </form>
  </div>
</div>
<script>
  function toggleGenderVisibility() {
    var dormitoryOptionChecked = document.querySelector('input[name="type"][value="dormitoryAdmin"]').checked;
    var genderGroup = document.getElementById('genderGroup');
    var genderInputs = document.querySelectorAll('input[name="gender"]');
    if (dormitoryOptionChecked) {
      genderGroup.style.display = 'block';
      for (var i = 0; i < genderInputs.length; i++) { genderInputs[i].required = true; }
    } else {
      genderGroup.style.display = 'none';
      for (var j = 0; j < genderInputs.length; j++) { genderInputs[j].required = false; genderInputs[j].checked = false; }
    }
  }
  var typeRadios = document.querySelectorAll('input[name="type"]');
  for (var k = 0; k < typeRadios.length; k++) {
    typeRadios[k].addEventListener('change', toggleGenderVisibility);
  }
  toggleGenderVisibility();
  document.getElementById('register_form').addEventListener('submit', function(e){
    var pwd = document.querySelector('input[name="password"]').value;
    var cpwd = document.querySelector('input[name="confirmPassword"]').value;
    if (pwd !== cpwd) {
      e.preventDefault();
      alert('两次输入的密码不一致');
    }
  });
</script>
</body>
</html>
