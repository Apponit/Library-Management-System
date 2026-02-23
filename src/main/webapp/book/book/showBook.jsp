<%--
  Created by IntelliJ IDEA.
  User: 26335
  Date: 2023/12/4
  Time: 15:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>

<head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


    <title>图书管理</title>
    <meta name="keywords" content="图书管理后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="图书管理是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

    <link rel="shortcut icon" href="favicon.ico">
    <link href="/css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/plugins/iCheck/custom.css" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css?v=4.1.0" rel="stylesheet">
    <!-- Sweet Alert -->
    <link href="/css/plugins/sweetalert/sweetalert.css" rel="stylesheet">
    <!-- Data Tables -->
    <link href="/css/plugins/dataTables/dataTables.bootstrap.css" rel="stylesheet">


</head>

<body class="gray-bg">

<div class="modal inmodal" id="myModal" tabindex="-1" role="dialog" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content animated bounceInRight">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">关闭</span>
                </button>
                <i class="fa fa-laptop modal-icon"></i>
                <h4 class="modal-title">借阅图书</h4>
                <small class="font-bold">请选择对应的借书卡来借阅。
            </div>
            <div class="modal-body">
                <div class="form-group">
                    <label>借书卡</label>
<%--                    <input type="email" placeholder="请输入您的Email" class="form-control"></div>--%>
                    <select class="form-control m-b" id="borrowCard" name="borrowCard">

                    </select>
                    <input type="hidden" id="bookId" name="bookId">
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-white" data-dismiss="modal">关闭</button>
                <button type="button" class="btn btn-primary" onclick="submitData()">保存</button>
            </div>
        </div>
    </div>
</div>

</div>

<div class="wrapper wrapper-content animated fadeInRight">

    <div class="row">
        <div class="col-sm-12">

            <div class="tabs-container">
                <ul class="nav nav-tabs">
                    <c:forEach items="${list}" var="entity" >
                        <li class="" >
                            <a data-toggle="tab" href="tab-${entity.id}" aria-expanded="true"> ${entity.name}</a>
                        </li>
                    </c:forEach>
<%--                    <li class="">--%>
<%--                        <a data-toggle="tab" href="#tab-2" aria-expanded="false">第二个选项卡</a>--%>
<%--                    </li>--%>
                </ul>
                <div class="tab-content">
                    <c:forEach items="${list}" var="entity">
                        <div id="tab-${entity.id}" class="tab-pane ">
                            <div class="panel-body">
                                <div class="row">
                                    <c:forEach items="${entity.books}" var="book">
                                        <div class="col-sm-4">
                                            <div class="contact-box">
                                                    <div class="col-sm-4">
                                                        <div class="text-center">
                                                            <img alt="image" class="m-t-xs img-responsive"
                                                                 src="/sys/downloadServlet?fileName=${book.img}">
                                                            <div class="m-t-xs font-bold"></div>
                                                        </div>
                                                    </div>
                                                    <div class="col-sm-8">
                                                        <h3><strong>${book.name}</strong></h3>
                                                        <p>作者： ${book.author}</p>
                                                        <address>
                                                            价格：<strong style="color:red">${book.price}</strong><br>
                                                            出版社：${book.publish}<br>
                                                            简介：${book.notes}<br>
                                                            <c:if test="${book.state==0}">
                                                                <button type="button" id="myDialog" onclick="goBorrowing(${book.id})"  data-target="#myModal"
                                                                        style="margin-top: 5px;" class="btn btn-w-m btn-primary">借阅</button>
                                                            </c:if>
                                                            <c:if test="${book.state!=0}">
                                                                <button type="button" style="margin-top: 5px;" class="btn btn-w-m btn-default">已借出</button>
                                                            </c:if>
                                                        </address>
                                                    </div>
                                                    <div class="clearfix"></div>
                                            </div>
                                        </div>
                                    </c:forEach>
                                </div>
                            </div>
                        </div>
                    </c:forEach>

<%--                    <div id="tab-2" class="tab-pane">--%>
<%--                        <div class="panel-body">--%>
<%--                            <strong>移动设备优先</strong>--%>
<%--                            <p>在 Bootstrap 2 中，我们对框架中的某些关键部分增加了对移动设备友好的样式。而在 Bootstrap 3 中，我们重写了整个框架，使其一开始就是对移动设备友好的。这次不是简单的增加一些可选的针对移动设备的样式，而是直接融合进了框架的内核中。也就是说，Bootstrap 是移动设备优先的。针对移动设备的样式融合进了框架的每个角落，而不是增加一个额外的文件。</p>--%>
<%--                        </div>--%>
<%--                    </div>--%>
                </div>


            </div>
        </div>

    </div>
