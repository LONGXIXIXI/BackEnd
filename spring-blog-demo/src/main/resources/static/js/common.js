$(document).ajaxError(function (event, xhr, options, exc) {
    if (xhr.status == 400) {
        alert("参数校验失败");
    }else if (xhr.status == 401) {
        location.href = "blog_login.html";
    }
});

//ajax 请求发送时, 执行的代码
$(document).ajaxSend(function (event, xhr, options) {
    let user_token = localStorage.getItem("user_token");
    xhr.setRequestHeader("user_token", user_token);
});

function getUserInfo(userUrl){
    $.ajax({
        type:"get",
        url: userUrl,
        success:function(result){
            if(result.code==200 && result.data!=null){
                $(".left .card h3").text(result.data.userName);
                $(".left .card a").attr("href", result.data.githubUrl).text("github网址");;
            }  
        }
    });
}

function logout(){
    //删除Cookie，设置Cookie为空即可
    localStorage.removeItem("user_token");
    location.href = "blog_login.html";
}