</div>

<!-- 全局js -->
<script src="/js/jquery.min.js?v=2.1.4"></script>
<script src="/js/bootstrap.min.js?v=3.3.7"></script>

<%--<script src="https://code.jquery.com/jquery-3.3.1.min.js"></script>--%>
<%--<script src="https://cdn.bootcss.com/jquery/3.3.1/jquery.min.js"></script>--%>

<!-- Peity -->
<script src="/js/plugins/peity/jquery.peity.min.js"></script>

<!-- 自定义js -->
<script src="/js/content.js?v=1.0.0"></script>


<!-- iCheck -->
<script src="/js/plugins/iCheck/icheck.min.js"></script>

<!-- Peity -->
<script src="/js/demo/peity-demo.js"></script>

<!-- Sweet alert -->
<script src="/js/plugins/sweetalert/sweetalert.min.js"></script>

<script>
    $(document).ready(function () {
        $('.i-checks').iCheck({
            checkboxClass: 'icheckbox_square-green',
            radioClass: 'iradio_square-green',
        });

        $(".tabs-container .nav-tabs li").click(function (){
            var href = $(this).children()[0].href
            var aId = href.substring(href.lastIndexOf('tab-'),href.length);
            //console.log(aId)
            //先给所有的class=tab-phone 的都移除的active属性
            $(".tab-pane").removeClass('active')
            //让偶单独给当前点击的单独添加active
            $("#"+aId).addClass("active")
        })

        initTab();



    });

    function initTab(){
        var li = $(".tabs-container .nav-tabs").children()[0]
        $(li).addClass('active')
        var href = $($(".tabs-container .nav-tabs").children()[0]).children()[0].href
        //字符串的截取操作
        var aId = href.substring(href.lastIndexOf('tab-'),href.length);
        //console.log(aId)
        //先给所有的class=tab-phone 的都移除的active属性
        $(".tab-pane").removeClass('active')
        //让偶单独给当前点击的单独添加active
        $("#"+aId).addClass("active")
        }


    function removeDate(id) {
        swal({
                title: "您确定要删除这条信息吗",
                text: "删除后将无法恢复，请谨慎操作！",
                type: "warning",
                showCancelButton: true,
                confirmButtonColor: "#DD6B55",
                confirmButtonText: "是的，我要删除！",
                cancelButtonText: "让我再考虑一下…",
                closeOnConfirm: false,
                closeOnCancel: false
            },
            function (isConfirm) {
                //window.location.href="/sys/"
                if (isConfirm) {
                    $.get("/book/bookServlet?action=remove&id=" + id, function (msg) {
                        swal("删除成功！", "您已经永久删除了这条信息。", "success");
                        //再发起一个查询操作
                        window.location.href = "/book/bookServlet?action=list"
                    })
                } else {
                    swal("已取消", "您取消了删除操作！", "error");
                    window.location.href = "/book/bookServlet?action=list"
                }
            });
    }
    //节约书籍的方法
    function goBorrowing(bookId){
        //判断是否右可用的借书卡
        $.get("/book/borrowCardServlet?action=checkHaveCard",function (data){
            console.log("data",data);
            if(data.msg==='ok'){
                var option="";
                $("#bookId").val(bookId)

                for( var i=0;i<data.cards.length;i++){
                    var card=data.cards[i];
                    option+="<option value='"+card.id+"'>"+card.id +"    ["+timestampToDate(card.starttime)+" ~ "+timestampToDate(card.endtime)+"]" +"</option>"
                }
            $("#borrowCard").html(option)

                $('#myModal').modal("show");
            }else{
                //表示不可以借阅
                swal("借阅失败！", "可以使用的借书卡不足，请申请后借阅！！", "warning");
            }
        })
    }


    function timestampToDate(timestamp){
        var date=new Date(timestamp);
        var year=date.getFullYear();
        var month = date.getMonth()+1<0?"0"+(date.getMonth()+1):(date.getMonth()+1);
        var day=date.getDate()<10?"0"+date.getDate():date.getDate();
        return year+"-"+month+"-"+day;
    }


    //提交借阅信息
    function submitData(){
        //获取BOOKID和cardID
        var bookId=$("#bookId").val();
        var cardId=$("#borrowCard").val();
        $.get("/book/borrowRecoderServlet?action=saveOrUpdate&bookId="+bookId+"&cardId="+cardId,function (data){
            //重定向
            location.href="/book/showBookServlet";
        })
    }
</script>


<!--统计代码，可删除-->

</body>

</html>
